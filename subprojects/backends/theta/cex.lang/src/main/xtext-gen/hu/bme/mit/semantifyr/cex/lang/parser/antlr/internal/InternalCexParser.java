package hu.bme.mit.semantifyr.cex.lang.parser.antlr.internal;

import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.common.util.Enumerator;
import org.eclipse.xtext.parser.antlr.AbstractInternalAntlrParser;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.parser.antlr.AntlrDatatypeRuleToken;
import hu.bme.mit.semantifyr.cex.lang.services.CexGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalCexParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_ID", "RULE_INT", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'('", "'XstsStateSequence'", "')'", "'XstsCliTracegen'", "'XstsState'", "'pre_init'", "'post_init'", "'last_env'", "'last_internal'", "':'", "'->'", "'ExplState'", "'true'", "'false'", "'.'", "'+'", "'-'"
    };
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int EOF=-1;
    public static final int RULE_ID=4;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int RULE_INT=5;
    public static final int T__22=22;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;

    // delegates
    // delegators


        public InternalCexParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalCexParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalCexParser.tokenNames; }
    public String getGrammarFileName() { return "InternalCex.g"; }



     	private CexGrammarAccess grammarAccess;

        public InternalCexParser(TokenStream input, CexGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "CexModel";
       	}

       	@Override
       	protected CexGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleCexModel"
    // InternalCex.g:65:1: entryRuleCexModel returns [EObject current=null] : iv_ruleCexModel= ruleCexModel EOF ;
    public final EObject entryRuleCexModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCexModel = null;


        try {
            // InternalCex.g:65:49: (iv_ruleCexModel= ruleCexModel EOF )
            // InternalCex.g:66:2: iv_ruleCexModel= ruleCexModel EOF
            {
             newCompositeNode(grammarAccess.getCexModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCexModel=ruleCexModel();

            state._fsp--;

             current =iv_ruleCexModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleCexModel"


    // $ANTLR start "ruleCexModel"
    // InternalCex.g:72:1: ruleCexModel returns [EObject current=null] : (this_SimpleCexModel_0= ruleSimpleCexModel | this_SummaryCexModel_1= ruleSummaryCexModel ) ;
    public final EObject ruleCexModel() throws RecognitionException {
        EObject current = null;

        EObject this_SimpleCexModel_0 = null;

        EObject this_SummaryCexModel_1 = null;



        	enterRule();

        try {
            // InternalCex.g:78:2: ( (this_SimpleCexModel_0= ruleSimpleCexModel | this_SummaryCexModel_1= ruleSummaryCexModel ) )
            // InternalCex.g:79:2: (this_SimpleCexModel_0= ruleSimpleCexModel | this_SummaryCexModel_1= ruleSummaryCexModel )
            {
            // InternalCex.g:79:2: (this_SimpleCexModel_0= ruleSimpleCexModel | this_SummaryCexModel_1= ruleSummaryCexModel )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==11) ) {
                int LA1_1 = input.LA(2);

                if ( (LA1_1==14) ) {
                    alt1=2;
                }
                else if ( (LA1_1==12) ) {
                    alt1=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 1, 1, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalCex.g:80:3: this_SimpleCexModel_0= ruleSimpleCexModel
                    {

                    			newCompositeNode(grammarAccess.getCexModelAccess().getSimpleCexModelParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_SimpleCexModel_0=ruleSimpleCexModel();

                    state._fsp--;


                    			current = this_SimpleCexModel_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalCex.g:89:3: this_SummaryCexModel_1= ruleSummaryCexModel
                    {

                    			newCompositeNode(grammarAccess.getCexModelAccess().getSummaryCexModelParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_SummaryCexModel_1=ruleSummaryCexModel();

                    state._fsp--;


                    			current = this_SummaryCexModel_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleCexModel"


    // $ANTLR start "entryRuleSimpleCexModel"
    // InternalCex.g:101:1: entryRuleSimpleCexModel returns [EObject current=null] : iv_ruleSimpleCexModel= ruleSimpleCexModel EOF ;
    public final EObject entryRuleSimpleCexModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSimpleCexModel = null;


        try {
            // InternalCex.g:101:55: (iv_ruleSimpleCexModel= ruleSimpleCexModel EOF )
            // InternalCex.g:102:2: iv_ruleSimpleCexModel= ruleSimpleCexModel EOF
            {
             newCompositeNode(grammarAccess.getSimpleCexModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSimpleCexModel=ruleSimpleCexModel();

            state._fsp--;

             current =iv_ruleSimpleCexModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSimpleCexModel"


    // $ANTLR start "ruleSimpleCexModel"
    // InternalCex.g:108:1: ruleSimpleCexModel returns [EObject current=null] : (otherlv_0= '(' otherlv_1= 'XstsStateSequence' ( (lv_states_2_0= ruleNamelessXstsState ) )* otherlv_3= ')' ) ;
    public final EObject ruleSimpleCexModel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_states_2_0 = null;



        	enterRule();

        try {
            // InternalCex.g:114:2: ( (otherlv_0= '(' otherlv_1= 'XstsStateSequence' ( (lv_states_2_0= ruleNamelessXstsState ) )* otherlv_3= ')' ) )
            // InternalCex.g:115:2: (otherlv_0= '(' otherlv_1= 'XstsStateSequence' ( (lv_states_2_0= ruleNamelessXstsState ) )* otherlv_3= ')' )
            {
            // InternalCex.g:115:2: (otherlv_0= '(' otherlv_1= 'XstsStateSequence' ( (lv_states_2_0= ruleNamelessXstsState ) )* otherlv_3= ')' )
            // InternalCex.g:116:3: otherlv_0= '(' otherlv_1= 'XstsStateSequence' ( (lv_states_2_0= ruleNamelessXstsState ) )* otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_3); 

            			newLeafNode(otherlv_0, grammarAccess.getSimpleCexModelAccess().getLeftParenthesisKeyword_0());
            		
            otherlv_1=(Token)match(input,12,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getSimpleCexModelAccess().getXstsStateSequenceKeyword_1());
            		
            // InternalCex.g:124:3: ( (lv_states_2_0= ruleNamelessXstsState ) )*
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( (LA2_0==11) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalCex.g:125:4: (lv_states_2_0= ruleNamelessXstsState )
            	    {
            	    // InternalCex.g:125:4: (lv_states_2_0= ruleNamelessXstsState )
            	    // InternalCex.g:126:5: lv_states_2_0= ruleNamelessXstsState
            	    {

            	    					newCompositeNode(grammarAccess.getSimpleCexModelAccess().getStatesNamelessXstsStateParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_4);
            	    lv_states_2_0=ruleNamelessXstsState();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSimpleCexModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"states",
            	    						lv_states_2_0,
            	    						"hu.bme.mit.semantifyr.cex.lang.Cex.NamelessXstsState");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop2;
                }
            } while (true);

            otherlv_3=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getSimpleCexModelAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSimpleCexModel"


    // $ANTLR start "entryRuleSummaryCexModel"
    // InternalCex.g:151:1: entryRuleSummaryCexModel returns [EObject current=null] : iv_ruleSummaryCexModel= ruleSummaryCexModel EOF ;
    public final EObject entryRuleSummaryCexModel() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSummaryCexModel = null;


        try {
            // InternalCex.g:151:56: (iv_ruleSummaryCexModel= ruleSummaryCexModel EOF )
            // InternalCex.g:152:2: iv_ruleSummaryCexModel= ruleSummaryCexModel EOF
            {
             newCompositeNode(grammarAccess.getSummaryCexModelRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSummaryCexModel=ruleSummaryCexModel();

            state._fsp--;

             current =iv_ruleSummaryCexModel; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleSummaryCexModel"


    // $ANTLR start "ruleSummaryCexModel"
    // InternalCex.g:158:1: ruleSummaryCexModel returns [EObject current=null] : (otherlv_0= '(' otherlv_1= 'XstsCliTracegen' ( (lv_states_2_0= ruleNamedXstsState ) )* ( (lv_edges_3_0= ruleStateEdge ) )* otherlv_4= ')' ) ;
    public final EObject ruleSummaryCexModel() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_4=null;
        EObject lv_states_2_0 = null;

        EObject lv_edges_3_0 = null;



        	enterRule();

        try {
            // InternalCex.g:164:2: ( (otherlv_0= '(' otherlv_1= 'XstsCliTracegen' ( (lv_states_2_0= ruleNamedXstsState ) )* ( (lv_edges_3_0= ruleStateEdge ) )* otherlv_4= ')' ) )
            // InternalCex.g:165:2: (otherlv_0= '(' otherlv_1= 'XstsCliTracegen' ( (lv_states_2_0= ruleNamedXstsState ) )* ( (lv_edges_3_0= ruleStateEdge ) )* otherlv_4= ')' )
            {
            // InternalCex.g:165:2: (otherlv_0= '(' otherlv_1= 'XstsCliTracegen' ( (lv_states_2_0= ruleNamedXstsState ) )* ( (lv_edges_3_0= ruleStateEdge ) )* otherlv_4= ')' )
            // InternalCex.g:166:3: otherlv_0= '(' otherlv_1= 'XstsCliTracegen' ( (lv_states_2_0= ruleNamedXstsState ) )* ( (lv_edges_3_0= ruleStateEdge ) )* otherlv_4= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_5); 

            			newLeafNode(otherlv_0, grammarAccess.getSummaryCexModelAccess().getLeftParenthesisKeyword_0());
            		
            otherlv_1=(Token)match(input,14,FOLLOW_6); 

            			newLeafNode(otherlv_1, grammarAccess.getSummaryCexModelAccess().getXstsCliTracegenKeyword_1());
            		
            // InternalCex.g:174:3: ( (lv_states_2_0= ruleNamedXstsState ) )*
            loop3:
            do {
                int alt3=2;
                int LA3_0 = input.LA(1);

                if ( (LA3_0==11) ) {
                    alt3=1;
                }


                switch (alt3) {
            	case 1 :
            	    // InternalCex.g:175:4: (lv_states_2_0= ruleNamedXstsState )
            	    {
            	    // InternalCex.g:175:4: (lv_states_2_0= ruleNamedXstsState )
            	    // InternalCex.g:176:5: lv_states_2_0= ruleNamedXstsState
            	    {

            	    					newCompositeNode(grammarAccess.getSummaryCexModelAccess().getStatesNamedXstsStateParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_6);
            	    lv_states_2_0=ruleNamedXstsState();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSummaryCexModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"states",
            	    						lv_states_2_0,
            	    						"hu.bme.mit.semantifyr.cex.lang.Cex.NamedXstsState");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop3;
                }
            } while (true);

            // InternalCex.g:193:3: ( (lv_edges_3_0= ruleStateEdge ) )*
            loop4:
            do {
                int alt4=2;
                int LA4_0 = input.LA(1);

                if ( (LA4_0==RULE_ID) ) {
                    alt4=1;
                }


                switch (alt4) {
            	case 1 :
            	    // InternalCex.g:194:4: (lv_edges_3_0= ruleStateEdge )
            	    {
            	    // InternalCex.g:194:4: (lv_edges_3_0= ruleStateEdge )
            	    // InternalCex.g:195:5: lv_edges_3_0= ruleStateEdge
            	    {

            	    					newCompositeNode(grammarAccess.getSummaryCexModelAccess().getEdgesStateEdgeParserRuleCall_3_0());
            	    				
            	    pushFollow(FOLLOW_7);
            	    lv_edges_3_0=ruleStateEdge();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getSummaryCexModelRule());
            	    					}
            	    					add(
            	    						current,
            	    						"edges",
            	    						lv_edges_3_0,
            	    						"hu.bme.mit.semantifyr.cex.lang.Cex.StateEdge");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop4;
                }
            } while (true);

            otherlv_4=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getSummaryCexModelAccess().getRightParenthesisKeyword_4());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleSummaryCexModel"


    // $ANTLR start "entryRuleNamelessXstsState"
    // InternalCex.g:220:1: entryRuleNamelessXstsState returns [EObject current=null] : iv_ruleNamelessXstsState= ruleNamelessXstsState EOF ;
    public final EObject entryRuleNamelessXstsState() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNamelessXstsState = null;


        try {
            // InternalCex.g:220:58: (iv_ruleNamelessXstsState= ruleNamelessXstsState EOF )
            // InternalCex.g:221:2: iv_ruleNamelessXstsState= ruleNamelessXstsState EOF
            {
             newCompositeNode(grammarAccess.getNamelessXstsStateRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNamelessXstsState=ruleNamelessXstsState();

            state._fsp--;

             current =iv_ruleNamelessXstsState; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNamelessXstsState"


    // $ANTLR start "ruleNamelessXstsState"
    // InternalCex.g:227:1: ruleNamelessXstsState returns [EObject current=null] : (otherlv_0= '(' otherlv_1= 'XstsState' ( (lv_preInit_2_0= 'pre_init' ) )? ( (lv_postInit_3_0= 'post_init' ) )? ( (lv_lastEnv_4_0= 'last_env' ) )? ( (lv_lastInternal_5_0= 'last_internal' ) )? ( (lv_stateValue_6_0= ruleStateValue ) ) otherlv_7= ')' ) ;
    public final EObject ruleNamelessXstsState() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token lv_preInit_2_0=null;
        Token lv_postInit_3_0=null;
        Token lv_lastEnv_4_0=null;
        Token lv_lastInternal_5_0=null;
        Token otherlv_7=null;
        EObject lv_stateValue_6_0 = null;



        	enterRule();

        try {
            // InternalCex.g:233:2: ( (otherlv_0= '(' otherlv_1= 'XstsState' ( (lv_preInit_2_0= 'pre_init' ) )? ( (lv_postInit_3_0= 'post_init' ) )? ( (lv_lastEnv_4_0= 'last_env' ) )? ( (lv_lastInternal_5_0= 'last_internal' ) )? ( (lv_stateValue_6_0= ruleStateValue ) ) otherlv_7= ')' ) )
            // InternalCex.g:234:2: (otherlv_0= '(' otherlv_1= 'XstsState' ( (lv_preInit_2_0= 'pre_init' ) )? ( (lv_postInit_3_0= 'post_init' ) )? ( (lv_lastEnv_4_0= 'last_env' ) )? ( (lv_lastInternal_5_0= 'last_internal' ) )? ( (lv_stateValue_6_0= ruleStateValue ) ) otherlv_7= ')' )
            {
            // InternalCex.g:234:2: (otherlv_0= '(' otherlv_1= 'XstsState' ( (lv_preInit_2_0= 'pre_init' ) )? ( (lv_postInit_3_0= 'post_init' ) )? ( (lv_lastEnv_4_0= 'last_env' ) )? ( (lv_lastInternal_5_0= 'last_internal' ) )? ( (lv_stateValue_6_0= ruleStateValue ) ) otherlv_7= ')' )
            // InternalCex.g:235:3: otherlv_0= '(' otherlv_1= 'XstsState' ( (lv_preInit_2_0= 'pre_init' ) )? ( (lv_postInit_3_0= 'post_init' ) )? ( (lv_lastEnv_4_0= 'last_env' ) )? ( (lv_lastInternal_5_0= 'last_internal' ) )? ( (lv_stateValue_6_0= ruleStateValue ) ) otherlv_7= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_8); 

            			newLeafNode(otherlv_0, grammarAccess.getNamelessXstsStateAccess().getLeftParenthesisKeyword_0());
            		
            otherlv_1=(Token)match(input,15,FOLLOW_9); 

            			newLeafNode(otherlv_1, grammarAccess.getNamelessXstsStateAccess().getXstsStateKeyword_1());
            		
            // InternalCex.g:243:3: ( (lv_preInit_2_0= 'pre_init' ) )?
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==16) ) {
                alt5=1;
            }
            switch (alt5) {
                case 1 :
                    // InternalCex.g:244:4: (lv_preInit_2_0= 'pre_init' )
                    {
                    // InternalCex.g:244:4: (lv_preInit_2_0= 'pre_init' )
                    // InternalCex.g:245:5: lv_preInit_2_0= 'pre_init'
                    {
                    lv_preInit_2_0=(Token)match(input,16,FOLLOW_9); 

                    					newLeafNode(lv_preInit_2_0, grammarAccess.getNamelessXstsStateAccess().getPreInitPre_initKeyword_2_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamelessXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "preInit", lv_preInit_2_0 != null, "pre_init");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:257:3: ( (lv_postInit_3_0= 'post_init' ) )?
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==17) ) {
                alt6=1;
            }
            switch (alt6) {
                case 1 :
                    // InternalCex.g:258:4: (lv_postInit_3_0= 'post_init' )
                    {
                    // InternalCex.g:258:4: (lv_postInit_3_0= 'post_init' )
                    // InternalCex.g:259:5: lv_postInit_3_0= 'post_init'
                    {
                    lv_postInit_3_0=(Token)match(input,17,FOLLOW_9); 

                    					newLeafNode(lv_postInit_3_0, grammarAccess.getNamelessXstsStateAccess().getPostInitPost_initKeyword_3_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamelessXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "postInit", lv_postInit_3_0 != null, "post_init");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:271:3: ( (lv_lastEnv_4_0= 'last_env' ) )?
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==18) ) {
                alt7=1;
            }
            switch (alt7) {
                case 1 :
                    // InternalCex.g:272:4: (lv_lastEnv_4_0= 'last_env' )
                    {
                    // InternalCex.g:272:4: (lv_lastEnv_4_0= 'last_env' )
                    // InternalCex.g:273:5: lv_lastEnv_4_0= 'last_env'
                    {
                    lv_lastEnv_4_0=(Token)match(input,18,FOLLOW_9); 

                    					newLeafNode(lv_lastEnv_4_0, grammarAccess.getNamelessXstsStateAccess().getLastEnvLast_envKeyword_4_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamelessXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "lastEnv", lv_lastEnv_4_0 != null, "last_env");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:285:3: ( (lv_lastInternal_5_0= 'last_internal' ) )?
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==19) ) {
                alt8=1;
            }
            switch (alt8) {
                case 1 :
                    // InternalCex.g:286:4: (lv_lastInternal_5_0= 'last_internal' )
                    {
                    // InternalCex.g:286:4: (lv_lastInternal_5_0= 'last_internal' )
                    // InternalCex.g:287:5: lv_lastInternal_5_0= 'last_internal'
                    {
                    lv_lastInternal_5_0=(Token)match(input,19,FOLLOW_9); 

                    					newLeafNode(lv_lastInternal_5_0, grammarAccess.getNamelessXstsStateAccess().getLastInternalLast_internalKeyword_5_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamelessXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "lastInternal", lv_lastInternal_5_0 != null, "last_internal");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:299:3: ( (lv_stateValue_6_0= ruleStateValue ) )
            // InternalCex.g:300:4: (lv_stateValue_6_0= ruleStateValue )
            {
            // InternalCex.g:300:4: (lv_stateValue_6_0= ruleStateValue )
            // InternalCex.g:301:5: lv_stateValue_6_0= ruleStateValue
            {

            					newCompositeNode(grammarAccess.getNamelessXstsStateAccess().getStateValueStateValueParserRuleCall_6_0());
            				
            pushFollow(FOLLOW_10);
            lv_stateValue_6_0=ruleStateValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNamelessXstsStateRule());
            					}
            					set(
            						current,
            						"stateValue",
            						lv_stateValue_6_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.StateValue");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_7, grammarAccess.getNamelessXstsStateAccess().getRightParenthesisKeyword_7());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNamelessXstsState"


    // $ANTLR start "entryRuleNamedXstsState"
    // InternalCex.g:326:1: entryRuleNamedXstsState returns [EObject current=null] : iv_ruleNamedXstsState= ruleNamedXstsState EOF ;
    public final EObject entryRuleNamedXstsState() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleNamedXstsState = null;


        try {
            // InternalCex.g:326:55: (iv_ruleNamedXstsState= ruleNamedXstsState EOF )
            // InternalCex.g:327:2: iv_ruleNamedXstsState= ruleNamedXstsState EOF
            {
             newCompositeNode(grammarAccess.getNamedXstsStateRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleNamedXstsState=ruleNamedXstsState();

            state._fsp--;

             current =iv_ruleNamedXstsState; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleNamedXstsState"


    // $ANTLR start "ruleNamedXstsState"
    // InternalCex.g:333:1: ruleNamedXstsState returns [EObject current=null] : (otherlv_0= '(' ( (lv_name_1_0= ruleIdentifier ) ) otherlv_2= ':' otherlv_3= 'XstsState' ( (lv_preInit_4_0= 'pre_init' ) )? ( (lv_postInit_5_0= 'post_init' ) )? ( (lv_lastEnv_6_0= 'last_env' ) )? ( (lv_lastInternal_7_0= 'last_internal' ) )? ( (lv_stateValue_8_0= ruleStateValue ) ) otherlv_9= ')' ) ;
    public final EObject ruleNamedXstsState() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token lv_preInit_4_0=null;
        Token lv_postInit_5_0=null;
        Token lv_lastEnv_6_0=null;
        Token lv_lastInternal_7_0=null;
        Token otherlv_9=null;
        AntlrDatatypeRuleToken lv_name_1_0 = null;

        EObject lv_stateValue_8_0 = null;



        	enterRule();

        try {
            // InternalCex.g:339:2: ( (otherlv_0= '(' ( (lv_name_1_0= ruleIdentifier ) ) otherlv_2= ':' otherlv_3= 'XstsState' ( (lv_preInit_4_0= 'pre_init' ) )? ( (lv_postInit_5_0= 'post_init' ) )? ( (lv_lastEnv_6_0= 'last_env' ) )? ( (lv_lastInternal_7_0= 'last_internal' ) )? ( (lv_stateValue_8_0= ruleStateValue ) ) otherlv_9= ')' ) )
            // InternalCex.g:340:2: (otherlv_0= '(' ( (lv_name_1_0= ruleIdentifier ) ) otherlv_2= ':' otherlv_3= 'XstsState' ( (lv_preInit_4_0= 'pre_init' ) )? ( (lv_postInit_5_0= 'post_init' ) )? ( (lv_lastEnv_6_0= 'last_env' ) )? ( (lv_lastInternal_7_0= 'last_internal' ) )? ( (lv_stateValue_8_0= ruleStateValue ) ) otherlv_9= ')' )
            {
            // InternalCex.g:340:2: (otherlv_0= '(' ( (lv_name_1_0= ruleIdentifier ) ) otherlv_2= ':' otherlv_3= 'XstsState' ( (lv_preInit_4_0= 'pre_init' ) )? ( (lv_postInit_5_0= 'post_init' ) )? ( (lv_lastEnv_6_0= 'last_env' ) )? ( (lv_lastInternal_7_0= 'last_internal' ) )? ( (lv_stateValue_8_0= ruleStateValue ) ) otherlv_9= ')' )
            // InternalCex.g:341:3: otherlv_0= '(' ( (lv_name_1_0= ruleIdentifier ) ) otherlv_2= ':' otherlv_3= 'XstsState' ( (lv_preInit_4_0= 'pre_init' ) )? ( (lv_postInit_5_0= 'post_init' ) )? ( (lv_lastEnv_6_0= 'last_env' ) )? ( (lv_lastInternal_7_0= 'last_internal' ) )? ( (lv_stateValue_8_0= ruleStateValue ) ) otherlv_9= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getNamedXstsStateAccess().getLeftParenthesisKeyword_0());
            		
            // InternalCex.g:345:3: ( (lv_name_1_0= ruleIdentifier ) )
            // InternalCex.g:346:4: (lv_name_1_0= ruleIdentifier )
            {
            // InternalCex.g:346:4: (lv_name_1_0= ruleIdentifier )
            // InternalCex.g:347:5: lv_name_1_0= ruleIdentifier
            {

            					newCompositeNode(grammarAccess.getNamedXstsStateAccess().getNameIdentifierParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_12);
            lv_name_1_0=ruleIdentifier();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNamedXstsStateRule());
            					}
            					set(
            						current,
            						"name",
            						lv_name_1_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.Identifier");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_2=(Token)match(input,20,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getNamedXstsStateAccess().getColonKeyword_2());
            		
            otherlv_3=(Token)match(input,15,FOLLOW_9); 

            			newLeafNode(otherlv_3, grammarAccess.getNamedXstsStateAccess().getXstsStateKeyword_3());
            		
            // InternalCex.g:372:3: ( (lv_preInit_4_0= 'pre_init' ) )?
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==16) ) {
                alt9=1;
            }
            switch (alt9) {
                case 1 :
                    // InternalCex.g:373:4: (lv_preInit_4_0= 'pre_init' )
                    {
                    // InternalCex.g:373:4: (lv_preInit_4_0= 'pre_init' )
                    // InternalCex.g:374:5: lv_preInit_4_0= 'pre_init'
                    {
                    lv_preInit_4_0=(Token)match(input,16,FOLLOW_9); 

                    					newLeafNode(lv_preInit_4_0, grammarAccess.getNamedXstsStateAccess().getPreInitPre_initKeyword_4_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamedXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "preInit", lv_preInit_4_0 != null, "pre_init");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:386:3: ( (lv_postInit_5_0= 'post_init' ) )?
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==17) ) {
                alt10=1;
            }
            switch (alt10) {
                case 1 :
                    // InternalCex.g:387:4: (lv_postInit_5_0= 'post_init' )
                    {
                    // InternalCex.g:387:4: (lv_postInit_5_0= 'post_init' )
                    // InternalCex.g:388:5: lv_postInit_5_0= 'post_init'
                    {
                    lv_postInit_5_0=(Token)match(input,17,FOLLOW_9); 

                    					newLeafNode(lv_postInit_5_0, grammarAccess.getNamedXstsStateAccess().getPostInitPost_initKeyword_5_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamedXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "postInit", lv_postInit_5_0 != null, "post_init");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:400:3: ( (lv_lastEnv_6_0= 'last_env' ) )?
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==18) ) {
                alt11=1;
            }
            switch (alt11) {
                case 1 :
                    // InternalCex.g:401:4: (lv_lastEnv_6_0= 'last_env' )
                    {
                    // InternalCex.g:401:4: (lv_lastEnv_6_0= 'last_env' )
                    // InternalCex.g:402:5: lv_lastEnv_6_0= 'last_env'
                    {
                    lv_lastEnv_6_0=(Token)match(input,18,FOLLOW_9); 

                    					newLeafNode(lv_lastEnv_6_0, grammarAccess.getNamedXstsStateAccess().getLastEnvLast_envKeyword_6_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamedXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "lastEnv", lv_lastEnv_6_0 != null, "last_env");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:414:3: ( (lv_lastInternal_7_0= 'last_internal' ) )?
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==19) ) {
                alt12=1;
            }
            switch (alt12) {
                case 1 :
                    // InternalCex.g:415:4: (lv_lastInternal_7_0= 'last_internal' )
                    {
                    // InternalCex.g:415:4: (lv_lastInternal_7_0= 'last_internal' )
                    // InternalCex.g:416:5: lv_lastInternal_7_0= 'last_internal'
                    {
                    lv_lastInternal_7_0=(Token)match(input,19,FOLLOW_9); 

                    					newLeafNode(lv_lastInternal_7_0, grammarAccess.getNamedXstsStateAccess().getLastInternalLast_internalKeyword_7_0());
                    				

                    					if (current==null) {
                    						current = createModelElement(grammarAccess.getNamedXstsStateRule());
                    					}
                    					setWithLastConsumed(current, "lastInternal", lv_lastInternal_7_0 != null, "last_internal");
                    				

                    }


                    }
                    break;

            }

            // InternalCex.g:428:3: ( (lv_stateValue_8_0= ruleStateValue ) )
            // InternalCex.g:429:4: (lv_stateValue_8_0= ruleStateValue )
            {
            // InternalCex.g:429:4: (lv_stateValue_8_0= ruleStateValue )
            // InternalCex.g:430:5: lv_stateValue_8_0= ruleStateValue
            {

            					newCompositeNode(grammarAccess.getNamedXstsStateAccess().getStateValueStateValueParserRuleCall_8_0());
            				
            pushFollow(FOLLOW_10);
            lv_stateValue_8_0=ruleStateValue();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getNamedXstsStateRule());
            					}
            					set(
            						current,
            						"stateValue",
            						lv_stateValue_8_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.StateValue");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getNamedXstsStateAccess().getRightParenthesisKeyword_9());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleNamedXstsState"


    // $ANTLR start "entryRuleStateEdge"
    // InternalCex.g:455:1: entryRuleStateEdge returns [EObject current=null] : iv_ruleStateEdge= ruleStateEdge EOF ;
    public final EObject entryRuleStateEdge() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStateEdge = null;


        try {
            // InternalCex.g:455:50: (iv_ruleStateEdge= ruleStateEdge EOF )
            // InternalCex.g:456:2: iv_ruleStateEdge= ruleStateEdge EOF
            {
             newCompositeNode(grammarAccess.getStateEdgeRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStateEdge=ruleStateEdge();

            state._fsp--;

             current =iv_ruleStateEdge; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStateEdge"


    // $ANTLR start "ruleStateEdge"
    // InternalCex.g:462:1: ruleStateEdge returns [EObject current=null] : ( ( (otherlv_0= RULE_ID ) ) otherlv_1= '->' ( (otherlv_2= RULE_ID ) ) ) ;
    public final EObject ruleStateEdge() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;


        	enterRule();

        try {
            // InternalCex.g:468:2: ( ( ( (otherlv_0= RULE_ID ) ) otherlv_1= '->' ( (otherlv_2= RULE_ID ) ) ) )
            // InternalCex.g:469:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= '->' ( (otherlv_2= RULE_ID ) ) )
            {
            // InternalCex.g:469:2: ( ( (otherlv_0= RULE_ID ) ) otherlv_1= '->' ( (otherlv_2= RULE_ID ) ) )
            // InternalCex.g:470:3: ( (otherlv_0= RULE_ID ) ) otherlv_1= '->' ( (otherlv_2= RULE_ID ) )
            {
            // InternalCex.g:470:3: ( (otherlv_0= RULE_ID ) )
            // InternalCex.g:471:4: (otherlv_0= RULE_ID )
            {
            // InternalCex.g:471:4: (otherlv_0= RULE_ID )
            // InternalCex.g:472:5: otherlv_0= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStateEdgeRule());
            					}
            				
            otherlv_0=(Token)match(input,RULE_ID,FOLLOW_13); 

            					newLeafNode(otherlv_0, grammarAccess.getStateEdgeAccess().getFromXstsStateCrossReference_0_0());
            				

            }


            }

            otherlv_1=(Token)match(input,21,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getStateEdgeAccess().getHyphenMinusGreaterThanSignKeyword_1());
            		
            // InternalCex.g:487:3: ( (otherlv_2= RULE_ID ) )
            // InternalCex.g:488:4: (otherlv_2= RULE_ID )
            {
            // InternalCex.g:488:4: (otherlv_2= RULE_ID )
            // InternalCex.g:489:5: otherlv_2= RULE_ID
            {

            					if (current==null) {
            						current = createModelElement(grammarAccess.getStateEdgeRule());
            					}
            				
            otherlv_2=(Token)match(input,RULE_ID,FOLLOW_2); 

            					newLeafNode(otherlv_2, grammarAccess.getStateEdgeAccess().getToXstsStateCrossReference_2_0());
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateEdge"


    // $ANTLR start "entryRuleStateValue"
    // InternalCex.g:504:1: entryRuleStateValue returns [EObject current=null] : iv_ruleStateValue= ruleStateValue EOF ;
    public final EObject entryRuleStateValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStateValue = null;


        try {
            // InternalCex.g:504:51: (iv_ruleStateValue= ruleStateValue EOF )
            // InternalCex.g:505:2: iv_ruleStateValue= ruleStateValue EOF
            {
             newCompositeNode(grammarAccess.getStateValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStateValue=ruleStateValue();

            state._fsp--;

             current =iv_ruleStateValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleStateValue"


    // $ANTLR start "ruleStateValue"
    // InternalCex.g:511:1: ruleStateValue returns [EObject current=null] : this_ExplStateValue_0= ruleExplStateValue ;
    public final EObject ruleStateValue() throws RecognitionException {
        EObject current = null;

        EObject this_ExplStateValue_0 = null;



        	enterRule();

        try {
            // InternalCex.g:517:2: (this_ExplStateValue_0= ruleExplStateValue )
            // InternalCex.g:518:2: this_ExplStateValue_0= ruleExplStateValue
            {

            		newCompositeNode(grammarAccess.getStateValueAccess().getExplStateValueParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_ExplStateValue_0=ruleExplStateValue();

            state._fsp--;


            		current = this_ExplStateValue_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleStateValue"


    // $ANTLR start "entryRuleExplStateValue"
    // InternalCex.g:529:1: entryRuleExplStateValue returns [EObject current=null] : iv_ruleExplStateValue= ruleExplStateValue EOF ;
    public final EObject entryRuleExplStateValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExplStateValue = null;


        try {
            // InternalCex.g:529:55: (iv_ruleExplStateValue= ruleExplStateValue EOF )
            // InternalCex.g:530:2: iv_ruleExplStateValue= ruleExplStateValue EOF
            {
             newCompositeNode(grammarAccess.getExplStateValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExplStateValue=ruleExplStateValue();

            state._fsp--;

             current =iv_ruleExplStateValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExplStateValue"


    // $ANTLR start "ruleExplStateValue"
    // InternalCex.g:536:1: ruleExplStateValue returns [EObject current=null] : (otherlv_0= '(' otherlv_1= 'ExplState' ( (lv_variableValues_2_0= ruleExplVariableValue ) )* otherlv_3= ')' ) ;
    public final EObject ruleExplStateValue() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        EObject lv_variableValues_2_0 = null;



        	enterRule();

        try {
            // InternalCex.g:542:2: ( (otherlv_0= '(' otherlv_1= 'ExplState' ( (lv_variableValues_2_0= ruleExplVariableValue ) )* otherlv_3= ')' ) )
            // InternalCex.g:543:2: (otherlv_0= '(' otherlv_1= 'ExplState' ( (lv_variableValues_2_0= ruleExplVariableValue ) )* otherlv_3= ')' )
            {
            // InternalCex.g:543:2: (otherlv_0= '(' otherlv_1= 'ExplState' ( (lv_variableValues_2_0= ruleExplVariableValue ) )* otherlv_3= ')' )
            // InternalCex.g:544:3: otherlv_0= '(' otherlv_1= 'ExplState' ( (lv_variableValues_2_0= ruleExplVariableValue ) )* otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_14); 

            			newLeafNode(otherlv_0, grammarAccess.getExplStateValueAccess().getLeftParenthesisKeyword_0());
            		
            otherlv_1=(Token)match(input,22,FOLLOW_4); 

            			newLeafNode(otherlv_1, grammarAccess.getExplStateValueAccess().getExplStateKeyword_1());
            		
            // InternalCex.g:552:3: ( (lv_variableValues_2_0= ruleExplVariableValue ) )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( (LA13_0==11) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalCex.g:553:4: (lv_variableValues_2_0= ruleExplVariableValue )
            	    {
            	    // InternalCex.g:553:4: (lv_variableValues_2_0= ruleExplVariableValue )
            	    // InternalCex.g:554:5: lv_variableValues_2_0= ruleExplVariableValue
            	    {

            	    					newCompositeNode(grammarAccess.getExplStateValueAccess().getVariableValuesExplVariableValueParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_4);
            	    lv_variableValues_2_0=ruleExplVariableValue();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getExplStateValueRule());
            	    					}
            	    					add(
            	    						current,
            	    						"variableValues",
            	    						lv_variableValues_2_0,
            	    						"hu.bme.mit.semantifyr.cex.lang.Cex.ExplVariableValue");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

            otherlv_3=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getExplStateValueAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExplStateValue"


    // $ANTLR start "entryRuleExplVariableValue"
    // InternalCex.g:579:1: entryRuleExplVariableValue returns [EObject current=null] : iv_ruleExplVariableValue= ruleExplVariableValue EOF ;
    public final EObject entryRuleExplVariableValue() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExplVariableValue = null;


        try {
            // InternalCex.g:579:58: (iv_ruleExplVariableValue= ruleExplVariableValue EOF )
            // InternalCex.g:580:2: iv_ruleExplVariableValue= ruleExplVariableValue EOF
            {
             newCompositeNode(grammarAccess.getExplVariableValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExplVariableValue=ruleExplVariableValue();

            state._fsp--;

             current =iv_ruleExplVariableValue; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExplVariableValue"


    // $ANTLR start "ruleExplVariableValue"
    // InternalCex.g:586:1: ruleExplVariableValue returns [EObject current=null] : (otherlv_0= '(' ( (lv_variable_1_0= ruleIdentifier ) ) ( (lv_value_2_0= ruleExpression ) ) otherlv_3= ')' ) ;
    public final EObject ruleExplVariableValue() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_3=null;
        AntlrDatatypeRuleToken lv_variable_1_0 = null;

        EObject lv_value_2_0 = null;



        	enterRule();

        try {
            // InternalCex.g:592:2: ( (otherlv_0= '(' ( (lv_variable_1_0= ruleIdentifier ) ) ( (lv_value_2_0= ruleExpression ) ) otherlv_3= ')' ) )
            // InternalCex.g:593:2: (otherlv_0= '(' ( (lv_variable_1_0= ruleIdentifier ) ) ( (lv_value_2_0= ruleExpression ) ) otherlv_3= ')' )
            {
            // InternalCex.g:593:2: (otherlv_0= '(' ( (lv_variable_1_0= ruleIdentifier ) ) ( (lv_value_2_0= ruleExpression ) ) otherlv_3= ')' )
            // InternalCex.g:594:3: otherlv_0= '(' ( (lv_variable_1_0= ruleIdentifier ) ) ( (lv_value_2_0= ruleExpression ) ) otherlv_3= ')'
            {
            otherlv_0=(Token)match(input,11,FOLLOW_11); 

            			newLeafNode(otherlv_0, grammarAccess.getExplVariableValueAccess().getLeftParenthesisKeyword_0());
            		
            // InternalCex.g:598:3: ( (lv_variable_1_0= ruleIdentifier ) )
            // InternalCex.g:599:4: (lv_variable_1_0= ruleIdentifier )
            {
            // InternalCex.g:599:4: (lv_variable_1_0= ruleIdentifier )
            // InternalCex.g:600:5: lv_variable_1_0= ruleIdentifier
            {

            					newCompositeNode(grammarAccess.getExplVariableValueAccess().getVariableIdentifierParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_15);
            lv_variable_1_0=ruleIdentifier();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getExplVariableValueRule());
            					}
            					set(
            						current,
            						"variable",
            						lv_variable_1_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.Identifier");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalCex.g:617:3: ( (lv_value_2_0= ruleExpression ) )
            // InternalCex.g:618:4: (lv_value_2_0= ruleExpression )
            {
            // InternalCex.g:618:4: (lv_value_2_0= ruleExpression )
            // InternalCex.g:619:5: lv_value_2_0= ruleExpression
            {

            					newCompositeNode(grammarAccess.getExplVariableValueAccess().getValueExpressionParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_10);
            lv_value_2_0=ruleExpression();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getExplVariableValueRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_2_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.Expression");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getExplVariableValueAccess().getRightParenthesisKeyword_3());
            		

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExplVariableValue"


    // $ANTLR start "entryRuleExpression"
    // InternalCex.g:644:1: entryRuleExpression returns [EObject current=null] : iv_ruleExpression= ruleExpression EOF ;
    public final EObject entryRuleExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleExpression = null;


        try {
            // InternalCex.g:644:51: (iv_ruleExpression= ruleExpression EOF )
            // InternalCex.g:645:2: iv_ruleExpression= ruleExpression EOF
            {
             newCompositeNode(grammarAccess.getExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleExpression=ruleExpression();

            state._fsp--;

             current =iv_ruleExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleExpression"


    // $ANTLR start "ruleExpression"
    // InternalCex.g:651:1: ruleExpression returns [EObject current=null] : this_UnaryOperator_0= ruleUnaryOperator ;
    public final EObject ruleExpression() throws RecognitionException {
        EObject current = null;

        EObject this_UnaryOperator_0 = null;



        	enterRule();

        try {
            // InternalCex.g:657:2: (this_UnaryOperator_0= ruleUnaryOperator )
            // InternalCex.g:658:2: this_UnaryOperator_0= ruleUnaryOperator
            {

            		newCompositeNode(grammarAccess.getExpressionAccess().getUnaryOperatorParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_UnaryOperator_0=ruleUnaryOperator();

            state._fsp--;


            		current = this_UnaryOperator_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleExpression"


    // $ANTLR start "entryRuleUnaryOperator"
    // InternalCex.g:669:1: entryRuleUnaryOperator returns [EObject current=null] : iv_ruleUnaryOperator= ruleUnaryOperator EOF ;
    public final EObject entryRuleUnaryOperator() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleUnaryOperator = null;


        try {
            // InternalCex.g:669:54: (iv_ruleUnaryOperator= ruleUnaryOperator EOF )
            // InternalCex.g:670:2: iv_ruleUnaryOperator= ruleUnaryOperator EOF
            {
             newCompositeNode(grammarAccess.getUnaryOperatorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleUnaryOperator=ruleUnaryOperator();

            state._fsp--;

             current =iv_ruleUnaryOperator; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleUnaryOperator"


    // $ANTLR start "ruleUnaryOperator"
    // InternalCex.g:676:1: ruleUnaryOperator returns [EObject current=null] : (this_ArithmeticUnaryOperator_0= ruleArithmeticUnaryOperator | this_PrimaryExpression_1= rulePrimaryExpression ) ;
    public final EObject ruleUnaryOperator() throws RecognitionException {
        EObject current = null;

        EObject this_ArithmeticUnaryOperator_0 = null;

        EObject this_PrimaryExpression_1 = null;



        	enterRule();

        try {
            // InternalCex.g:682:2: ( (this_ArithmeticUnaryOperator_0= ruleArithmeticUnaryOperator | this_PrimaryExpression_1= rulePrimaryExpression ) )
            // InternalCex.g:683:2: (this_ArithmeticUnaryOperator_0= ruleArithmeticUnaryOperator | this_PrimaryExpression_1= rulePrimaryExpression )
            {
            // InternalCex.g:683:2: (this_ArithmeticUnaryOperator_0= ruleArithmeticUnaryOperator | this_PrimaryExpression_1= rulePrimaryExpression )
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( ((LA14_0>=26 && LA14_0<=27)) ) {
                alt14=1;
            }
            else if ( ((LA14_0>=RULE_ID && LA14_0<=RULE_INT)||(LA14_0>=23 && LA14_0<=24)) ) {
                alt14=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }
            switch (alt14) {
                case 1 :
                    // InternalCex.g:684:3: this_ArithmeticUnaryOperator_0= ruleArithmeticUnaryOperator
                    {

                    			newCompositeNode(grammarAccess.getUnaryOperatorAccess().getArithmeticUnaryOperatorParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_ArithmeticUnaryOperator_0=ruleArithmeticUnaryOperator();

                    state._fsp--;


                    			current = this_ArithmeticUnaryOperator_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalCex.g:693:3: this_PrimaryExpression_1= rulePrimaryExpression
                    {

                    			newCompositeNode(grammarAccess.getUnaryOperatorAccess().getPrimaryExpressionParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_PrimaryExpression_1=rulePrimaryExpression();

                    state._fsp--;


                    			current = this_PrimaryExpression_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUnaryOperator"


    // $ANTLR start "entryRuleArithmeticUnaryOperator"
    // InternalCex.g:705:1: entryRuleArithmeticUnaryOperator returns [EObject current=null] : iv_ruleArithmeticUnaryOperator= ruleArithmeticUnaryOperator EOF ;
    public final EObject entryRuleArithmeticUnaryOperator() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleArithmeticUnaryOperator = null;


        try {
            // InternalCex.g:705:64: (iv_ruleArithmeticUnaryOperator= ruleArithmeticUnaryOperator EOF )
            // InternalCex.g:706:2: iv_ruleArithmeticUnaryOperator= ruleArithmeticUnaryOperator EOF
            {
             newCompositeNode(grammarAccess.getArithmeticUnaryOperatorRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleArithmeticUnaryOperator=ruleArithmeticUnaryOperator();

            state._fsp--;

             current =iv_ruleArithmeticUnaryOperator; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleArithmeticUnaryOperator"


    // $ANTLR start "ruleArithmeticUnaryOperator"
    // InternalCex.g:712:1: ruleArithmeticUnaryOperator returns [EObject current=null] : ( ( (lv_op_0_0= ruleUnaryOp ) ) ( (lv_body_1_0= ruleUnaryOperator ) ) ) ;
    public final EObject ruleArithmeticUnaryOperator() throws RecognitionException {
        EObject current = null;

        Enumerator lv_op_0_0 = null;

        EObject lv_body_1_0 = null;



        	enterRule();

        try {
            // InternalCex.g:718:2: ( ( ( (lv_op_0_0= ruleUnaryOp ) ) ( (lv_body_1_0= ruleUnaryOperator ) ) ) )
            // InternalCex.g:719:2: ( ( (lv_op_0_0= ruleUnaryOp ) ) ( (lv_body_1_0= ruleUnaryOperator ) ) )
            {
            // InternalCex.g:719:2: ( ( (lv_op_0_0= ruleUnaryOp ) ) ( (lv_body_1_0= ruleUnaryOperator ) ) )
            // InternalCex.g:720:3: ( (lv_op_0_0= ruleUnaryOp ) ) ( (lv_body_1_0= ruleUnaryOperator ) )
            {
            // InternalCex.g:720:3: ( (lv_op_0_0= ruleUnaryOp ) )
            // InternalCex.g:721:4: (lv_op_0_0= ruleUnaryOp )
            {
            // InternalCex.g:721:4: (lv_op_0_0= ruleUnaryOp )
            // InternalCex.g:722:5: lv_op_0_0= ruleUnaryOp
            {

            					newCompositeNode(grammarAccess.getArithmeticUnaryOperatorAccess().getOpUnaryOpEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_15);
            lv_op_0_0=ruleUnaryOp();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getArithmeticUnaryOperatorRule());
            					}
            					set(
            						current,
            						"op",
            						lv_op_0_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.UnaryOp");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalCex.g:739:3: ( (lv_body_1_0= ruleUnaryOperator ) )
            // InternalCex.g:740:4: (lv_body_1_0= ruleUnaryOperator )
            {
            // InternalCex.g:740:4: (lv_body_1_0= ruleUnaryOperator )
            // InternalCex.g:741:5: lv_body_1_0= ruleUnaryOperator
            {

            					newCompositeNode(grammarAccess.getArithmeticUnaryOperatorAccess().getBodyUnaryOperatorParserRuleCall_1_0());
            				
            pushFollow(FOLLOW_2);
            lv_body_1_0=ruleUnaryOperator();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getArithmeticUnaryOperatorRule());
            					}
            					set(
            						current,
            						"body",
            						lv_body_1_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.UnaryOperator");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleArithmeticUnaryOperator"


    // $ANTLR start "entryRulePrimaryExpression"
    // InternalCex.g:762:1: entryRulePrimaryExpression returns [EObject current=null] : iv_rulePrimaryExpression= rulePrimaryExpression EOF ;
    public final EObject entryRulePrimaryExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePrimaryExpression = null;


        try {
            // InternalCex.g:762:58: (iv_rulePrimaryExpression= rulePrimaryExpression EOF )
            // InternalCex.g:763:2: iv_rulePrimaryExpression= rulePrimaryExpression EOF
            {
             newCompositeNode(grammarAccess.getPrimaryExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePrimaryExpression=rulePrimaryExpression();

            state._fsp--;

             current =iv_rulePrimaryExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRulePrimaryExpression"


    // $ANTLR start "rulePrimaryExpression"
    // InternalCex.g:769:1: rulePrimaryExpression returns [EObject current=null] : this_LiteralExpression_0= ruleLiteralExpression ;
    public final EObject rulePrimaryExpression() throws RecognitionException {
        EObject current = null;

        EObject this_LiteralExpression_0 = null;



        	enterRule();

        try {
            // InternalCex.g:775:2: (this_LiteralExpression_0= ruleLiteralExpression )
            // InternalCex.g:776:2: this_LiteralExpression_0= ruleLiteralExpression
            {

            		newCompositeNode(grammarAccess.getPrimaryExpressionAccess().getLiteralExpressionParserRuleCall());
            	
            pushFollow(FOLLOW_2);
            this_LiteralExpression_0=ruleLiteralExpression();

            state._fsp--;


            		current = this_LiteralExpression_0;
            		afterParserOrEnumRuleCall();
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "rulePrimaryExpression"


    // $ANTLR start "entryRuleLiteralExpression"
    // InternalCex.g:787:1: entryRuleLiteralExpression returns [EObject current=null] : iv_ruleLiteralExpression= ruleLiteralExpression EOF ;
    public final EObject entryRuleLiteralExpression() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLiteralExpression = null;


        try {
            // InternalCex.g:787:58: (iv_ruleLiteralExpression= ruleLiteralExpression EOF )
            // InternalCex.g:788:2: iv_ruleLiteralExpression= ruleLiteralExpression EOF
            {
             newCompositeNode(grammarAccess.getLiteralExpressionRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLiteralExpression=ruleLiteralExpression();

            state._fsp--;

             current =iv_ruleLiteralExpression; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLiteralExpression"


    // $ANTLR start "ruleLiteralExpression"
    // InternalCex.g:794:1: ruleLiteralExpression returns [EObject current=null] : (this_LiteralInteger_0= ruleLiteralInteger | this_LiteralBoolean_1= ruleLiteralBoolean | this_LiteralEnum_2= ruleLiteralEnum ) ;
    public final EObject ruleLiteralExpression() throws RecognitionException {
        EObject current = null;

        EObject this_LiteralInteger_0 = null;

        EObject this_LiteralBoolean_1 = null;

        EObject this_LiteralEnum_2 = null;



        	enterRule();

        try {
            // InternalCex.g:800:2: ( (this_LiteralInteger_0= ruleLiteralInteger | this_LiteralBoolean_1= ruleLiteralBoolean | this_LiteralEnum_2= ruleLiteralEnum ) )
            // InternalCex.g:801:2: (this_LiteralInteger_0= ruleLiteralInteger | this_LiteralBoolean_1= ruleLiteralBoolean | this_LiteralEnum_2= ruleLiteralEnum )
            {
            // InternalCex.g:801:2: (this_LiteralInteger_0= ruleLiteralInteger | this_LiteralBoolean_1= ruleLiteralBoolean | this_LiteralEnum_2= ruleLiteralEnum )
            int alt15=3;
            switch ( input.LA(1) ) {
            case RULE_INT:
                {
                alt15=1;
                }
                break;
            case 23:
            case 24:
                {
                alt15=2;
                }
                break;
            case RULE_ID:
                {
                alt15=3;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }

            switch (alt15) {
                case 1 :
                    // InternalCex.g:802:3: this_LiteralInteger_0= ruleLiteralInteger
                    {

                    			newCompositeNode(grammarAccess.getLiteralExpressionAccess().getLiteralIntegerParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_LiteralInteger_0=ruleLiteralInteger();

                    state._fsp--;


                    			current = this_LiteralInteger_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalCex.g:811:3: this_LiteralBoolean_1= ruleLiteralBoolean
                    {

                    			newCompositeNode(grammarAccess.getLiteralExpressionAccess().getLiteralBooleanParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_LiteralBoolean_1=ruleLiteralBoolean();

                    state._fsp--;


                    			current = this_LiteralBoolean_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalCex.g:820:3: this_LiteralEnum_2= ruleLiteralEnum
                    {

                    			newCompositeNode(grammarAccess.getLiteralExpressionAccess().getLiteralEnumParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_LiteralEnum_2=ruleLiteralEnum();

                    state._fsp--;


                    			current = this_LiteralEnum_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLiteralExpression"


    // $ANTLR start "entryRuleLiteralInteger"
    // InternalCex.g:832:1: entryRuleLiteralInteger returns [EObject current=null] : iv_ruleLiteralInteger= ruleLiteralInteger EOF ;
    public final EObject entryRuleLiteralInteger() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLiteralInteger = null;


        try {
            // InternalCex.g:832:55: (iv_ruleLiteralInteger= ruleLiteralInteger EOF )
            // InternalCex.g:833:2: iv_ruleLiteralInteger= ruleLiteralInteger EOF
            {
             newCompositeNode(grammarAccess.getLiteralIntegerRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLiteralInteger=ruleLiteralInteger();

            state._fsp--;

             current =iv_ruleLiteralInteger; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLiteralInteger"


    // $ANTLR start "ruleLiteralInteger"
    // InternalCex.g:839:1: ruleLiteralInteger returns [EObject current=null] : ( (lv_value_0_0= RULE_INT ) ) ;
    public final EObject ruleLiteralInteger() throws RecognitionException {
        EObject current = null;

        Token lv_value_0_0=null;


        	enterRule();

        try {
            // InternalCex.g:845:2: ( ( (lv_value_0_0= RULE_INT ) ) )
            // InternalCex.g:846:2: ( (lv_value_0_0= RULE_INT ) )
            {
            // InternalCex.g:846:2: ( (lv_value_0_0= RULE_INT ) )
            // InternalCex.g:847:3: (lv_value_0_0= RULE_INT )
            {
            // InternalCex.g:847:3: (lv_value_0_0= RULE_INT )
            // InternalCex.g:848:4: lv_value_0_0= RULE_INT
            {
            lv_value_0_0=(Token)match(input,RULE_INT,FOLLOW_2); 

            				newLeafNode(lv_value_0_0, grammarAccess.getLiteralIntegerAccess().getValueINTTerminalRuleCall_0());
            			

            				if (current==null) {
            					current = createModelElement(grammarAccess.getLiteralIntegerRule());
            				}
            				setWithLastConsumed(
            					current,
            					"value",
            					lv_value_0_0,
            					"org.eclipse.xtext.common.Terminals.INT");
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLiteralInteger"


    // $ANTLR start "entryRuleLiteralBoolean"
    // InternalCex.g:867:1: entryRuleLiteralBoolean returns [EObject current=null] : iv_ruleLiteralBoolean= ruleLiteralBoolean EOF ;
    public final EObject entryRuleLiteralBoolean() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLiteralBoolean = null;


        try {
            // InternalCex.g:867:55: (iv_ruleLiteralBoolean= ruleLiteralBoolean EOF )
            // InternalCex.g:868:2: iv_ruleLiteralBoolean= ruleLiteralBoolean EOF
            {
             newCompositeNode(grammarAccess.getLiteralBooleanRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLiteralBoolean=ruleLiteralBoolean();

            state._fsp--;

             current =iv_ruleLiteralBoolean; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLiteralBoolean"


    // $ANTLR start "ruleLiteralBoolean"
    // InternalCex.g:874:1: ruleLiteralBoolean returns [EObject current=null] : ( (lv_value_0_0= ruleBooleanValue ) ) ;
    public final EObject ruleLiteralBoolean() throws RecognitionException {
        EObject current = null;

        AntlrDatatypeRuleToken lv_value_0_0 = null;



        	enterRule();

        try {
            // InternalCex.g:880:2: ( ( (lv_value_0_0= ruleBooleanValue ) ) )
            // InternalCex.g:881:2: ( (lv_value_0_0= ruleBooleanValue ) )
            {
            // InternalCex.g:881:2: ( (lv_value_0_0= ruleBooleanValue ) )
            // InternalCex.g:882:3: (lv_value_0_0= ruleBooleanValue )
            {
            // InternalCex.g:882:3: (lv_value_0_0= ruleBooleanValue )
            // InternalCex.g:883:4: lv_value_0_0= ruleBooleanValue
            {

            				newCompositeNode(grammarAccess.getLiteralBooleanAccess().getValueBooleanValueParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_value_0_0=ruleBooleanValue();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getLiteralBooleanRule());
            				}
            				set(
            					current,
            					"value",
            					lv_value_0_0,
            					"hu.bme.mit.semantifyr.cex.lang.Cex.BooleanValue");
            				afterParserOrEnumRuleCall();
            			

            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLiteralBoolean"


    // $ANTLR start "entryRuleBooleanValue"
    // InternalCex.g:903:1: entryRuleBooleanValue returns [String current=null] : iv_ruleBooleanValue= ruleBooleanValue EOF ;
    public final String entryRuleBooleanValue() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBooleanValue = null;


        try {
            // InternalCex.g:903:52: (iv_ruleBooleanValue= ruleBooleanValue EOF )
            // InternalCex.g:904:2: iv_ruleBooleanValue= ruleBooleanValue EOF
            {
             newCompositeNode(grammarAccess.getBooleanValueRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBooleanValue=ruleBooleanValue();

            state._fsp--;

             current =iv_ruleBooleanValue.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleBooleanValue"


    // $ANTLR start "ruleBooleanValue"
    // InternalCex.g:910:1: ruleBooleanValue returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'true' | kw= 'false' ) ;
    public final AntlrDatatypeRuleToken ruleBooleanValue() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalCex.g:916:2: ( (kw= 'true' | kw= 'false' ) )
            // InternalCex.g:917:2: (kw= 'true' | kw= 'false' )
            {
            // InternalCex.g:917:2: (kw= 'true' | kw= 'false' )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==23) ) {
                alt16=1;
            }
            else if ( (LA16_0==24) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalCex.g:918:3: kw= 'true'
                    {
                    kw=(Token)match(input,23,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBooleanValueAccess().getTrueKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalCex.g:924:3: kw= 'false'
                    {
                    kw=(Token)match(input,24,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBooleanValueAccess().getFalseKeyword_1());
                    		

                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleBooleanValue"


    // $ANTLR start "entryRuleLiteralEnum"
    // InternalCex.g:933:1: entryRuleLiteralEnum returns [EObject current=null] : iv_ruleLiteralEnum= ruleLiteralEnum EOF ;
    public final EObject entryRuleLiteralEnum() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLiteralEnum = null;


        try {
            // InternalCex.g:933:52: (iv_ruleLiteralEnum= ruleLiteralEnum EOF )
            // InternalCex.g:934:2: iv_ruleLiteralEnum= ruleLiteralEnum EOF
            {
             newCompositeNode(grammarAccess.getLiteralEnumRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLiteralEnum=ruleLiteralEnum();

            state._fsp--;

             current =iv_ruleLiteralEnum; 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleLiteralEnum"


    // $ANTLR start "ruleLiteralEnum"
    // InternalCex.g:940:1: ruleLiteralEnum returns [EObject current=null] : ( ( (lv_type_0_0= ruleIdentifier ) ) otherlv_1= '.' ( (lv_value_2_0= ruleIdentifier ) ) ) ;
    public final EObject ruleLiteralEnum() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        AntlrDatatypeRuleToken lv_type_0_0 = null;

        AntlrDatatypeRuleToken lv_value_2_0 = null;



        	enterRule();

        try {
            // InternalCex.g:946:2: ( ( ( (lv_type_0_0= ruleIdentifier ) ) otherlv_1= '.' ( (lv_value_2_0= ruleIdentifier ) ) ) )
            // InternalCex.g:947:2: ( ( (lv_type_0_0= ruleIdentifier ) ) otherlv_1= '.' ( (lv_value_2_0= ruleIdentifier ) ) )
            {
            // InternalCex.g:947:2: ( ( (lv_type_0_0= ruleIdentifier ) ) otherlv_1= '.' ( (lv_value_2_0= ruleIdentifier ) ) )
            // InternalCex.g:948:3: ( (lv_type_0_0= ruleIdentifier ) ) otherlv_1= '.' ( (lv_value_2_0= ruleIdentifier ) )
            {
            // InternalCex.g:948:3: ( (lv_type_0_0= ruleIdentifier ) )
            // InternalCex.g:949:4: (lv_type_0_0= ruleIdentifier )
            {
            // InternalCex.g:949:4: (lv_type_0_0= ruleIdentifier )
            // InternalCex.g:950:5: lv_type_0_0= ruleIdentifier
            {

            					newCompositeNode(grammarAccess.getLiteralEnumAccess().getTypeIdentifierParserRuleCall_0_0());
            				
            pushFollow(FOLLOW_16);
            lv_type_0_0=ruleIdentifier();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLiteralEnumRule());
            					}
            					set(
            						current,
            						"type",
            						lv_type_0_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.Identifier");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,25,FOLLOW_11); 

            			newLeafNode(otherlv_1, grammarAccess.getLiteralEnumAccess().getFullStopKeyword_1());
            		
            // InternalCex.g:971:3: ( (lv_value_2_0= ruleIdentifier ) )
            // InternalCex.g:972:4: (lv_value_2_0= ruleIdentifier )
            {
            // InternalCex.g:972:4: (lv_value_2_0= ruleIdentifier )
            // InternalCex.g:973:5: lv_value_2_0= ruleIdentifier
            {

            					newCompositeNode(grammarAccess.getLiteralEnumAccess().getValueIdentifierParserRuleCall_2_0());
            				
            pushFollow(FOLLOW_2);
            lv_value_2_0=ruleIdentifier();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLiteralEnumRule());
            					}
            					set(
            						current,
            						"value",
            						lv_value_2_0,
            						"hu.bme.mit.semantifyr.cex.lang.Cex.Identifier");
            					afterParserOrEnumRuleCall();
            				

            }


            }


            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleLiteralEnum"


    // $ANTLR start "entryRuleIdentifier"
    // InternalCex.g:994:1: entryRuleIdentifier returns [String current=null] : iv_ruleIdentifier= ruleIdentifier EOF ;
    public final String entryRuleIdentifier() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleIdentifier = null;


        try {
            // InternalCex.g:994:50: (iv_ruleIdentifier= ruleIdentifier EOF )
            // InternalCex.g:995:2: iv_ruleIdentifier= ruleIdentifier EOF
            {
             newCompositeNode(grammarAccess.getIdentifierRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleIdentifier=ruleIdentifier();

            state._fsp--;

             current =iv_ruleIdentifier.getText(); 
            match(input,EOF,FOLLOW_2); 

            }

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "entryRuleIdentifier"


    // $ANTLR start "ruleIdentifier"
    // InternalCex.g:1001:1: ruleIdentifier returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : this_ID_0= RULE_ID ;
    public final AntlrDatatypeRuleToken ruleIdentifier() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token this_ID_0=null;


        	enterRule();

        try {
            // InternalCex.g:1007:2: (this_ID_0= RULE_ID )
            // InternalCex.g:1008:2: this_ID_0= RULE_ID
            {
            this_ID_0=(Token)match(input,RULE_ID,FOLLOW_2); 

            		current.merge(this_ID_0);
            	

            		newLeafNode(this_ID_0, grammarAccess.getIdentifierAccess().getIDTerminalRuleCall());
            	

            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleIdentifier"


    // $ANTLR start "ruleUnaryOp"
    // InternalCex.g:1018:1: ruleUnaryOp returns [Enumerator current=null] : ( (enumLiteral_0= '+' ) | (enumLiteral_1= '-' ) ) ;
    public final Enumerator ruleUnaryOp() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalCex.g:1024:2: ( ( (enumLiteral_0= '+' ) | (enumLiteral_1= '-' ) ) )
            // InternalCex.g:1025:2: ( (enumLiteral_0= '+' ) | (enumLiteral_1= '-' ) )
            {
            // InternalCex.g:1025:2: ( (enumLiteral_0= '+' ) | (enumLiteral_1= '-' ) )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( (LA17_0==26) ) {
                alt17=1;
            }
            else if ( (LA17_0==27) ) {
                alt17=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // InternalCex.g:1026:3: (enumLiteral_0= '+' )
                    {
                    // InternalCex.g:1026:3: (enumLiteral_0= '+' )
                    // InternalCex.g:1027:4: enumLiteral_0= '+'
                    {
                    enumLiteral_0=(Token)match(input,26,FOLLOW_2); 

                    				current = grammarAccess.getUnaryOpAccess().getPLUSEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getUnaryOpAccess().getPLUSEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalCex.g:1034:3: (enumLiteral_1= '-' )
                    {
                    // InternalCex.g:1034:3: (enumLiteral_1= '-' )
                    // InternalCex.g:1035:4: enumLiteral_1= '-'
                    {
                    enumLiteral_1=(Token)match(input,27,FOLLOW_2); 

                    				current = grammarAccess.getUnaryOpAccess().getMINUSEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getUnaryOpAccess().getMINUSEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;

            }


            }


            	leaveRule();

        }

            catch (RecognitionException re) {
                recover(input,re);
                appendSkippedTokens();
            }
        finally {
        }
        return current;
    }
    // $ANTLR end "ruleUnaryOp"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000001000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000000000002800L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000002810L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000002010L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000008000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x00000000000F0800L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000000100000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000200000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000400000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x000000000D800030L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000002000000L});

}