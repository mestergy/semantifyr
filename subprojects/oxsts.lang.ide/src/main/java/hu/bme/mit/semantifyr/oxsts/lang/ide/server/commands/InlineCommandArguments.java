/*
 * SPDX-FileCopyrightText: 2025 The Semantifyr Authors
 *
 * SPDX-License-Identifier: EPL-2.0
 */

package hu.bme.mit.semantifyr.oxsts.lang.ide.server.commands;

import hu.bme.mit.semantifyr.oxsts.model.oxsts.ClassDeclaration;

public record InlineCommandArguments(ClassDeclaration classDeclaration, boolean serializeSteps) {}
