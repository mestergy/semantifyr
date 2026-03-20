/*
 * SPDX-FileCopyrightText: 2025 The Semantifyr Authors
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package hu.bme.mit.semantifyr.semantics.transformation.metrics

import com.google.inject.Inject
import hu.bme.mit.semantifyr.oxsts.lang.naming.OxstsQualifiedNameConverter
import hu.bme.mit.semantifyr.oxsts.lang.naming.OxstsQualifiedNameProvider
import hu.bme.mit.semantifyr.oxsts.lang.semantics.RedefinitionHandler
import hu.bme.mit.semantifyr.oxsts.model.oxsts.DomainDeclaration
import hu.bme.mit.semantifyr.oxsts.model.oxsts.Expression
import hu.bme.mit.semantifyr.oxsts.model.oxsts.InlinedOxsts
import hu.bme.mit.semantifyr.oxsts.model.oxsts.Instance
import hu.bme.mit.semantifyr.oxsts.model.oxsts.PropertyDeclaration
import hu.bme.mit.semantifyr.oxsts.model.oxsts.TransitionDeclaration
import hu.bme.mit.semantifyr.semantics.transformation.injection.scope.CompilationScoped
import hu.bme.mit.semantifyr.semantics.transformation.serializer.CompilationStateManager
import hu.bme.mit.semantifyr.semantics.utils.treeSequence
import org.eclipse.xtext.EcoreUtil2
import kotlinx.serialization.Serializable
import org.eclipse.emf.ecore.EObject

// szintaktikailag kiket írtunk, olvastunk
// statikus mellé szintaktikus is (akár ezek összehasonlítása), honnan mi érhető el, ecore reflection
// lehetségesek és featurek
// inline if-ek t/f? -> mindkettő teljesül; all, truesok, falseosok; compile time
// for -> teljesüljön legalább egy vs sosem
// ~decision coverage
// majd a verification

// code flow, pl decisionok alapján merre mentünk
// van olyan, ami sohasem? -> branch coverage
// inlineing különböző elemei
// xtest eobject uri + offset id -> később ezeket össze merge position valami

// branch vs decision - pl. if-ek esete, ha nincsen else

// milyen változók, abból mi az ami be is került
// változó típusok - bármilyen domain, és miinden egyéb
// nem használtak, vagy constansok később lecserélhetőek/eldobhatóak

//  pl rendszertervezés folyamatával
@Serializable
data class UsedDomainMetrics(
    val allDomains: Set<String> = mutableSetOf(),
    val usedDomains: Set<String> = mutableSetOf(),
    val percentage: Float,
)

@Serializable
data class InlinedCallsMetrics(
    val allTransitions: Set<String> = mutableSetOf(),
    val allProperties: Set<String> = mutableSetOf(),
    val inlinedTransitions: Set<String> = mutableSetOf(),
    val inlinedProperties: Set<String> = mutableSetOf(),
    val transitionPercentage: Float,
    val propertyPercentage: Float,
)

@Serializable
data class ExpressionMetrics(
    val allExpressions: Set<String> = mutableSetOf(),
    val inlinedExpressions: Set<String> = mutableSetOf(),
)

@Serializable
data class MetricsMetaInformation(
    val name: String,
)

@Serializable
data class ReadFeaturesMetrics(
    val allFeatures: Set<String> = mutableSetOf(),
)

@Serializable
data class StaticMetrics(
    val usedDomainMetrics: UsedDomainMetrics,
    val inlinedCallsMetrics: InlinedCallsMetrics,
    val readFeaturesMetrics: ReadFeaturesMetrics,
)



@CompilationScoped
class StaticMetricCalculator {

    @Inject
    private lateinit var compilationStateManager: CompilationStateManager

    @Inject
    private lateinit var fullyQualifiedNameProvider: OxstsQualifiedNameProvider

    @Inject
    private lateinit var fullyQualifiedNameConverter: OxstsQualifiedNameConverter

    @Inject
    private lateinit var redefinitionHandler: RedefinitionHandler

    private val allDomains = mutableSetOf<DomainDeclaration>()
    private val usedDomains = mutableSetOf<DomainDeclaration>()
    private val allTransitionDeclarations = mutableSetOf<TransitionDeclaration>()
    private val usedTransitionDeclarations = mutableSetOf<TransitionDeclaration>()
    private val allPropertyDeclarations = mutableSetOf<PropertyDeclaration>()
    private val usedPropertyDeclarations = mutableSetOf<PropertyDeclaration>()
    private val allExpressions = mutableSetOf<Expression>()
    private val usedExpressions = mutableSetOf<Expression>()
    private val metaDataCollection = mutableSetOf<String>()

    fun initialize(inlinedOxsts: InlinedOxsts) {
        val resourceSet = inlinedOxsts.eResource().resourceSet
        for (resource in resourceSet.resources) {
            for (rootElement in resource.contents) {
                EcoreUtil2.getAllContentsOfType(rootElement, DomainDeclaration::class.java).forEach {
                    allDomains += it
                }
            }

            for (rootElement in resource.contents) {
                EcoreUtil2.getAllContentsOfType(rootElement, TransitionDeclaration::class.java).forEach {
                    allTransitionDeclarations += it
                }
            }

            for (rootElement in resource.contents) {
                EcoreUtil2.getAllContentsOfType(rootElement, PropertyDeclaration::class.java).forEach {
                    allPropertyDeclarations += it
                }
            }
        }
    }

    //mik vannak példányosítva
    fun addInstanceUsage(instance: Instance) {
//        allDomains += instance.domain
        usedDomains += instance.domain
        // ha feautre, akkor írtakhoz a domaint
        for (association in instance.associations) {
            usedDomains += association.feature
        }
    }
    //írt és olvasott feature-ök
    //redefine, subset -> rekurzívan a végén
    // expression -> írt feature-ök
    fun addInstanceTree(instance: Instance) {
        instance.treeSequence().forEach {
            addInstanceUsage(it)
        }
    }

    // többinél is hasonlóan
    fun addInlinedTransition(transitionDeclaration: TransitionDeclaration) {
        val inlinedOxstsContainer = EcoreUtil2.getContainerOfType(transitionDeclaration, InlinedOxsts::class.java)

        if(inlinedOxstsContainer == null) {
            usedTransitionDeclarations += transitionDeclaration
        }
    }

    // többinél is ugyan így, új lista?
    fun addAllRedifinedInlinedTransition(transitionDeclaration : TransitionDeclaration) {
        usedTransitionDeclarations += transitionDeclaration
        val redefinedTransition = redefinitionHandler.getRedefinedDeclaration(transitionDeclaration)
        if(redefinedTransition != null) {
            addAllRedifinedInlinedTransition(redefinedTransition as TransitionDeclaration)
        }
    }

    fun addInlinedProperty(propertyDeclaration: PropertyDeclaration) {
        usedPropertyDeclarations += propertyDeclaration
    }

    fun addInlinedExpression(expression: Expression) {
        usedExpressions += expression
    }

    fun saveMetrics() {
        val staticMetrics = calculateStaticMetrics()
        compilationStateManager.saveStaticMetrics(staticMetrics)
    }

    private fun calculateUsedDomainMetrics(): UsedDomainMetrics {
        val percentage = usedDomains.size.toFloat() / allDomains.size
        return UsedDomainMetrics(
            allDomains.toNameSet(),
            usedDomains.toNameSet(),
            percentage
        )
    }

    private fun calculateInlinedCallsMetrics(): InlinedCallsMetrics {
        val transitionPercentage = usedTransitionDeclarations.size / allTransitionDeclarations.size.toFloat()
        val propertyPercentage = usedPropertyDeclarations.size / allPropertyDeclarations.size.toFloat()
        return InlinedCallsMetrics(
            allTransitionDeclarations.toNameSet(),
            allPropertyDeclarations.toNameSet(),
            usedTransitionDeclarations.toNameSet(),
            usedPropertyDeclarations.toNameSet(),
            transitionPercentage,
            propertyPercentage,
        )
    }

    private fun calculateReadFeaturesMetrics(): ReadFeaturesMetrics {
        return ReadFeaturesMetrics(

        )
    }

    private fun calculateStaticMetrics(): StaticMetrics {
        return StaticMetrics(
            calculateUsedDomainMetrics(),
            calculateInlinedCallsMetrics(),
            calculateReadFeaturesMetrics(),
        )
    }
    
    private fun <T : EObject> Collection<T>.toNameSet(): Set<String> {
        return asSequence().map { calculateNameOf(it) }.toSet()
    }

    private fun calculateNameOf(element: EObject): String {
        val fqn = fullyQualifiedNameProvider.getFullyQualifiedName(element)
        if (fqn == null) {
            return ""
        }
        val name = fullyQualifiedNameConverter.toString(fqn)
        return name ?: ""
    }

}

@CompilationScoped
class MetricCalculator {

    @Inject
    private lateinit var staticMetricCalculator: StaticMetricCalculator

    fun initialize(inlinedOxsts: InlinedOxsts) {
        staticMetricCalculator.initialize(inlinedOxsts)
    }

}
