package de.cau.cs.kieler.railsl.parser.antlr.internal;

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
import de.cau.cs.kieler.railsl.services.RailSLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalRailSLParser extends AbstractInternalAntlrParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'Start'", "'start'", "':'", "'.'", "'End'", "'end'", "'Set'", "'set'", "'line'", "','", "'and'", "'to'", "'reverse'", "'track'", "'point'", "'Wait'", "'wait'", "'for'", "'seconds'", "'second'", "'until'", "'contact'", "'of'", "'is'", "'crossing'", "'Turn'", "'turn'", "'light'", "'bell'", "'Until'", "'Parallel'", "'parallel'", "'Join'", "'join'", "'stop'", "'fast'", "'slow'", "'straight'", "'branch'", "'reached'", "'passed'", "'first'", "'Open'", "'open'", "'Close'", "'close'", "'mute'", "'Mute'", "'unmute'", "'Unmute'", "'on'", "'off'", "'Done'", "'done'", "'Continue'", "'continue'", "'KH'", "'KH_LN'", "'OC'", "'OC_LN'", "'IC'", "'IC_LN'", "'OI'", "'IO'", "'KH_ST_0'", "'KH_ST_1'", "'KH_ST_2'", "'KH_ST_3'", "'KH_ST_4'", "'KH_ST_5'", "'KH_ST_6'", "'KH_LN_0'", "'KH_LN_1'", "'KH_LN_2'", "'KH_LN_3'", "'KH_LN_4'", "'KH_LN_5'", "'KH_LN_6'", "'KH_LN_7'", "'KH_LN_8'", "'KIO_LN_0'", "'KIO_LN_1'", "'OC_ST_0'", "'OC_ST_1'", "'OC_ST_2'", "'OC_ST_3'", "'OC_ST_4'", "'OC_LN_0'", "'OC_LN_1'", "'OC_LN_2'", "'OC_LN_3'", "'OC_LN_4'", "'OC_LN_5'", "'OC_JCT_0'", "'IC_JCT_0'", "'IC_LN_0'", "'IC_LN_1'", "'IC_LN_2'", "'IC_LN_3'", "'IC_LN_4'", "'IC_LN_5'", "'IC_ST_0'", "'IC_ST_1'", "'IC_ST_2'", "'IC_ST_3'", "'IC_ST_4'", "'IO_LN_0'", "'IO_LN_1'", "'IO_LN_2'", "'OI_LN_0'", "'OI_LN_1'", "'OI_LN_2'"
    };
    public static final int T__50=50;
    public static final int T__59=59;
    public static final int T__55=55;
    public static final int T__56=56;
    public static final int T__57=57;
    public static final int T__58=58;
    public static final int T__51=51;
    public static final int T__52=52;
    public static final int T__53=53;
    public static final int T__54=54;
    public static final int T__60=60;
    public static final int T__61=61;
    public static final int RULE_ID=5;
    public static final int RULE_INT=4;
    public static final int T__66=66;
    public static final int RULE_ML_COMMENT=7;
    public static final int T__67=67;
    public static final int T__68=68;
    public static final int T__69=69;
    public static final int T__62=62;
    public static final int T__63=63;
    public static final int T__64=64;
    public static final int T__65=65;
    public static final int T__37=37;
    public static final int T__38=38;
    public static final int T__39=39;
    public static final int T__33=33;
    public static final int T__34=34;
    public static final int T__35=35;
    public static final int T__36=36;
    public static final int T__30=30;
    public static final int T__31=31;
    public static final int T__32=32;
    public static final int T__48=48;
    public static final int T__49=49;
    public static final int T__44=44;
    public static final int T__45=45;
    public static final int T__46=46;
    public static final int T__47=47;
    public static final int T__40=40;
    public static final int T__41=41;
    public static final int T__42=42;
    public static final int T__43=43;
    public static final int T__91=91;
    public static final int T__100=100;
    public static final int T__92=92;
    public static final int T__93=93;
    public static final int T__102=102;
    public static final int T__94=94;
    public static final int T__101=101;
    public static final int T__90=90;
    public static final int T__19=19;
    public static final int T__15=15;
    public static final int T__16=16;
    public static final int T__17=17;
    public static final int T__18=18;
    public static final int T__11=11;
    public static final int T__99=99;
    public static final int T__12=12;
    public static final int T__13=13;
    public static final int T__14=14;
    public static final int T__95=95;
    public static final int T__96=96;
    public static final int T__97=97;
    public static final int T__98=98;
    public static final int T__26=26;
    public static final int T__27=27;
    public static final int T__28=28;
    public static final int T__29=29;
    public static final int T__22=22;
    public static final int T__23=23;
    public static final int T__24=24;
    public static final int T__25=25;
    public static final int T__20=20;
    public static final int T__21=21;
    public static final int T__122=122;
    public static final int T__70=70;
    public static final int T__121=121;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int T__120=120;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__77=77;
    public static final int T__119=119;
    public static final int T__78=78;
    public static final int T__118=118;
    public static final int T__79=79;
    public static final int T__73=73;
    public static final int T__115=115;
    public static final int EOF=-1;
    public static final int T__74=74;
    public static final int T__114=114;
    public static final int T__75=75;
    public static final int T__117=117;
    public static final int T__76=76;
    public static final int T__116=116;
    public static final int T__80=80;
    public static final int T__111=111;
    public static final int T__81=81;
    public static final int T__110=110;
    public static final int T__82=82;
    public static final int T__113=113;
    public static final int T__83=83;
    public static final int T__112=112;
    public static final int RULE_WS=9;
    public static final int RULE_ANY_OTHER=10;
    public static final int T__88=88;
    public static final int T__108=108;
    public static final int T__89=89;
    public static final int T__107=107;
    public static final int T__109=109;
    public static final int T__84=84;
    public static final int T__104=104;
    public static final int T__85=85;
    public static final int T__103=103;
    public static final int T__86=86;
    public static final int T__106=106;
    public static final int T__87=87;
    public static final int T__105=105;

    // delegates
    // delegators


        public InternalRailSLParser(TokenStream input) {
            this(input, new RecognizerSharedState());
        }
        public InternalRailSLParser(TokenStream input, RecognizerSharedState state) {
            super(input, state);
             
        }
        

    public String[] getTokenNames() { return InternalRailSLParser.tokenNames; }
    public String getGrammarFileName() { return "InternalRailSL.g"; }



     	private RailSLGrammarAccess grammarAccess;

        public InternalRailSLParser(TokenStream input, RailSLGrammarAccess grammarAccess) {
            this(input);
            this.grammarAccess = grammarAccess;
            registerRules(grammarAccess.getGrammar());
        }

        @Override
        protected String getFirstRuleName() {
        	return "RailProgram";
       	}

       	@Override
       	protected RailSLGrammarAccess getGrammarAccess() {
       		return grammarAccess;
       	}




    // $ANTLR start "entryRuleRailProgram"
    // InternalRailSL.g:65:1: entryRuleRailProgram returns [EObject current=null] : iv_ruleRailProgram= ruleRailProgram EOF ;
    public final EObject entryRuleRailProgram() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleRailProgram = null;


        try {
            // InternalRailSL.g:65:52: (iv_ruleRailProgram= ruleRailProgram EOF )
            // InternalRailSL.g:66:2: iv_ruleRailProgram= ruleRailProgram EOF
            {
             newCompositeNode(grammarAccess.getRailProgramRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleRailProgram=ruleRailProgram();

            state._fsp--;

             current =iv_ruleRailProgram; 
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
    // $ANTLR end "entryRuleRailProgram"


    // $ANTLR start "ruleRailProgram"
    // InternalRailSL.g:72:1: ruleRailProgram returns [EObject current=null] : ( (lv_block_0_0= ruleBlock ) ) ;
    public final EObject ruleRailProgram() throws RecognitionException {
        EObject current = null;

        EObject lv_block_0_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:78:2: ( ( (lv_block_0_0= ruleBlock ) ) )
            // InternalRailSL.g:79:2: ( (lv_block_0_0= ruleBlock ) )
            {
            // InternalRailSL.g:79:2: ( (lv_block_0_0= ruleBlock ) )
            // InternalRailSL.g:80:3: (lv_block_0_0= ruleBlock )
            {
            // InternalRailSL.g:80:3: (lv_block_0_0= ruleBlock )
            // InternalRailSL.g:81:4: lv_block_0_0= ruleBlock
            {

            				newCompositeNode(grammarAccess.getRailProgramAccess().getBlockBlockParserRuleCall_0());
            			
            pushFollow(FOLLOW_2);
            lv_block_0_0=ruleBlock();

            state._fsp--;


            				if (current==null) {
            					current = createModelElementForParent(grammarAccess.getRailProgramRule());
            				}
            				set(
            					current,
            					"block",
            					lv_block_0_0,
            					"de.cau.cs.kieler.railsl.RailSL.Block");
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
    // $ANTLR end "ruleRailProgram"


    // $ANTLR start "entryRuleBlock"
    // InternalRailSL.g:101:1: entryRuleBlock returns [EObject current=null] : iv_ruleBlock= ruleBlock EOF ;
    public final EObject entryRuleBlock() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBlock = null;


        try {
            // InternalRailSL.g:101:46: (iv_ruleBlock= ruleBlock EOF )
            // InternalRailSL.g:102:2: iv_ruleBlock= ruleBlock EOF
            {
             newCompositeNode(grammarAccess.getBlockRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBlock=ruleBlock();

            state._fsp--;

             current =iv_ruleBlock; 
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
    // $ANTLR end "entryRuleBlock"


    // $ANTLR start "ruleBlock"
    // InternalRailSL.g:108:1: ruleBlock returns [EObject current=null] : ( (otherlv_0= 'Start' | otherlv_1= 'start' ) otherlv_2= ':' ( (lv_statements_3_0= ruleStatement ) )+ ruleBlockEnd otherlv_5= '.' ) ;
    public final EObject ruleBlock() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject lv_statements_3_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:114:2: ( ( (otherlv_0= 'Start' | otherlv_1= 'start' ) otherlv_2= ':' ( (lv_statements_3_0= ruleStatement ) )+ ruleBlockEnd otherlv_5= '.' ) )
            // InternalRailSL.g:115:2: ( (otherlv_0= 'Start' | otherlv_1= 'start' ) otherlv_2= ':' ( (lv_statements_3_0= ruleStatement ) )+ ruleBlockEnd otherlv_5= '.' )
            {
            // InternalRailSL.g:115:2: ( (otherlv_0= 'Start' | otherlv_1= 'start' ) otherlv_2= ':' ( (lv_statements_3_0= ruleStatement ) )+ ruleBlockEnd otherlv_5= '.' )
            // InternalRailSL.g:116:3: (otherlv_0= 'Start' | otherlv_1= 'start' ) otherlv_2= ':' ( (lv_statements_3_0= ruleStatement ) )+ ruleBlockEnd otherlv_5= '.'
            {
            // InternalRailSL.g:116:3: (otherlv_0= 'Start' | otherlv_1= 'start' )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==11) ) {
                alt1=1;
            }
            else if ( (LA1_0==12) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalRailSL.g:117:4: otherlv_0= 'Start'
                    {
                    otherlv_0=(Token)match(input,11,FOLLOW_3); 

                    				newLeafNode(otherlv_0, grammarAccess.getBlockAccess().getStartKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:122:4: otherlv_1= 'start'
                    {
                    otherlv_1=(Token)match(input,12,FOLLOW_3); 

                    				newLeafNode(otherlv_1, grammarAccess.getBlockAccess().getStartKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,13,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getBlockAccess().getColonKeyword_1());
            		
            // InternalRailSL.g:131:3: ( (lv_statements_3_0= ruleStatement ) )+
            int cnt2=0;
            loop2:
            do {
                int alt2=2;
                int LA2_0 = input.LA(1);

                if ( ((LA2_0>=11 && LA2_0<=12)||(LA2_0>=17 && LA2_0<=18)||(LA2_0>=26 && LA2_0<=27)||(LA2_0>=36 && LA2_0<=37)||(LA2_0>=41 && LA2_0<=42)||(LA2_0>=53 && LA2_0<=60)) ) {
                    alt2=1;
                }


                switch (alt2) {
            	case 1 :
            	    // InternalRailSL.g:132:4: (lv_statements_3_0= ruleStatement )
            	    {
            	    // InternalRailSL.g:132:4: (lv_statements_3_0= ruleStatement )
            	    // InternalRailSL.g:133:5: lv_statements_3_0= ruleStatement
            	    {

            	    					newCompositeNode(grammarAccess.getBlockAccess().getStatementsStatementParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_5);
            	    lv_statements_3_0=ruleStatement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getBlockRule());
            	    					}
            	    					add(
            	    						current,
            	    						"statements",
            	    						lv_statements_3_0,
            	    						"de.cau.cs.kieler.railsl.RailSL.Statement");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt2 >= 1 ) break loop2;
                        EarlyExitException eee =
                            new EarlyExitException(2, input);
                        throw eee;
                }
                cnt2++;
            } while (true);


            			newCompositeNode(grammarAccess.getBlockAccess().getBlockEndParserRuleCall_3());
            		
            pushFollow(FOLLOW_6);
            ruleBlockEnd();

            state._fsp--;


            			afterParserOrEnumRuleCall();
            		
            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getBlockAccess().getFullStopKeyword_4());
            		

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
    // $ANTLR end "ruleBlock"


    // $ANTLR start "entryRuleBlockEnd"
    // InternalRailSL.g:165:1: entryRuleBlockEnd returns [String current=null] : iv_ruleBlockEnd= ruleBlockEnd EOF ;
    public final String entryRuleBlockEnd() throws RecognitionException {
        String current = null;

        AntlrDatatypeRuleToken iv_ruleBlockEnd = null;


        try {
            // InternalRailSL.g:165:48: (iv_ruleBlockEnd= ruleBlockEnd EOF )
            // InternalRailSL.g:166:2: iv_ruleBlockEnd= ruleBlockEnd EOF
            {
             newCompositeNode(grammarAccess.getBlockEndRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBlockEnd=ruleBlockEnd();

            state._fsp--;

             current =iv_ruleBlockEnd.getText(); 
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
    // $ANTLR end "entryRuleBlockEnd"


    // $ANTLR start "ruleBlockEnd"
    // InternalRailSL.g:172:1: ruleBlockEnd returns [AntlrDatatypeRuleToken current=new AntlrDatatypeRuleToken()] : (kw= 'End' | kw= 'end' ) ;
    public final AntlrDatatypeRuleToken ruleBlockEnd() throws RecognitionException {
        AntlrDatatypeRuleToken current = new AntlrDatatypeRuleToken();

        Token kw=null;


        	enterRule();

        try {
            // InternalRailSL.g:178:2: ( (kw= 'End' | kw= 'end' ) )
            // InternalRailSL.g:179:2: (kw= 'End' | kw= 'end' )
            {
            // InternalRailSL.g:179:2: (kw= 'End' | kw= 'end' )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==15) ) {
                alt3=1;
            }
            else if ( (LA3_0==16) ) {
                alt3=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalRailSL.g:180:3: kw= 'End'
                    {
                    kw=(Token)match(input,15,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBlockEndAccess().getEndKeyword_0());
                    		

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:186:3: kw= 'end'
                    {
                    kw=(Token)match(input,16,FOLLOW_2); 

                    			current.merge(kw);
                    			newLeafNode(kw, grammarAccess.getBlockEndAccess().getEndKeyword_1());
                    		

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
    // $ANTLR end "ruleBlockEnd"


    // $ANTLR start "entryRuleStatement"
    // InternalRailSL.g:195:1: entryRuleStatement returns [EObject current=null] : iv_ruleStatement= ruleStatement EOF ;
    public final EObject entryRuleStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleStatement = null;


        try {
            // InternalRailSL.g:195:50: (iv_ruleStatement= ruleStatement EOF )
            // InternalRailSL.g:196:2: iv_ruleStatement= ruleStatement EOF
            {
             newCompositeNode(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleStatement=ruleStatement();

            state._fsp--;

             current =iv_ruleStatement; 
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
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalRailSL.g:202:1: ruleStatement returns [EObject current=null] : (this_SetStatement_0= ruleSetStatement | this_WaitStatement_1= ruleWaitStatement | this_OpStatement_2= ruleOpStatement | this_ConditionalStatement_3= ruleConditionalStatement | this_ParallelStatement_4= ruleParallelStatement | this_Block_5= ruleBlock ) ;
    public final EObject ruleStatement() throws RecognitionException {
        EObject current = null;

        EObject this_SetStatement_0 = null;

        EObject this_WaitStatement_1 = null;

        EObject this_OpStatement_2 = null;

        EObject this_ConditionalStatement_3 = null;

        EObject this_ParallelStatement_4 = null;

        EObject this_Block_5 = null;



        	enterRule();

        try {
            // InternalRailSL.g:208:2: ( (this_SetStatement_0= ruleSetStatement | this_WaitStatement_1= ruleWaitStatement | this_OpStatement_2= ruleOpStatement | this_ConditionalStatement_3= ruleConditionalStatement | this_ParallelStatement_4= ruleParallelStatement | this_Block_5= ruleBlock ) )
            // InternalRailSL.g:209:2: (this_SetStatement_0= ruleSetStatement | this_WaitStatement_1= ruleWaitStatement | this_OpStatement_2= ruleOpStatement | this_ConditionalStatement_3= ruleConditionalStatement | this_ParallelStatement_4= ruleParallelStatement | this_Block_5= ruleBlock )
            {
            // InternalRailSL.g:209:2: (this_SetStatement_0= ruleSetStatement | this_WaitStatement_1= ruleWaitStatement | this_OpStatement_2= ruleOpStatement | this_ConditionalStatement_3= ruleConditionalStatement | this_ParallelStatement_4= ruleParallelStatement | this_Block_5= ruleBlock )
            int alt4=6;
            switch ( input.LA(1) ) {
            case 17:
            case 18:
            case 57:
            case 58:
            case 59:
            case 60:
                {
                alt4=1;
                }
                break;
            case 26:
                {
                int LA4_2 = input.LA(2);

                if ( (LA4_2==13) ) {
                    alt4=4;
                }
                else if ( (LA4_2==RULE_INT||LA4_2==28||LA4_2==31) ) {
                    alt4=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 2, input);

                    throw nvae;
                }
                }
                break;
            case 27:
                {
                int LA4_3 = input.LA(2);

                if ( (LA4_3==RULE_INT||LA4_3==28||LA4_3==31) ) {
                    alt4=2;
                }
                else if ( (LA4_3==13) ) {
                    alt4=4;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 3, input);

                    throw nvae;
                }
                }
                break;
            case 36:
            case 37:
            case 53:
            case 54:
            case 55:
            case 56:
                {
                alt4=3;
                }
                break;
            case 41:
            case 42:
                {
                alt4=5;
                }
                break;
            case 11:
            case 12:
                {
                alt4=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalRailSL.g:210:3: this_SetStatement_0= ruleSetStatement
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getSetStatementParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_SetStatement_0=ruleSetStatement();

                    state._fsp--;


                    			current = this_SetStatement_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:219:3: this_WaitStatement_1= ruleWaitStatement
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getWaitStatementParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_WaitStatement_1=ruleWaitStatement();

                    state._fsp--;


                    			current = this_WaitStatement_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRailSL.g:228:3: this_OpStatement_2= ruleOpStatement
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getOpStatementParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_OpStatement_2=ruleOpStatement();

                    state._fsp--;


                    			current = this_OpStatement_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalRailSL.g:237:3: this_ConditionalStatement_3= ruleConditionalStatement
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getConditionalStatementParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_ConditionalStatement_3=ruleConditionalStatement();

                    state._fsp--;


                    			current = this_ConditionalStatement_3;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 5 :
                    // InternalRailSL.g:246:3: this_ParallelStatement_4= ruleParallelStatement
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getParallelStatementParserRuleCall_4());
                    		
                    pushFollow(FOLLOW_2);
                    this_ParallelStatement_4=ruleParallelStatement();

                    state._fsp--;


                    			current = this_ParallelStatement_4;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 6 :
                    // InternalRailSL.g:255:3: this_Block_5= ruleBlock
                    {

                    			newCompositeNode(grammarAccess.getStatementAccess().getBlockParserRuleCall_5());
                    		
                    pushFollow(FOLLOW_2);
                    this_Block_5=ruleBlock();

                    state._fsp--;


                    			current = this_Block_5;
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
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleSetStatement"
    // InternalRailSL.g:267:1: entryRuleSetStatement returns [EObject current=null] : iv_ruleSetStatement= ruleSetStatement EOF ;
    public final EObject entryRuleSetStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleSetStatement = null;


        try {
            // InternalRailSL.g:267:53: (iv_ruleSetStatement= ruleSetStatement EOF )
            // InternalRailSL.g:268:2: iv_ruleSetStatement= ruleSetStatement EOF
            {
             newCompositeNode(grammarAccess.getSetStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleSetStatement=ruleSetStatement();

            state._fsp--;

             current =iv_ruleSetStatement; 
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
    // $ANTLR end "entryRuleSetStatement"


    // $ANTLR start "ruleSetStatement"
    // InternalRailSL.g:274:1: ruleSetStatement returns [EObject current=null] : (this_TrackStatement_0= ruleTrackStatement | this_PointStatement_1= rulePointStatement | this_LineStatement_2= ruleLineStatement | this_BellStatement_3= ruleBellStatement ) ;
    public final EObject ruleSetStatement() throws RecognitionException {
        EObject current = null;

        EObject this_TrackStatement_0 = null;

        EObject this_PointStatement_1 = null;

        EObject this_LineStatement_2 = null;

        EObject this_BellStatement_3 = null;



        	enterRule();

        try {
            // InternalRailSL.g:280:2: ( (this_TrackStatement_0= ruleTrackStatement | this_PointStatement_1= rulePointStatement | this_LineStatement_2= ruleLineStatement | this_BellStatement_3= ruleBellStatement ) )
            // InternalRailSL.g:281:2: (this_TrackStatement_0= ruleTrackStatement | this_PointStatement_1= rulePointStatement | this_LineStatement_2= ruleLineStatement | this_BellStatement_3= ruleBellStatement )
            {
            // InternalRailSL.g:281:2: (this_TrackStatement_0= ruleTrackStatement | this_PointStatement_1= rulePointStatement | this_LineStatement_2= ruleLineStatement | this_BellStatement_3= ruleBellStatement )
            int alt5=4;
            switch ( input.LA(1) ) {
            case 17:
                {
                switch ( input.LA(2) ) {
                case 25:
                    {
                    alt5=2;
                    }
                    break;
                case 19:
                    {
                    alt5=3;
                    }
                    break;
                case 24:
                    {
                    alt5=1;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 1, input);

                    throw nvae;
                }

                }
                break;
            case 18:
                {
                switch ( input.LA(2) ) {
                case 25:
                    {
                    alt5=2;
                    }
                    break;
                case 19:
                    {
                    alt5=3;
                    }
                    break;
                case 24:
                    {
                    alt5=1;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 5, 2, input);

                    throw nvae;
                }

                }
                break;
            case 57:
            case 58:
            case 59:
            case 60:
                {
                alt5=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }

            switch (alt5) {
                case 1 :
                    // InternalRailSL.g:282:3: this_TrackStatement_0= ruleTrackStatement
                    {

                    			newCompositeNode(grammarAccess.getSetStatementAccess().getTrackStatementParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_TrackStatement_0=ruleTrackStatement();

                    state._fsp--;


                    			current = this_TrackStatement_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:291:3: this_PointStatement_1= rulePointStatement
                    {

                    			newCompositeNode(grammarAccess.getSetStatementAccess().getPointStatementParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_PointStatement_1=rulePointStatement();

                    state._fsp--;


                    			current = this_PointStatement_1;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 3 :
                    // InternalRailSL.g:300:3: this_LineStatement_2= ruleLineStatement
                    {

                    			newCompositeNode(grammarAccess.getSetStatementAccess().getLineStatementParserRuleCall_2());
                    		
                    pushFollow(FOLLOW_2);
                    this_LineStatement_2=ruleLineStatement();

                    state._fsp--;


                    			current = this_LineStatement_2;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 4 :
                    // InternalRailSL.g:309:3: this_BellStatement_3= ruleBellStatement
                    {

                    			newCompositeNode(grammarAccess.getSetStatementAccess().getBellStatementParserRuleCall_3());
                    		
                    pushFollow(FOLLOW_2);
                    this_BellStatement_3=ruleBellStatement();

                    state._fsp--;


                    			current = this_BellStatement_3;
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
    // $ANTLR end "ruleSetStatement"


    // $ANTLR start "entryRuleLineStatement"
    // InternalRailSL.g:321:1: entryRuleLineStatement returns [EObject current=null] : iv_ruleLineStatement= ruleLineStatement EOF ;
    public final EObject entryRuleLineStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLineStatement = null;


        try {
            // InternalRailSL.g:321:54: (iv_ruleLineStatement= ruleLineStatement EOF )
            // InternalRailSL.g:322:2: iv_ruleLineStatement= ruleLineStatement EOF
            {
             newCompositeNode(grammarAccess.getLineStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLineStatement=ruleLineStatement();

            state._fsp--;

             current =iv_ruleLineStatement; 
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
    // $ANTLR end "entryRuleLineStatement"


    // $ANTLR start "ruleLineStatement"
    // InternalRailSL.g:328:1: ruleLineStatement returns [EObject current=null] : ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'line' ( (lv_railLines_3_0= ruleRailLine ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' ) ;
    public final EObject ruleLineStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token lv_reverse_10_0=null;
        Token otherlv_11=null;
        Enumerator lv_railLines_3_0 = null;

        Enumerator lv_railLines_6_0 = null;

        Enumerator lv_speed_8_0 = null;

        Enumerator lv_speed_9_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:334:2: ( ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'line' ( (lv_railLines_3_0= ruleRailLine ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' ) )
            // InternalRailSL.g:335:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'line' ( (lv_railLines_3_0= ruleRailLine ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' )
            {
            // InternalRailSL.g:335:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'line' ( (lv_railLines_3_0= ruleRailLine ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' )
            // InternalRailSL.g:336:3: (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'line' ( (lv_railLines_3_0= ruleRailLine ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.'
            {
            // InternalRailSL.g:336:3: (otherlv_0= 'Set' | otherlv_1= 'set' )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==17) ) {
                alt6=1;
            }
            else if ( (LA6_0==18) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalRailSL.g:337:4: otherlv_0= 'Set'
                    {
                    otherlv_0=(Token)match(input,17,FOLLOW_7); 

                    				newLeafNode(otherlv_0, grammarAccess.getLineStatementAccess().getSetKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:342:4: otherlv_1= 'set'
                    {
                    otherlv_1=(Token)match(input,18,FOLLOW_7); 

                    				newLeafNode(otherlv_1, grammarAccess.getLineStatementAccess().getSetKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,19,FOLLOW_8); 

            			newLeafNode(otherlv_2, grammarAccess.getLineStatementAccess().getLineKeyword_1());
            		
            // InternalRailSL.g:351:3: ( (lv_railLines_3_0= ruleRailLine ) )
            // InternalRailSL.g:352:4: (lv_railLines_3_0= ruleRailLine )
            {
            // InternalRailSL.g:352:4: (lv_railLines_3_0= ruleRailLine )
            // InternalRailSL.g:353:5: lv_railLines_3_0= ruleRailLine
            {

            					newCompositeNode(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_9);
            lv_railLines_3_0=ruleRailLine();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLineStatementRule());
            					}
            					add(
            						current,
            						"railLines",
            						lv_railLines_3_0,
            						"de.cau.cs.kieler.railsl.RailSL.RailLine");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRailSL.g:370:3: ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) ) )*
            loop8:
            do {
                int alt8=2;
                int LA8_0 = input.LA(1);

                if ( ((LA8_0>=20 && LA8_0<=21)) ) {
                    alt8=1;
                }


                switch (alt8) {
            	case 1 :
            	    // InternalRailSL.g:371:4: (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_railLines_6_0= ruleRailLine ) )
            	    {
            	    // InternalRailSL.g:371:4: (otherlv_4= ',' | otherlv_5= 'and' )
            	    int alt7=2;
            	    int LA7_0 = input.LA(1);

            	    if ( (LA7_0==20) ) {
            	        alt7=1;
            	    }
            	    else if ( (LA7_0==21) ) {
            	        alt7=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 7, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt7) {
            	        case 1 :
            	            // InternalRailSL.g:372:5: otherlv_4= ','
            	            {
            	            otherlv_4=(Token)match(input,20,FOLLOW_8); 

            	            					newLeafNode(otherlv_4, grammarAccess.getLineStatementAccess().getCommaKeyword_3_0_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalRailSL.g:377:5: otherlv_5= 'and'
            	            {
            	            otherlv_5=(Token)match(input,21,FOLLOW_8); 

            	            					newLeafNode(otherlv_5, grammarAccess.getLineStatementAccess().getAndKeyword_3_0_1());
            	            				

            	            }
            	            break;

            	    }

            	    // InternalRailSL.g:382:4: ( (lv_railLines_6_0= ruleRailLine ) )
            	    // InternalRailSL.g:383:5: (lv_railLines_6_0= ruleRailLine )
            	    {
            	    // InternalRailSL.g:383:5: (lv_railLines_6_0= ruleRailLine )
            	    // InternalRailSL.g:384:6: lv_railLines_6_0= ruleRailLine
            	    {

            	    						newCompositeNode(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_9);
            	    lv_railLines_6_0=ruleRailLine();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getLineStatementRule());
            	    						}
            	    						add(
            	    							current,
            	    							"railLines",
            	    							lv_railLines_6_0,
            	    							"de.cau.cs.kieler.railsl.RailSL.RailLine");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop8;
                }
            } while (true);

            otherlv_7=(Token)match(input,22,FOLLOW_10); 

            			newLeafNode(otherlv_7, grammarAccess.getLineStatementAccess().getToKeyword_4());
            		
            // InternalRailSL.g:406:3: ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==45) ) {
                alt10=1;
            }
            else if ( ((LA10_0>=46 && LA10_0<=47)) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalRailSL.g:407:4: ( (lv_speed_8_0= ruleTrackSpeedStop ) )
                    {
                    // InternalRailSL.g:407:4: ( (lv_speed_8_0= ruleTrackSpeedStop ) )
                    // InternalRailSL.g:408:5: (lv_speed_8_0= ruleTrackSpeedStop )
                    {
                    // InternalRailSL.g:408:5: (lv_speed_8_0= ruleTrackSpeedStop )
                    // InternalRailSL.g:409:6: lv_speed_8_0= ruleTrackSpeedStop
                    {

                    						newCompositeNode(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0());
                    					
                    pushFollow(FOLLOW_6);
                    lv_speed_8_0=ruleTrackSpeedStop();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getLineStatementRule());
                    						}
                    						set(
                    							current,
                    							"speed",
                    							lv_speed_8_0,
                    							"de.cau.cs.kieler.railsl.RailSL.TrackSpeedStop");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:427:4: ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? )
                    {
                    // InternalRailSL.g:427:4: ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? )
                    // InternalRailSL.g:428:5: ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )?
                    {
                    // InternalRailSL.g:428:5: ( (lv_speed_9_0= ruleTrackSpeedDrive ) )
                    // InternalRailSL.g:429:6: (lv_speed_9_0= ruleTrackSpeedDrive )
                    {
                    // InternalRailSL.g:429:6: (lv_speed_9_0= ruleTrackSpeedDrive )
                    // InternalRailSL.g:430:7: lv_speed_9_0= ruleTrackSpeedDrive
                    {

                    							newCompositeNode(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0());
                    						
                    pushFollow(FOLLOW_11);
                    lv_speed_9_0=ruleTrackSpeedDrive();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getLineStatementRule());
                    							}
                    							set(
                    								current,
                    								"speed",
                    								lv_speed_9_0,
                    								"de.cau.cs.kieler.railsl.RailSL.TrackSpeedDrive");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    // InternalRailSL.g:447:5: ( (lv_reverse_10_0= 'reverse' ) )?
                    int alt9=2;
                    int LA9_0 = input.LA(1);

                    if ( (LA9_0==23) ) {
                        alt9=1;
                    }
                    switch (alt9) {
                        case 1 :
                            // InternalRailSL.g:448:6: (lv_reverse_10_0= 'reverse' )
                            {
                            // InternalRailSL.g:448:6: (lv_reverse_10_0= 'reverse' )
                            // InternalRailSL.g:449:7: lv_reverse_10_0= 'reverse'
                            {
                            lv_reverse_10_0=(Token)match(input,23,FOLLOW_6); 

                            							newLeafNode(lv_reverse_10_0, grammarAccess.getLineStatementAccess().getReverseReverseKeyword_5_1_1_0());
                            						

                            							if (current==null) {
                            								current = createModelElement(grammarAccess.getLineStatementRule());
                            							}
                            							setWithLastConsumed(current, "reverse", lv_reverse_10_0 != null, "reverse");
                            						

                            }


                            }
                            break;

                    }


                    }


                    }
                    break;

            }

            otherlv_11=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getLineStatementAccess().getFullStopKeyword_6());
            		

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
    // $ANTLR end "ruleLineStatement"


    // $ANTLR start "entryRuleTrackStatement"
    // InternalRailSL.g:471:1: entryRuleTrackStatement returns [EObject current=null] : iv_ruleTrackStatement= ruleTrackStatement EOF ;
    public final EObject entryRuleTrackStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTrackStatement = null;


        try {
            // InternalRailSL.g:471:55: (iv_ruleTrackStatement= ruleTrackStatement EOF )
            // InternalRailSL.g:472:2: iv_ruleTrackStatement= ruleTrackStatement EOF
            {
             newCompositeNode(grammarAccess.getTrackStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTrackStatement=ruleTrackStatement();

            state._fsp--;

             current =iv_ruleTrackStatement; 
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
    // $ANTLR end "entryRuleTrackStatement"


    // $ANTLR start "ruleTrackStatement"
    // InternalRailSL.g:478:1: ruleTrackStatement returns [EObject current=null] : ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'track' ( (lv_segments_3_0= ruleRailSegment ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' ) ;
    public final EObject ruleTrackStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token lv_reverse_10_0=null;
        Token otherlv_11=null;
        Enumerator lv_segments_3_0 = null;

        Enumerator lv_segments_6_0 = null;

        Enumerator lv_speed_8_0 = null;

        Enumerator lv_speed_9_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:484:2: ( ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'track' ( (lv_segments_3_0= ruleRailSegment ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' ) )
            // InternalRailSL.g:485:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'track' ( (lv_segments_3_0= ruleRailSegment ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' )
            {
            // InternalRailSL.g:485:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'track' ( (lv_segments_3_0= ruleRailSegment ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.' )
            // InternalRailSL.g:486:3: (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'track' ( (lv_segments_3_0= ruleRailSegment ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )* otherlv_7= 'to' ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) ) otherlv_11= '.'
            {
            // InternalRailSL.g:486:3: (otherlv_0= 'Set' | otherlv_1= 'set' )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==17) ) {
                alt11=1;
            }
            else if ( (LA11_0==18) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalRailSL.g:487:4: otherlv_0= 'Set'
                    {
                    otherlv_0=(Token)match(input,17,FOLLOW_12); 

                    				newLeafNode(otherlv_0, grammarAccess.getTrackStatementAccess().getSetKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:492:4: otherlv_1= 'set'
                    {
                    otherlv_1=(Token)match(input,18,FOLLOW_12); 

                    				newLeafNode(otherlv_1, grammarAccess.getTrackStatementAccess().getSetKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,24,FOLLOW_13); 

            			newLeafNode(otherlv_2, grammarAccess.getTrackStatementAccess().getTrackKeyword_1());
            		
            // InternalRailSL.g:501:3: ( (lv_segments_3_0= ruleRailSegment ) )
            // InternalRailSL.g:502:4: (lv_segments_3_0= ruleRailSegment )
            {
            // InternalRailSL.g:502:4: (lv_segments_3_0= ruleRailSegment )
            // InternalRailSL.g:503:5: lv_segments_3_0= ruleRailSegment
            {

            					newCompositeNode(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_9);
            lv_segments_3_0=ruleRailSegment();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getTrackStatementRule());
            					}
            					add(
            						current,
            						"segments",
            						lv_segments_3_0,
            						"de.cau.cs.kieler.railsl.RailSL.RailSegment");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            // InternalRailSL.g:520:3: ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) ) )*
            loop13:
            do {
                int alt13=2;
                int LA13_0 = input.LA(1);

                if ( ((LA13_0>=20 && LA13_0<=21)) ) {
                    alt13=1;
                }


                switch (alt13) {
            	case 1 :
            	    // InternalRailSL.g:521:4: (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_segments_6_0= ruleRailSegment ) )
            	    {
            	    // InternalRailSL.g:521:4: (otherlv_4= ',' | otherlv_5= 'and' )
            	    int alt12=2;
            	    int LA12_0 = input.LA(1);

            	    if ( (LA12_0==20) ) {
            	        alt12=1;
            	    }
            	    else if ( (LA12_0==21) ) {
            	        alt12=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 12, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt12) {
            	        case 1 :
            	            // InternalRailSL.g:522:5: otherlv_4= ','
            	            {
            	            otherlv_4=(Token)match(input,20,FOLLOW_13); 

            	            					newLeafNode(otherlv_4, grammarAccess.getTrackStatementAccess().getCommaKeyword_3_0_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalRailSL.g:527:5: otherlv_5= 'and'
            	            {
            	            otherlv_5=(Token)match(input,21,FOLLOW_13); 

            	            					newLeafNode(otherlv_5, grammarAccess.getTrackStatementAccess().getAndKeyword_3_0_1());
            	            				

            	            }
            	            break;

            	    }

            	    // InternalRailSL.g:532:4: ( (lv_segments_6_0= ruleRailSegment ) )
            	    // InternalRailSL.g:533:5: (lv_segments_6_0= ruleRailSegment )
            	    {
            	    // InternalRailSL.g:533:5: (lv_segments_6_0= ruleRailSegment )
            	    // InternalRailSL.g:534:6: lv_segments_6_0= ruleRailSegment
            	    {

            	    						newCompositeNode(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_3_1_0());
            	    					
            	    pushFollow(FOLLOW_9);
            	    lv_segments_6_0=ruleRailSegment();

            	    state._fsp--;


            	    						if (current==null) {
            	    							current = createModelElementForParent(grammarAccess.getTrackStatementRule());
            	    						}
            	    						add(
            	    							current,
            	    							"segments",
            	    							lv_segments_6_0,
            	    							"de.cau.cs.kieler.railsl.RailSL.RailSegment");
            	    						afterParserOrEnumRuleCall();
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop13;
                }
            } while (true);

            otherlv_7=(Token)match(input,22,FOLLOW_10); 

            			newLeafNode(otherlv_7, grammarAccess.getTrackStatementAccess().getToKeyword_4());
            		
            // InternalRailSL.g:556:3: ( ( (lv_speed_8_0= ruleTrackSpeedStop ) ) | ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? ) )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==45) ) {
                alt15=1;
            }
            else if ( ((LA15_0>=46 && LA15_0<=47)) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalRailSL.g:557:4: ( (lv_speed_8_0= ruleTrackSpeedStop ) )
                    {
                    // InternalRailSL.g:557:4: ( (lv_speed_8_0= ruleTrackSpeedStop ) )
                    // InternalRailSL.g:558:5: (lv_speed_8_0= ruleTrackSpeedStop )
                    {
                    // InternalRailSL.g:558:5: (lv_speed_8_0= ruleTrackSpeedStop )
                    // InternalRailSL.g:559:6: lv_speed_8_0= ruleTrackSpeedStop
                    {

                    						newCompositeNode(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0());
                    					
                    pushFollow(FOLLOW_6);
                    lv_speed_8_0=ruleTrackSpeedStop();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getTrackStatementRule());
                    						}
                    						set(
                    							current,
                    							"speed",
                    							lv_speed_8_0,
                    							"de.cau.cs.kieler.railsl.RailSL.TrackSpeedStop");
                    						afterParserOrEnumRuleCall();
                    					

                    }


                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:577:4: ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? )
                    {
                    // InternalRailSL.g:577:4: ( ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )? )
                    // InternalRailSL.g:578:5: ( (lv_speed_9_0= ruleTrackSpeedDrive ) ) ( (lv_reverse_10_0= 'reverse' ) )?
                    {
                    // InternalRailSL.g:578:5: ( (lv_speed_9_0= ruleTrackSpeedDrive ) )
                    // InternalRailSL.g:579:6: (lv_speed_9_0= ruleTrackSpeedDrive )
                    {
                    // InternalRailSL.g:579:6: (lv_speed_9_0= ruleTrackSpeedDrive )
                    // InternalRailSL.g:580:7: lv_speed_9_0= ruleTrackSpeedDrive
                    {

                    							newCompositeNode(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0());
                    						
                    pushFollow(FOLLOW_11);
                    lv_speed_9_0=ruleTrackSpeedDrive();

                    state._fsp--;


                    							if (current==null) {
                    								current = createModelElementForParent(grammarAccess.getTrackStatementRule());
                    							}
                    							set(
                    								current,
                    								"speed",
                    								lv_speed_9_0,
                    								"de.cau.cs.kieler.railsl.RailSL.TrackSpeedDrive");
                    							afterParserOrEnumRuleCall();
                    						

                    }


                    }

                    // InternalRailSL.g:597:5: ( (lv_reverse_10_0= 'reverse' ) )?
                    int alt14=2;
                    int LA14_0 = input.LA(1);

                    if ( (LA14_0==23) ) {
                        alt14=1;
                    }
                    switch (alt14) {
                        case 1 :
                            // InternalRailSL.g:598:6: (lv_reverse_10_0= 'reverse' )
                            {
                            // InternalRailSL.g:598:6: (lv_reverse_10_0= 'reverse' )
                            // InternalRailSL.g:599:7: lv_reverse_10_0= 'reverse'
                            {
                            lv_reverse_10_0=(Token)match(input,23,FOLLOW_6); 

                            							newLeafNode(lv_reverse_10_0, grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0());
                            						

                            							if (current==null) {
                            								current = createModelElement(grammarAccess.getTrackStatementRule());
                            							}
                            							setWithLastConsumed(current, "reverse", lv_reverse_10_0 != null, "reverse");
                            						

                            }


                            }
                            break;

                    }


                    }


                    }
                    break;

            }

            otherlv_11=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_11, grammarAccess.getTrackStatementAccess().getFullStopKeyword_6());
            		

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
    // $ANTLR end "ruleTrackStatement"


    // $ANTLR start "entryRulePointStatement"
    // InternalRailSL.g:621:1: entryRulePointStatement returns [EObject current=null] : iv_rulePointStatement= rulePointStatement EOF ;
    public final EObject entryRulePointStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_rulePointStatement = null;


        try {
            // InternalRailSL.g:621:55: (iv_rulePointStatement= rulePointStatement EOF )
            // InternalRailSL.g:622:2: iv_rulePointStatement= rulePointStatement EOF
            {
             newCompositeNode(grammarAccess.getPointStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_rulePointStatement=rulePointStatement();

            state._fsp--;

             current =iv_rulePointStatement; 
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
    // $ANTLR end "entryRulePointStatement"


    // $ANTLR start "rulePointStatement"
    // InternalRailSL.g:628:1: rulePointStatement returns [EObject current=null] : ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'point' ( (lv_points_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )* otherlv_7= 'to' ( (lv_orientation_8_0= rulePointOrientation ) ) otherlv_9= '.' ) ;
    public final EObject rulePointStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_points_3_0=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_points_6_0=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Enumerator lv_orientation_8_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:634:2: ( ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'point' ( (lv_points_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )* otherlv_7= 'to' ( (lv_orientation_8_0= rulePointOrientation ) ) otherlv_9= '.' ) )
            // InternalRailSL.g:635:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'point' ( (lv_points_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )* otherlv_7= 'to' ( (lv_orientation_8_0= rulePointOrientation ) ) otherlv_9= '.' )
            {
            // InternalRailSL.g:635:2: ( (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'point' ( (lv_points_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )* otherlv_7= 'to' ( (lv_orientation_8_0= rulePointOrientation ) ) otherlv_9= '.' )
            // InternalRailSL.g:636:3: (otherlv_0= 'Set' | otherlv_1= 'set' ) otherlv_2= 'point' ( (lv_points_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )* otherlv_7= 'to' ( (lv_orientation_8_0= rulePointOrientation ) ) otherlv_9= '.'
            {
            // InternalRailSL.g:636:3: (otherlv_0= 'Set' | otherlv_1= 'set' )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==17) ) {
                alt16=1;
            }
            else if ( (LA16_0==18) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalRailSL.g:637:4: otherlv_0= 'Set'
                    {
                    otherlv_0=(Token)match(input,17,FOLLOW_14); 

                    				newLeafNode(otherlv_0, grammarAccess.getPointStatementAccess().getSetKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:642:4: otherlv_1= 'set'
                    {
                    otherlv_1=(Token)match(input,18,FOLLOW_14); 

                    				newLeafNode(otherlv_1, grammarAccess.getPointStatementAccess().getSetKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,25,FOLLOW_15); 

            			newLeafNode(otherlv_2, grammarAccess.getPointStatementAccess().getPointKeyword_1());
            		
            // InternalRailSL.g:651:3: ( (lv_points_3_0= RULE_INT ) )
            // InternalRailSL.g:652:4: (lv_points_3_0= RULE_INT )
            {
            // InternalRailSL.g:652:4: (lv_points_3_0= RULE_INT )
            // InternalRailSL.g:653:5: lv_points_3_0= RULE_INT
            {
            lv_points_3_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            					newLeafNode(lv_points_3_0, grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getPointStatementRule());
            					}
            					addWithLastConsumed(
            						current,
            						"points",
            						lv_points_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalRailSL.g:669:3: ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) ) )*
            loop18:
            do {
                int alt18=2;
                int LA18_0 = input.LA(1);

                if ( ((LA18_0>=20 && LA18_0<=21)) ) {
                    alt18=1;
                }


                switch (alt18) {
            	case 1 :
            	    // InternalRailSL.g:670:4: (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_points_6_0= RULE_INT ) )
            	    {
            	    // InternalRailSL.g:670:4: (otherlv_4= ',' | otherlv_5= 'and' )
            	    int alt17=2;
            	    int LA17_0 = input.LA(1);

            	    if ( (LA17_0==20) ) {
            	        alt17=1;
            	    }
            	    else if ( (LA17_0==21) ) {
            	        alt17=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 17, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt17) {
            	        case 1 :
            	            // InternalRailSL.g:671:5: otherlv_4= ','
            	            {
            	            otherlv_4=(Token)match(input,20,FOLLOW_15); 

            	            					newLeafNode(otherlv_4, grammarAccess.getPointStatementAccess().getCommaKeyword_3_0_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalRailSL.g:676:5: otherlv_5= 'and'
            	            {
            	            otherlv_5=(Token)match(input,21,FOLLOW_15); 

            	            					newLeafNode(otherlv_5, grammarAccess.getPointStatementAccess().getAndKeyword_3_0_1());
            	            				

            	            }
            	            break;

            	    }

            	    // InternalRailSL.g:681:4: ( (lv_points_6_0= RULE_INT ) )
            	    // InternalRailSL.g:682:5: (lv_points_6_0= RULE_INT )
            	    {
            	    // InternalRailSL.g:682:5: (lv_points_6_0= RULE_INT )
            	    // InternalRailSL.g:683:6: lv_points_6_0= RULE_INT
            	    {
            	    lv_points_6_0=(Token)match(input,RULE_INT,FOLLOW_9); 

            	    						newLeafNode(lv_points_6_0, grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_3_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getPointStatementRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"points",
            	    							lv_points_6_0,
            	    							"org.eclipse.xtext.common.Terminals.INT");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop18;
                }
            } while (true);

            otherlv_7=(Token)match(input,22,FOLLOW_16); 

            			newLeafNode(otherlv_7, grammarAccess.getPointStatementAccess().getToKeyword_4());
            		
            // InternalRailSL.g:704:3: ( (lv_orientation_8_0= rulePointOrientation ) )
            // InternalRailSL.g:705:4: (lv_orientation_8_0= rulePointOrientation )
            {
            // InternalRailSL.g:705:4: (lv_orientation_8_0= rulePointOrientation )
            // InternalRailSL.g:706:5: lv_orientation_8_0= rulePointOrientation
            {

            					newCompositeNode(grammarAccess.getPointStatementAccess().getOrientationPointOrientationEnumRuleCall_5_0());
            				
            pushFollow(FOLLOW_6);
            lv_orientation_8_0=rulePointOrientation();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getPointStatementRule());
            					}
            					set(
            						current,
            						"orientation",
            						lv_orientation_8_0,
            						"de.cau.cs.kieler.railsl.RailSL.PointOrientation");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getPointStatementAccess().getFullStopKeyword_6());
            		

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
    // $ANTLR end "rulePointStatement"


    // $ANTLR start "entryRuleWaitStatement"
    // InternalRailSL.g:731:1: entryRuleWaitStatement returns [EObject current=null] : iv_ruleWaitStatement= ruleWaitStatement EOF ;
    public final EObject entryRuleWaitStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleWaitStatement = null;


        try {
            // InternalRailSL.g:731:54: (iv_ruleWaitStatement= ruleWaitStatement EOF )
            // InternalRailSL.g:732:2: iv_ruleWaitStatement= ruleWaitStatement EOF
            {
             newCompositeNode(grammarAccess.getWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleWaitStatement=ruleWaitStatement();

            state._fsp--;

             current =iv_ruleWaitStatement; 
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
    // $ANTLR end "entryRuleWaitStatement"


    // $ANTLR start "ruleWaitStatement"
    // InternalRailSL.g:738:1: ruleWaitStatement returns [EObject current=null] : (this_TimeWaitStatement_0= ruleTimeWaitStatement | this_ContactWaitStatement_1= ruleContactWaitStatement ) ;
    public final EObject ruleWaitStatement() throws RecognitionException {
        EObject current = null;

        EObject this_TimeWaitStatement_0 = null;

        EObject this_ContactWaitStatement_1 = null;



        	enterRule();

        try {
            // InternalRailSL.g:744:2: ( (this_TimeWaitStatement_0= ruleTimeWaitStatement | this_ContactWaitStatement_1= ruleContactWaitStatement ) )
            // InternalRailSL.g:745:2: (this_TimeWaitStatement_0= ruleTimeWaitStatement | this_ContactWaitStatement_1= ruleContactWaitStatement )
            {
            // InternalRailSL.g:745:2: (this_TimeWaitStatement_0= ruleTimeWaitStatement | this_ContactWaitStatement_1= ruleContactWaitStatement )
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==26) ) {
                int LA19_1 = input.LA(2);

                if ( (LA19_1==31) ) {
                    alt19=2;
                }
                else if ( (LA19_1==RULE_INT||LA19_1==28) ) {
                    alt19=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 19, 1, input);

                    throw nvae;
                }
            }
            else if ( (LA19_0==27) ) {
                int LA19_2 = input.LA(2);

                if ( (LA19_2==31) ) {
                    alt19=2;
                }
                else if ( (LA19_2==RULE_INT||LA19_2==28) ) {
                    alt19=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 19, 2, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }
            switch (alt19) {
                case 1 :
                    // InternalRailSL.g:746:3: this_TimeWaitStatement_0= ruleTimeWaitStatement
                    {

                    			newCompositeNode(grammarAccess.getWaitStatementAccess().getTimeWaitStatementParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_TimeWaitStatement_0=ruleTimeWaitStatement();

                    state._fsp--;


                    			current = this_TimeWaitStatement_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:755:3: this_ContactWaitStatement_1= ruleContactWaitStatement
                    {

                    			newCompositeNode(grammarAccess.getWaitStatementAccess().getContactWaitStatementParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_ContactWaitStatement_1=ruleContactWaitStatement();

                    state._fsp--;


                    			current = this_ContactWaitStatement_1;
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
    // $ANTLR end "ruleWaitStatement"


    // $ANTLR start "entryRuleTimeWaitStatement"
    // InternalRailSL.g:767:1: entryRuleTimeWaitStatement returns [EObject current=null] : iv_ruleTimeWaitStatement= ruleTimeWaitStatement EOF ;
    public final EObject entryRuleTimeWaitStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTimeWaitStatement = null;


        try {
            // InternalRailSL.g:767:58: (iv_ruleTimeWaitStatement= ruleTimeWaitStatement EOF )
            // InternalRailSL.g:768:2: iv_ruleTimeWaitStatement= ruleTimeWaitStatement EOF
            {
             newCompositeNode(grammarAccess.getTimeWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTimeWaitStatement=ruleTimeWaitStatement();

            state._fsp--;

             current =iv_ruleTimeWaitStatement; 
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
    // $ANTLR end "entryRuleTimeWaitStatement"


    // $ANTLR start "ruleTimeWaitStatement"
    // InternalRailSL.g:774:1: ruleTimeWaitStatement returns [EObject current=null] : ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) (otherlv_2= 'for' )? ( (lv_time_3_0= RULE_INT ) ) (otherlv_4= 'seconds' | otherlv_5= 'second' ) otherlv_6= '.' ) ;
    public final EObject ruleTimeWaitStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_time_3_0=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;


        	enterRule();

        try {
            // InternalRailSL.g:780:2: ( ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) (otherlv_2= 'for' )? ( (lv_time_3_0= RULE_INT ) ) (otherlv_4= 'seconds' | otherlv_5= 'second' ) otherlv_6= '.' ) )
            // InternalRailSL.g:781:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) (otherlv_2= 'for' )? ( (lv_time_3_0= RULE_INT ) ) (otherlv_4= 'seconds' | otherlv_5= 'second' ) otherlv_6= '.' )
            {
            // InternalRailSL.g:781:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) (otherlv_2= 'for' )? ( (lv_time_3_0= RULE_INT ) ) (otherlv_4= 'seconds' | otherlv_5= 'second' ) otherlv_6= '.' )
            // InternalRailSL.g:782:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' ) (otherlv_2= 'for' )? ( (lv_time_3_0= RULE_INT ) ) (otherlv_4= 'seconds' | otherlv_5= 'second' ) otherlv_6= '.'
            {
            // InternalRailSL.g:782:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' )
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==26) ) {
                alt20=1;
            }
            else if ( (LA20_0==27) ) {
                alt20=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalRailSL.g:783:4: otherlv_0= 'Wait'
                    {
                    otherlv_0=(Token)match(input,26,FOLLOW_17); 

                    				newLeafNode(otherlv_0, grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:788:4: otherlv_1= 'wait'
                    {
                    otherlv_1=(Token)match(input,27,FOLLOW_17); 

                    				newLeafNode(otherlv_1, grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_1());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:793:3: (otherlv_2= 'for' )?
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==28) ) {
                alt21=1;
            }
            switch (alt21) {
                case 1 :
                    // InternalRailSL.g:794:4: otherlv_2= 'for'
                    {
                    otherlv_2=(Token)match(input,28,FOLLOW_15); 

                    				newLeafNode(otherlv_2, grammarAccess.getTimeWaitStatementAccess().getForKeyword_1());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:799:3: ( (lv_time_3_0= RULE_INT ) )
            // InternalRailSL.g:800:4: (lv_time_3_0= RULE_INT )
            {
            // InternalRailSL.g:800:4: (lv_time_3_0= RULE_INT )
            // InternalRailSL.g:801:5: lv_time_3_0= RULE_INT
            {
            lv_time_3_0=(Token)match(input,RULE_INT,FOLLOW_18); 

            					newLeafNode(lv_time_3_0, grammarAccess.getTimeWaitStatementAccess().getTimeINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTimeWaitStatementRule());
            					}
            					setWithLastConsumed(
            						current,
            						"time",
            						lv_time_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalRailSL.g:817:3: (otherlv_4= 'seconds' | otherlv_5= 'second' )
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==29) ) {
                alt22=1;
            }
            else if ( (LA22_0==30) ) {
                alt22=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 22, 0, input);

                throw nvae;
            }
            switch (alt22) {
                case 1 :
                    // InternalRailSL.g:818:4: otherlv_4= 'seconds'
                    {
                    otherlv_4=(Token)match(input,29,FOLLOW_6); 

                    				newLeafNode(otherlv_4, grammarAccess.getTimeWaitStatementAccess().getSecondsKeyword_3_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:823:4: otherlv_5= 'second'
                    {
                    otherlv_5=(Token)match(input,30,FOLLOW_6); 

                    				newLeafNode(otherlv_5, grammarAccess.getTimeWaitStatementAccess().getSecondKeyword_3_1());
                    			

                    }
                    break;

            }

            otherlv_6=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getTimeWaitStatementAccess().getFullStopKeyword_4());
            		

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
    // $ANTLR end "ruleTimeWaitStatement"


    // $ANTLR start "entryRuleContactWaitStatement"
    // InternalRailSL.g:836:1: entryRuleContactWaitStatement returns [EObject current=null] : iv_ruleContactWaitStatement= ruleContactWaitStatement EOF ;
    public final EObject entryRuleContactWaitStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleContactWaitStatement = null;


        try {
            // InternalRailSL.g:836:61: (iv_ruleContactWaitStatement= ruleContactWaitStatement EOF )
            // InternalRailSL.g:837:2: iv_ruleContactWaitStatement= ruleContactWaitStatement EOF
            {
             newCompositeNode(grammarAccess.getContactWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleContactWaitStatement=ruleContactWaitStatement();

            state._fsp--;

             current =iv_ruleContactWaitStatement; 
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
    // $ANTLR end "entryRuleContactWaitStatement"


    // $ANTLR start "ruleContactWaitStatement"
    // InternalRailSL.g:843:1: ruleContactWaitStatement returns [EObject current=null] : ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= 'until' ( (lv_contact_3_0= ruleContactPosition ) ) otherlv_4= 'contact' (otherlv_5= 'of' )? ( (lv_segment_6_0= ruleRailSegment ) ) otherlv_7= 'is' ( (lv_event_8_0= ruleContactEvent ) ) otherlv_9= '.' ) ;
    public final EObject ruleContactWaitStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_7=null;
        Token otherlv_9=null;
        Enumerator lv_contact_3_0 = null;

        Enumerator lv_segment_6_0 = null;

        Enumerator lv_event_8_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:849:2: ( ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= 'until' ( (lv_contact_3_0= ruleContactPosition ) ) otherlv_4= 'contact' (otherlv_5= 'of' )? ( (lv_segment_6_0= ruleRailSegment ) ) otherlv_7= 'is' ( (lv_event_8_0= ruleContactEvent ) ) otherlv_9= '.' ) )
            // InternalRailSL.g:850:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= 'until' ( (lv_contact_3_0= ruleContactPosition ) ) otherlv_4= 'contact' (otherlv_5= 'of' )? ( (lv_segment_6_0= ruleRailSegment ) ) otherlv_7= 'is' ( (lv_event_8_0= ruleContactEvent ) ) otherlv_9= '.' )
            {
            // InternalRailSL.g:850:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= 'until' ( (lv_contact_3_0= ruleContactPosition ) ) otherlv_4= 'contact' (otherlv_5= 'of' )? ( (lv_segment_6_0= ruleRailSegment ) ) otherlv_7= 'is' ( (lv_event_8_0= ruleContactEvent ) ) otherlv_9= '.' )
            // InternalRailSL.g:851:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= 'until' ( (lv_contact_3_0= ruleContactPosition ) ) otherlv_4= 'contact' (otherlv_5= 'of' )? ( (lv_segment_6_0= ruleRailSegment ) ) otherlv_7= 'is' ( (lv_event_8_0= ruleContactEvent ) ) otherlv_9= '.'
            {
            // InternalRailSL.g:851:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' )
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==26) ) {
                alt23=1;
            }
            else if ( (LA23_0==27) ) {
                alt23=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 23, 0, input);

                throw nvae;
            }
            switch (alt23) {
                case 1 :
                    // InternalRailSL.g:852:4: otherlv_0= 'Wait'
                    {
                    otherlv_0=(Token)match(input,26,FOLLOW_19); 

                    				newLeafNode(otherlv_0, grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:857:4: otherlv_1= 'wait'
                    {
                    otherlv_1=(Token)match(input,27,FOLLOW_19); 

                    				newLeafNode(otherlv_1, grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,31,FOLLOW_20); 

            			newLeafNode(otherlv_2, grammarAccess.getContactWaitStatementAccess().getUntilKeyword_1());
            		
            // InternalRailSL.g:866:3: ( (lv_contact_3_0= ruleContactPosition ) )
            // InternalRailSL.g:867:4: (lv_contact_3_0= ruleContactPosition )
            {
            // InternalRailSL.g:867:4: (lv_contact_3_0= ruleContactPosition )
            // InternalRailSL.g:868:5: lv_contact_3_0= ruleContactPosition
            {

            					newCompositeNode(grammarAccess.getContactWaitStatementAccess().getContactContactPositionEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_21);
            lv_contact_3_0=ruleContactPosition();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactWaitStatementRule());
            					}
            					set(
            						current,
            						"contact",
            						lv_contact_3_0,
            						"de.cau.cs.kieler.railsl.RailSL.ContactPosition");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_4=(Token)match(input,32,FOLLOW_22); 

            			newLeafNode(otherlv_4, grammarAccess.getContactWaitStatementAccess().getContactKeyword_3());
            		
            // InternalRailSL.g:889:3: (otherlv_5= 'of' )?
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==33) ) {
                alt24=1;
            }
            switch (alt24) {
                case 1 :
                    // InternalRailSL.g:890:4: otherlv_5= 'of'
                    {
                    otherlv_5=(Token)match(input,33,FOLLOW_13); 

                    				newLeafNode(otherlv_5, grammarAccess.getContactWaitStatementAccess().getOfKeyword_4());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:895:3: ( (lv_segment_6_0= ruleRailSegment ) )
            // InternalRailSL.g:896:4: (lv_segment_6_0= ruleRailSegment )
            {
            // InternalRailSL.g:896:4: (lv_segment_6_0= ruleRailSegment )
            // InternalRailSL.g:897:5: lv_segment_6_0= ruleRailSegment
            {

            					newCompositeNode(grammarAccess.getContactWaitStatementAccess().getSegmentRailSegmentEnumRuleCall_5_0());
            				
            pushFollow(FOLLOW_23);
            lv_segment_6_0=ruleRailSegment();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactWaitStatementRule());
            					}
            					set(
            						current,
            						"segment",
            						lv_segment_6_0,
            						"de.cau.cs.kieler.railsl.RailSL.RailSegment");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_7=(Token)match(input,34,FOLLOW_24); 

            			newLeafNode(otherlv_7, grammarAccess.getContactWaitStatementAccess().getIsKeyword_6());
            		
            // InternalRailSL.g:918:3: ( (lv_event_8_0= ruleContactEvent ) )
            // InternalRailSL.g:919:4: (lv_event_8_0= ruleContactEvent )
            {
            // InternalRailSL.g:919:4: (lv_event_8_0= ruleContactEvent )
            // InternalRailSL.g:920:5: lv_event_8_0= ruleContactEvent
            {

            					newCompositeNode(grammarAccess.getContactWaitStatementAccess().getEventContactEventEnumRuleCall_7_0());
            				
            pushFollow(FOLLOW_6);
            lv_event_8_0=ruleContactEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactWaitStatementRule());
            					}
            					set(
            						current,
            						"event",
            						lv_event_8_0,
            						"de.cau.cs.kieler.railsl.RailSL.ContactEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_9=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_9, grammarAccess.getContactWaitStatementAccess().getFullStopKeyword_8());
            		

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
    // $ANTLR end "ruleContactWaitStatement"


    // $ANTLR start "entryRuleOpStatement"
    // InternalRailSL.g:945:1: entryRuleOpStatement returns [EObject current=null] : iv_ruleOpStatement= ruleOpStatement EOF ;
    public final EObject entryRuleOpStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleOpStatement = null;


        try {
            // InternalRailSL.g:945:52: (iv_ruleOpStatement= ruleOpStatement EOF )
            // InternalRailSL.g:946:2: iv_ruleOpStatement= ruleOpStatement EOF
            {
             newCompositeNode(grammarAccess.getOpStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleOpStatement=ruleOpStatement();

            state._fsp--;

             current =iv_ruleOpStatement; 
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
    // $ANTLR end "entryRuleOpStatement"


    // $ANTLR start "ruleOpStatement"
    // InternalRailSL.g:952:1: ruleOpStatement returns [EObject current=null] : (this_CrossingStatement_0= ruleCrossingStatement | this_LightStatement_1= ruleLightStatement ) ;
    public final EObject ruleOpStatement() throws RecognitionException {
        EObject current = null;

        EObject this_CrossingStatement_0 = null;

        EObject this_LightStatement_1 = null;



        	enterRule();

        try {
            // InternalRailSL.g:958:2: ( (this_CrossingStatement_0= ruleCrossingStatement | this_LightStatement_1= ruleLightStatement ) )
            // InternalRailSL.g:959:2: (this_CrossingStatement_0= ruleCrossingStatement | this_LightStatement_1= ruleLightStatement )
            {
            // InternalRailSL.g:959:2: (this_CrossingStatement_0= ruleCrossingStatement | this_LightStatement_1= ruleLightStatement )
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( ((LA25_0>=53 && LA25_0<=56)) ) {
                alt25=1;
            }
            else if ( ((LA25_0>=36 && LA25_0<=37)) ) {
                alt25=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 25, 0, input);

                throw nvae;
            }
            switch (alt25) {
                case 1 :
                    // InternalRailSL.g:960:3: this_CrossingStatement_0= ruleCrossingStatement
                    {

                    			newCompositeNode(grammarAccess.getOpStatementAccess().getCrossingStatementParserRuleCall_0());
                    		
                    pushFollow(FOLLOW_2);
                    this_CrossingStatement_0=ruleCrossingStatement();

                    state._fsp--;


                    			current = this_CrossingStatement_0;
                    			afterParserOrEnumRuleCall();
                    		

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:969:3: this_LightStatement_1= ruleLightStatement
                    {

                    			newCompositeNode(grammarAccess.getOpStatementAccess().getLightStatementParserRuleCall_1());
                    		
                    pushFollow(FOLLOW_2);
                    this_LightStatement_1=ruleLightStatement();

                    state._fsp--;


                    			current = this_LightStatement_1;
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
    // $ANTLR end "ruleOpStatement"


    // $ANTLR start "entryRuleCrossingStatement"
    // InternalRailSL.g:981:1: entryRuleCrossingStatement returns [EObject current=null] : iv_ruleCrossingStatement= ruleCrossingStatement EOF ;
    public final EObject entryRuleCrossingStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleCrossingStatement = null;


        try {
            // InternalRailSL.g:981:58: (iv_ruleCrossingStatement= ruleCrossingStatement EOF )
            // InternalRailSL.g:982:2: iv_ruleCrossingStatement= ruleCrossingStatement EOF
            {
             newCompositeNode(grammarAccess.getCrossingStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleCrossingStatement=ruleCrossingStatement();

            state._fsp--;

             current =iv_ruleCrossingStatement; 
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
    // $ANTLR end "entryRuleCrossingStatement"


    // $ANTLR start "ruleCrossingStatement"
    // InternalRailSL.g:988:1: ruleCrossingStatement returns [EObject current=null] : ( ( (lv_mode_0_0= ruleCrossingMode ) ) otherlv_1= 'crossing' otherlv_2= '.' ) ;
    public final EObject ruleCrossingStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Enumerator lv_mode_0_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:994:2: ( ( ( (lv_mode_0_0= ruleCrossingMode ) ) otherlv_1= 'crossing' otherlv_2= '.' ) )
            // InternalRailSL.g:995:2: ( ( (lv_mode_0_0= ruleCrossingMode ) ) otherlv_1= 'crossing' otherlv_2= '.' )
            {
            // InternalRailSL.g:995:2: ( ( (lv_mode_0_0= ruleCrossingMode ) ) otherlv_1= 'crossing' otherlv_2= '.' )
            // InternalRailSL.g:996:3: ( (lv_mode_0_0= ruleCrossingMode ) ) otherlv_1= 'crossing' otherlv_2= '.'
            {
            // InternalRailSL.g:996:3: ( (lv_mode_0_0= ruleCrossingMode ) )
            // InternalRailSL.g:997:4: (lv_mode_0_0= ruleCrossingMode )
            {
            // InternalRailSL.g:997:4: (lv_mode_0_0= ruleCrossingMode )
            // InternalRailSL.g:998:5: lv_mode_0_0= ruleCrossingMode
            {

            					newCompositeNode(grammarAccess.getCrossingStatementAccess().getModeCrossingModeEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_25);
            lv_mode_0_0=ruleCrossingMode();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getCrossingStatementRule());
            					}
            					set(
            						current,
            						"mode",
            						lv_mode_0_0,
            						"de.cau.cs.kieler.railsl.RailSL.CrossingMode");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,35,FOLLOW_6); 

            			newLeafNode(otherlv_1, grammarAccess.getCrossingStatementAccess().getCrossingKeyword_1());
            		
            otherlv_2=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getCrossingStatementAccess().getFullStopKeyword_2());
            		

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
    // $ANTLR end "ruleCrossingStatement"


    // $ANTLR start "entryRuleLightStatement"
    // InternalRailSL.g:1027:1: entryRuleLightStatement returns [EObject current=null] : iv_ruleLightStatement= ruleLightStatement EOF ;
    public final EObject entryRuleLightStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleLightStatement = null;


        try {
            // InternalRailSL.g:1027:55: (iv_ruleLightStatement= ruleLightStatement EOF )
            // InternalRailSL.g:1028:2: iv_ruleLightStatement= ruleLightStatement EOF
            {
             newCompositeNode(grammarAccess.getLightStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleLightStatement=ruleLightStatement();

            state._fsp--;

             current =iv_ruleLightStatement; 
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
    // $ANTLR end "entryRuleLightStatement"


    // $ANTLR start "ruleLightStatement"
    // InternalRailSL.g:1034:1: ruleLightStatement returns [EObject current=null] : ( (otherlv_0= 'Turn' | otherlv_1= 'turn' ) otherlv_2= 'light' ( (lv_lights_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )* ( (lv_state_7_0= ruleLightMode ) ) otherlv_8= '.' ) ;
    public final EObject ruleLightStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token lv_lights_3_0=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token lv_lights_6_0=null;
        Token otherlv_8=null;
        Enumerator lv_state_7_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1040:2: ( ( (otherlv_0= 'Turn' | otherlv_1= 'turn' ) otherlv_2= 'light' ( (lv_lights_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )* ( (lv_state_7_0= ruleLightMode ) ) otherlv_8= '.' ) )
            // InternalRailSL.g:1041:2: ( (otherlv_0= 'Turn' | otherlv_1= 'turn' ) otherlv_2= 'light' ( (lv_lights_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )* ( (lv_state_7_0= ruleLightMode ) ) otherlv_8= '.' )
            {
            // InternalRailSL.g:1041:2: ( (otherlv_0= 'Turn' | otherlv_1= 'turn' ) otherlv_2= 'light' ( (lv_lights_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )* ( (lv_state_7_0= ruleLightMode ) ) otherlv_8= '.' )
            // InternalRailSL.g:1042:3: (otherlv_0= 'Turn' | otherlv_1= 'turn' ) otherlv_2= 'light' ( (lv_lights_3_0= RULE_INT ) ) ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )* ( (lv_state_7_0= ruleLightMode ) ) otherlv_8= '.'
            {
            // InternalRailSL.g:1042:3: (otherlv_0= 'Turn' | otherlv_1= 'turn' )
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==36) ) {
                alt26=1;
            }
            else if ( (LA26_0==37) ) {
                alt26=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 26, 0, input);

                throw nvae;
            }
            switch (alt26) {
                case 1 :
                    // InternalRailSL.g:1043:4: otherlv_0= 'Turn'
                    {
                    otherlv_0=(Token)match(input,36,FOLLOW_26); 

                    				newLeafNode(otherlv_0, grammarAccess.getLightStatementAccess().getTurnKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1048:4: otherlv_1= 'turn'
                    {
                    otherlv_1=(Token)match(input,37,FOLLOW_26); 

                    				newLeafNode(otherlv_1, grammarAccess.getLightStatementAccess().getTurnKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,38,FOLLOW_15); 

            			newLeafNode(otherlv_2, grammarAccess.getLightStatementAccess().getLightKeyword_1());
            		
            // InternalRailSL.g:1057:3: ( (lv_lights_3_0= RULE_INT ) )
            // InternalRailSL.g:1058:4: (lv_lights_3_0= RULE_INT )
            {
            // InternalRailSL.g:1058:4: (lv_lights_3_0= RULE_INT )
            // InternalRailSL.g:1059:5: lv_lights_3_0= RULE_INT
            {
            lv_lights_3_0=(Token)match(input,RULE_INT,FOLLOW_27); 

            					newLeafNode(lv_lights_3_0, grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_2_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getLightStatementRule());
            					}
            					addWithLastConsumed(
            						current,
            						"lights",
            						lv_lights_3_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalRailSL.g:1075:3: ( (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) ) )*
            loop28:
            do {
                int alt28=2;
                int LA28_0 = input.LA(1);

                if ( ((LA28_0>=20 && LA28_0<=21)) ) {
                    alt28=1;
                }


                switch (alt28) {
            	case 1 :
            	    // InternalRailSL.g:1076:4: (otherlv_4= ',' | otherlv_5= 'and' ) ( (lv_lights_6_0= RULE_INT ) )
            	    {
            	    // InternalRailSL.g:1076:4: (otherlv_4= ',' | otherlv_5= 'and' )
            	    int alt27=2;
            	    int LA27_0 = input.LA(1);

            	    if ( (LA27_0==20) ) {
            	        alt27=1;
            	    }
            	    else if ( (LA27_0==21) ) {
            	        alt27=2;
            	    }
            	    else {
            	        NoViableAltException nvae =
            	            new NoViableAltException("", 27, 0, input);

            	        throw nvae;
            	    }
            	    switch (alt27) {
            	        case 1 :
            	            // InternalRailSL.g:1077:5: otherlv_4= ','
            	            {
            	            otherlv_4=(Token)match(input,20,FOLLOW_15); 

            	            					newLeafNode(otherlv_4, grammarAccess.getLightStatementAccess().getCommaKeyword_3_0_0());
            	            				

            	            }
            	            break;
            	        case 2 :
            	            // InternalRailSL.g:1082:5: otherlv_5= 'and'
            	            {
            	            otherlv_5=(Token)match(input,21,FOLLOW_15); 

            	            					newLeafNode(otherlv_5, grammarAccess.getLightStatementAccess().getAndKeyword_3_0_1());
            	            				

            	            }
            	            break;

            	    }

            	    // InternalRailSL.g:1087:4: ( (lv_lights_6_0= RULE_INT ) )
            	    // InternalRailSL.g:1088:5: (lv_lights_6_0= RULE_INT )
            	    {
            	    // InternalRailSL.g:1088:5: (lv_lights_6_0= RULE_INT )
            	    // InternalRailSL.g:1089:6: lv_lights_6_0= RULE_INT
            	    {
            	    lv_lights_6_0=(Token)match(input,RULE_INT,FOLLOW_27); 

            	    						newLeafNode(lv_lights_6_0, grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_3_1_0());
            	    					

            	    						if (current==null) {
            	    							current = createModelElement(grammarAccess.getLightStatementRule());
            	    						}
            	    						addWithLastConsumed(
            	    							current,
            	    							"lights",
            	    							lv_lights_6_0,
            	    							"org.eclipse.xtext.common.Terminals.INT");
            	    					

            	    }


            	    }


            	    }
            	    break;

            	default :
            	    break loop28;
                }
            } while (true);

            // InternalRailSL.g:1106:3: ( (lv_state_7_0= ruleLightMode ) )
            // InternalRailSL.g:1107:4: (lv_state_7_0= ruleLightMode )
            {
            // InternalRailSL.g:1107:4: (lv_state_7_0= ruleLightMode )
            // InternalRailSL.g:1108:5: lv_state_7_0= ruleLightMode
            {

            					newCompositeNode(grammarAccess.getLightStatementAccess().getStateLightModeEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_6);
            lv_state_7_0=ruleLightMode();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getLightStatementRule());
            					}
            					set(
            						current,
            						"state",
            						lv_state_7_0,
            						"de.cau.cs.kieler.railsl.RailSL.LightMode");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getLightStatementAccess().getFullStopKeyword_5());
            		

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
    // $ANTLR end "ruleLightStatement"


    // $ANTLR start "entryRuleBellStatement"
    // InternalRailSL.g:1133:1: entryRuleBellStatement returns [EObject current=null] : iv_ruleBellStatement= ruleBellStatement EOF ;
    public final EObject entryRuleBellStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleBellStatement = null;


        try {
            // InternalRailSL.g:1133:54: (iv_ruleBellStatement= ruleBellStatement EOF )
            // InternalRailSL.g:1134:2: iv_ruleBellStatement= ruleBellStatement EOF
            {
             newCompositeNode(grammarAccess.getBellStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleBellStatement=ruleBellStatement();

            state._fsp--;

             current =iv_ruleBellStatement; 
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
    // $ANTLR end "entryRuleBellStatement"


    // $ANTLR start "ruleBellStatement"
    // InternalRailSL.g:1140:1: ruleBellStatement returns [EObject current=null] : ( ( (lv_muter_0_0= ruleMuteOP ) ) otherlv_1= 'bell' otherlv_2= '.' ) ;
    public final EObject ruleBellStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_1=null;
        Token otherlv_2=null;
        Enumerator lv_muter_0_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1146:2: ( ( ( (lv_muter_0_0= ruleMuteOP ) ) otherlv_1= 'bell' otherlv_2= '.' ) )
            // InternalRailSL.g:1147:2: ( ( (lv_muter_0_0= ruleMuteOP ) ) otherlv_1= 'bell' otherlv_2= '.' )
            {
            // InternalRailSL.g:1147:2: ( ( (lv_muter_0_0= ruleMuteOP ) ) otherlv_1= 'bell' otherlv_2= '.' )
            // InternalRailSL.g:1148:3: ( (lv_muter_0_0= ruleMuteOP ) ) otherlv_1= 'bell' otherlv_2= '.'
            {
            // InternalRailSL.g:1148:3: ( (lv_muter_0_0= ruleMuteOP ) )
            // InternalRailSL.g:1149:4: (lv_muter_0_0= ruleMuteOP )
            {
            // InternalRailSL.g:1149:4: (lv_muter_0_0= ruleMuteOP )
            // InternalRailSL.g:1150:5: lv_muter_0_0= ruleMuteOP
            {

            					newCompositeNode(grammarAccess.getBellStatementAccess().getMuterMuteOPEnumRuleCall_0_0());
            				
            pushFollow(FOLLOW_28);
            lv_muter_0_0=ruleMuteOP();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getBellStatementRule());
            					}
            					set(
            						current,
            						"muter",
            						lv_muter_0_0,
            						"de.cau.cs.kieler.railsl.RailSL.MuteOP");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_1=(Token)match(input,39,FOLLOW_6); 

            			newLeafNode(otherlv_1, grammarAccess.getBellStatementAccess().getBellKeyword_1());
            		
            otherlv_2=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_2, grammarAccess.getBellStatementAccess().getFullStopKeyword_2());
            		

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
    // $ANTLR end "ruleBellStatement"


    // $ANTLR start "entryRuleConditionalStatement"
    // InternalRailSL.g:1179:1: entryRuleConditionalStatement returns [EObject current=null] : iv_ruleConditionalStatement= ruleConditionalStatement EOF ;
    public final EObject entryRuleConditionalStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConditionalStatement = null;


        try {
            // InternalRailSL.g:1179:61: (iv_ruleConditionalStatement= ruleConditionalStatement EOF )
            // InternalRailSL.g:1180:2: iv_ruleConditionalStatement= ruleConditionalStatement EOF
            {
             newCompositeNode(grammarAccess.getConditionalStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConditionalStatement=ruleConditionalStatement();

            state._fsp--;

             current =iv_ruleConditionalStatement; 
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
    // $ANTLR end "entryRuleConditionalStatement"


    // $ANTLR start "ruleConditionalStatement"
    // InternalRailSL.g:1186:1: ruleConditionalStatement returns [EObject current=null] : ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= ':' ( (lv_lines_3_0= ruleConditionalLine ) )+ ruleBlockEnd otherlv_5= '.' ) ;
    public final EObject ruleConditionalStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_5=null;
        EObject lv_lines_3_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1192:2: ( ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= ':' ( (lv_lines_3_0= ruleConditionalLine ) )+ ruleBlockEnd otherlv_5= '.' ) )
            // InternalRailSL.g:1193:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= ':' ( (lv_lines_3_0= ruleConditionalLine ) )+ ruleBlockEnd otherlv_5= '.' )
            {
            // InternalRailSL.g:1193:2: ( (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= ':' ( (lv_lines_3_0= ruleConditionalLine ) )+ ruleBlockEnd otherlv_5= '.' )
            // InternalRailSL.g:1194:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' ) otherlv_2= ':' ( (lv_lines_3_0= ruleConditionalLine ) )+ ruleBlockEnd otherlv_5= '.'
            {
            // InternalRailSL.g:1194:3: (otherlv_0= 'Wait' | otherlv_1= 'wait' )
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==26) ) {
                alt29=1;
            }
            else if ( (LA29_0==27) ) {
                alt29=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }
            switch (alt29) {
                case 1 :
                    // InternalRailSL.g:1195:4: otherlv_0= 'Wait'
                    {
                    otherlv_0=(Token)match(input,26,FOLLOW_3); 

                    				newLeafNode(otherlv_0, grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1200:4: otherlv_1= 'wait'
                    {
                    otherlv_1=(Token)match(input,27,FOLLOW_3); 

                    				newLeafNode(otherlv_1, grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,13,FOLLOW_29); 

            			newLeafNode(otherlv_2, grammarAccess.getConditionalStatementAccess().getColonKeyword_1());
            		
            // InternalRailSL.g:1209:3: ( (lv_lines_3_0= ruleConditionalLine ) )+
            int cnt30=0;
            loop30:
            do {
                int alt30=2;
                int LA30_0 = input.LA(1);

                if ( (LA30_0==RULE_INT||LA30_0==28||LA30_0==31||LA30_0==40) ) {
                    alt30=1;
                }


                switch (alt30) {
            	case 1 :
            	    // InternalRailSL.g:1210:4: (lv_lines_3_0= ruleConditionalLine )
            	    {
            	    // InternalRailSL.g:1210:4: (lv_lines_3_0= ruleConditionalLine )
            	    // InternalRailSL.g:1211:5: lv_lines_3_0= ruleConditionalLine
            	    {

            	    					newCompositeNode(grammarAccess.getConditionalStatementAccess().getLinesConditionalLineParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_30);
            	    lv_lines_3_0=ruleConditionalLine();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getConditionalStatementRule());
            	    					}
            	    					add(
            	    						current,
            	    						"lines",
            	    						lv_lines_3_0,
            	    						"de.cau.cs.kieler.railsl.RailSL.ConditionalLine");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt30 >= 1 ) break loop30;
                        EarlyExitException eee =
                            new EarlyExitException(30, input);
                        throw eee;
                }
                cnt30++;
            } while (true);


            			newCompositeNode(grammarAccess.getConditionalStatementAccess().getBlockEndParserRuleCall_3());
            		
            pushFollow(FOLLOW_6);
            ruleBlockEnd();

            state._fsp--;


            			afterParserOrEnumRuleCall();
            		
            otherlv_5=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_5, grammarAccess.getConditionalStatementAccess().getFullStopKeyword_4());
            		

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
    // $ANTLR end "ruleConditionalStatement"


    // $ANTLR start "entryRuleContactConditionalLine"
    // InternalRailSL.g:1243:1: entryRuleContactConditionalLine returns [EObject current=null] : iv_ruleContactConditionalLine= ruleContactConditionalLine EOF ;
    public final EObject entryRuleContactConditionalLine() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleContactConditionalLine = null;


        try {
            // InternalRailSL.g:1243:63: (iv_ruleContactConditionalLine= ruleContactConditionalLine EOF )
            // InternalRailSL.g:1244:2: iv_ruleContactConditionalLine= ruleContactConditionalLine EOF
            {
             newCompositeNode(grammarAccess.getContactConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleContactConditionalLine=ruleContactConditionalLine();

            state._fsp--;

             current =iv_ruleContactConditionalLine; 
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
    // $ANTLR end "entryRuleContactConditionalLine"


    // $ANTLR start "ruleContactConditionalLine"
    // InternalRailSL.g:1250:1: ruleContactConditionalLine returns [EObject current=null] : ( (otherlv_0= 'Until' | otherlv_1= 'until' ) ( (lv_contact_2_0= ruleContactPosition ) ) otherlv_3= 'contact' (otherlv_4= 'of' )? ( (lv_segment_5_0= ruleRailSegment ) ) otherlv_6= 'is' ( (lv_event_7_0= ruleContactEvent ) ) otherlv_8= ':' ) ;
    public final EObject ruleContactConditionalLine() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_3=null;
        Token otherlv_4=null;
        Token otherlv_6=null;
        Token otherlv_8=null;
        Enumerator lv_contact_2_0 = null;

        Enumerator lv_segment_5_0 = null;

        Enumerator lv_event_7_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1256:2: ( ( (otherlv_0= 'Until' | otherlv_1= 'until' ) ( (lv_contact_2_0= ruleContactPosition ) ) otherlv_3= 'contact' (otherlv_4= 'of' )? ( (lv_segment_5_0= ruleRailSegment ) ) otherlv_6= 'is' ( (lv_event_7_0= ruleContactEvent ) ) otherlv_8= ':' ) )
            // InternalRailSL.g:1257:2: ( (otherlv_0= 'Until' | otherlv_1= 'until' ) ( (lv_contact_2_0= ruleContactPosition ) ) otherlv_3= 'contact' (otherlv_4= 'of' )? ( (lv_segment_5_0= ruleRailSegment ) ) otherlv_6= 'is' ( (lv_event_7_0= ruleContactEvent ) ) otherlv_8= ':' )
            {
            // InternalRailSL.g:1257:2: ( (otherlv_0= 'Until' | otherlv_1= 'until' ) ( (lv_contact_2_0= ruleContactPosition ) ) otherlv_3= 'contact' (otherlv_4= 'of' )? ( (lv_segment_5_0= ruleRailSegment ) ) otherlv_6= 'is' ( (lv_event_7_0= ruleContactEvent ) ) otherlv_8= ':' )
            // InternalRailSL.g:1258:3: (otherlv_0= 'Until' | otherlv_1= 'until' ) ( (lv_contact_2_0= ruleContactPosition ) ) otherlv_3= 'contact' (otherlv_4= 'of' )? ( (lv_segment_5_0= ruleRailSegment ) ) otherlv_6= 'is' ( (lv_event_7_0= ruleContactEvent ) ) otherlv_8= ':'
            {
            // InternalRailSL.g:1258:3: (otherlv_0= 'Until' | otherlv_1= 'until' )
            int alt31=2;
            int LA31_0 = input.LA(1);

            if ( (LA31_0==40) ) {
                alt31=1;
            }
            else if ( (LA31_0==31) ) {
                alt31=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }
            switch (alt31) {
                case 1 :
                    // InternalRailSL.g:1259:4: otherlv_0= 'Until'
                    {
                    otherlv_0=(Token)match(input,40,FOLLOW_20); 

                    				newLeafNode(otherlv_0, grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1264:4: otherlv_1= 'until'
                    {
                    otherlv_1=(Token)match(input,31,FOLLOW_20); 

                    				newLeafNode(otherlv_1, grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_1());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:1269:3: ( (lv_contact_2_0= ruleContactPosition ) )
            // InternalRailSL.g:1270:4: (lv_contact_2_0= ruleContactPosition )
            {
            // InternalRailSL.g:1270:4: (lv_contact_2_0= ruleContactPosition )
            // InternalRailSL.g:1271:5: lv_contact_2_0= ruleContactPosition
            {

            					newCompositeNode(grammarAccess.getContactConditionalLineAccess().getContactContactPositionEnumRuleCall_1_0());
            				
            pushFollow(FOLLOW_21);
            lv_contact_2_0=ruleContactPosition();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactConditionalLineRule());
            					}
            					set(
            						current,
            						"contact",
            						lv_contact_2_0,
            						"de.cau.cs.kieler.railsl.RailSL.ContactPosition");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,32,FOLLOW_22); 

            			newLeafNode(otherlv_3, grammarAccess.getContactConditionalLineAccess().getContactKeyword_2());
            		
            // InternalRailSL.g:1292:3: (otherlv_4= 'of' )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==33) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalRailSL.g:1293:4: otherlv_4= 'of'
                    {
                    otherlv_4=(Token)match(input,33,FOLLOW_13); 

                    				newLeafNode(otherlv_4, grammarAccess.getContactConditionalLineAccess().getOfKeyword_3());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:1298:3: ( (lv_segment_5_0= ruleRailSegment ) )
            // InternalRailSL.g:1299:4: (lv_segment_5_0= ruleRailSegment )
            {
            // InternalRailSL.g:1299:4: (lv_segment_5_0= ruleRailSegment )
            // InternalRailSL.g:1300:5: lv_segment_5_0= ruleRailSegment
            {

            					newCompositeNode(grammarAccess.getContactConditionalLineAccess().getSegmentRailSegmentEnumRuleCall_4_0());
            				
            pushFollow(FOLLOW_23);
            lv_segment_5_0=ruleRailSegment();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactConditionalLineRule());
            					}
            					set(
            						current,
            						"segment",
            						lv_segment_5_0,
            						"de.cau.cs.kieler.railsl.RailSL.RailSegment");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_6=(Token)match(input,34,FOLLOW_24); 

            			newLeafNode(otherlv_6, grammarAccess.getContactConditionalLineAccess().getIsKeyword_5());
            		
            // InternalRailSL.g:1321:3: ( (lv_event_7_0= ruleContactEvent ) )
            // InternalRailSL.g:1322:4: (lv_event_7_0= ruleContactEvent )
            {
            // InternalRailSL.g:1322:4: (lv_event_7_0= ruleContactEvent )
            // InternalRailSL.g:1323:5: lv_event_7_0= ruleContactEvent
            {

            					newCompositeNode(grammarAccess.getContactConditionalLineAccess().getEventContactEventEnumRuleCall_6_0());
            				
            pushFollow(FOLLOW_3);
            lv_event_7_0=ruleContactEvent();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getContactConditionalLineRule());
            					}
            					set(
            						current,
            						"event",
            						lv_event_7_0,
            						"de.cau.cs.kieler.railsl.RailSL.ContactEvent");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_8=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_8, grammarAccess.getContactConditionalLineAccess().getColonKeyword_7());
            		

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
    // $ANTLR end "ruleContactConditionalLine"


    // $ANTLR start "entryRuleTimeConditionalLine"
    // InternalRailSL.g:1348:1: entryRuleTimeConditionalLine returns [EObject current=null] : iv_ruleTimeConditionalLine= ruleTimeConditionalLine EOF ;
    public final EObject entryRuleTimeConditionalLine() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleTimeConditionalLine = null;


        try {
            // InternalRailSL.g:1348:60: (iv_ruleTimeConditionalLine= ruleTimeConditionalLine EOF )
            // InternalRailSL.g:1349:2: iv_ruleTimeConditionalLine= ruleTimeConditionalLine EOF
            {
             newCompositeNode(grammarAccess.getTimeConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleTimeConditionalLine=ruleTimeConditionalLine();

            state._fsp--;

             current =iv_ruleTimeConditionalLine; 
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
    // $ANTLR end "entryRuleTimeConditionalLine"


    // $ANTLR start "ruleTimeConditionalLine"
    // InternalRailSL.g:1355:1: ruleTimeConditionalLine returns [EObject current=null] : ( (otherlv_0= 'for' )? ( (lv_time_1_0= RULE_INT ) ) (otherlv_2= 'seconds' | otherlv_3= 'second' ) otherlv_4= ':' ) ;
    public final EObject ruleTimeConditionalLine() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token lv_time_1_0=null;
        Token otherlv_2=null;
        Token otherlv_3=null;
        Token otherlv_4=null;


        	enterRule();

        try {
            // InternalRailSL.g:1361:2: ( ( (otherlv_0= 'for' )? ( (lv_time_1_0= RULE_INT ) ) (otherlv_2= 'seconds' | otherlv_3= 'second' ) otherlv_4= ':' ) )
            // InternalRailSL.g:1362:2: ( (otherlv_0= 'for' )? ( (lv_time_1_0= RULE_INT ) ) (otherlv_2= 'seconds' | otherlv_3= 'second' ) otherlv_4= ':' )
            {
            // InternalRailSL.g:1362:2: ( (otherlv_0= 'for' )? ( (lv_time_1_0= RULE_INT ) ) (otherlv_2= 'seconds' | otherlv_3= 'second' ) otherlv_4= ':' )
            // InternalRailSL.g:1363:3: (otherlv_0= 'for' )? ( (lv_time_1_0= RULE_INT ) ) (otherlv_2= 'seconds' | otherlv_3= 'second' ) otherlv_4= ':'
            {
            // InternalRailSL.g:1363:3: (otherlv_0= 'for' )?
            int alt33=2;
            int LA33_0 = input.LA(1);

            if ( (LA33_0==28) ) {
                alt33=1;
            }
            switch (alt33) {
                case 1 :
                    // InternalRailSL.g:1364:4: otherlv_0= 'for'
                    {
                    otherlv_0=(Token)match(input,28,FOLLOW_15); 

                    				newLeafNode(otherlv_0, grammarAccess.getTimeConditionalLineAccess().getForKeyword_0());
                    			

                    }
                    break;

            }

            // InternalRailSL.g:1369:3: ( (lv_time_1_0= RULE_INT ) )
            // InternalRailSL.g:1370:4: (lv_time_1_0= RULE_INT )
            {
            // InternalRailSL.g:1370:4: (lv_time_1_0= RULE_INT )
            // InternalRailSL.g:1371:5: lv_time_1_0= RULE_INT
            {
            lv_time_1_0=(Token)match(input,RULE_INT,FOLLOW_18); 

            					newLeafNode(lv_time_1_0, grammarAccess.getTimeConditionalLineAccess().getTimeINTTerminalRuleCall_1_0());
            				

            					if (current==null) {
            						current = createModelElement(grammarAccess.getTimeConditionalLineRule());
            					}
            					setWithLastConsumed(
            						current,
            						"time",
            						lv_time_1_0,
            						"org.eclipse.xtext.common.Terminals.INT");
            				

            }


            }

            // InternalRailSL.g:1387:3: (otherlv_2= 'seconds' | otherlv_3= 'second' )
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==29) ) {
                alt34=1;
            }
            else if ( (LA34_0==30) ) {
                alt34=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }
            switch (alt34) {
                case 1 :
                    // InternalRailSL.g:1388:4: otherlv_2= 'seconds'
                    {
                    otherlv_2=(Token)match(input,29,FOLLOW_3); 

                    				newLeafNode(otherlv_2, grammarAccess.getTimeConditionalLineAccess().getSecondsKeyword_2_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1393:4: otherlv_3= 'second'
                    {
                    otherlv_3=(Token)match(input,30,FOLLOW_3); 

                    				newLeafNode(otherlv_3, grammarAccess.getTimeConditionalLineAccess().getSecondKeyword_2_1());
                    			

                    }
                    break;

            }

            otherlv_4=(Token)match(input,13,FOLLOW_2); 

            			newLeafNode(otherlv_4, grammarAccess.getTimeConditionalLineAccess().getColonKeyword_3());
            		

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
    // $ANTLR end "ruleTimeConditionalLine"


    // $ANTLR start "entryRuleConditionalLine"
    // InternalRailSL.g:1406:1: entryRuleConditionalLine returns [EObject current=null] : iv_ruleConditionalLine= ruleConditionalLine EOF ;
    public final EObject entryRuleConditionalLine() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleConditionalLine = null;


        try {
            // InternalRailSL.g:1406:56: (iv_ruleConditionalLine= ruleConditionalLine EOF )
            // InternalRailSL.g:1407:2: iv_ruleConditionalLine= ruleConditionalLine EOF
            {
             newCompositeNode(grammarAccess.getConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleConditionalLine=ruleConditionalLine();

            state._fsp--;

             current =iv_ruleConditionalLine; 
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
    // $ANTLR end "entryRuleConditionalLine"


    // $ANTLR start "ruleConditionalLine"
    // InternalRailSL.g:1413:1: ruleConditionalLine returns [EObject current=null] : ( ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) ) ( (lv_statements_1_0= ruleStatement ) )+ ( (lv_end_2_0= ruleConditionalEnd ) ) otherlv_3= '.' ) ;
    public final EObject ruleConditionalLine() throws RecognitionException {
        EObject current = null;

        Token otherlv_3=null;
        EObject lv_conditions_0_1 = null;

        EObject lv_conditions_0_2 = null;

        EObject lv_statements_1_0 = null;

        Enumerator lv_end_2_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1419:2: ( ( ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) ) ( (lv_statements_1_0= ruleStatement ) )+ ( (lv_end_2_0= ruleConditionalEnd ) ) otherlv_3= '.' ) )
            // InternalRailSL.g:1420:2: ( ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) ) ( (lv_statements_1_0= ruleStatement ) )+ ( (lv_end_2_0= ruleConditionalEnd ) ) otherlv_3= '.' )
            {
            // InternalRailSL.g:1420:2: ( ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) ) ( (lv_statements_1_0= ruleStatement ) )+ ( (lv_end_2_0= ruleConditionalEnd ) ) otherlv_3= '.' )
            // InternalRailSL.g:1421:3: ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) ) ( (lv_statements_1_0= ruleStatement ) )+ ( (lv_end_2_0= ruleConditionalEnd ) ) otherlv_3= '.'
            {
            // InternalRailSL.g:1421:3: ( ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) ) )
            // InternalRailSL.g:1422:4: ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) )
            {
            // InternalRailSL.g:1422:4: ( (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine ) )
            // InternalRailSL.g:1423:5: (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine )
            {
            // InternalRailSL.g:1423:5: (lv_conditions_0_1= ruleContactConditionalLine | lv_conditions_0_2= ruleTimeConditionalLine )
            int alt35=2;
            int LA35_0 = input.LA(1);

            if ( (LA35_0==31||LA35_0==40) ) {
                alt35=1;
            }
            else if ( (LA35_0==RULE_INT||LA35_0==28) ) {
                alt35=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 35, 0, input);

                throw nvae;
            }
            switch (alt35) {
                case 1 :
                    // InternalRailSL.g:1424:6: lv_conditions_0_1= ruleContactConditionalLine
                    {

                    						newCompositeNode(grammarAccess.getConditionalLineAccess().getConditionsContactConditionalLineParserRuleCall_0_0_0());
                    					
                    pushFollow(FOLLOW_4);
                    lv_conditions_0_1=ruleContactConditionalLine();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConditionalLineRule());
                    						}
                    						set(
                    							current,
                    							"conditions",
                    							lv_conditions_0_1,
                    							"de.cau.cs.kieler.railsl.RailSL.ContactConditionalLine");
                    						afterParserOrEnumRuleCall();
                    					

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1440:6: lv_conditions_0_2= ruleTimeConditionalLine
                    {

                    						newCompositeNode(grammarAccess.getConditionalLineAccess().getConditionsTimeConditionalLineParserRuleCall_0_0_1());
                    					
                    pushFollow(FOLLOW_4);
                    lv_conditions_0_2=ruleTimeConditionalLine();

                    state._fsp--;


                    						if (current==null) {
                    							current = createModelElementForParent(grammarAccess.getConditionalLineRule());
                    						}
                    						set(
                    							current,
                    							"conditions",
                    							lv_conditions_0_2,
                    							"de.cau.cs.kieler.railsl.RailSL.TimeConditionalLine");
                    						afterParserOrEnumRuleCall();
                    					

                    }
                    break;

            }


            }


            }

            // InternalRailSL.g:1458:3: ( (lv_statements_1_0= ruleStatement ) )+
            int cnt36=0;
            loop36:
            do {
                int alt36=2;
                int LA36_0 = input.LA(1);

                if ( ((LA36_0>=11 && LA36_0<=12)||(LA36_0>=17 && LA36_0<=18)||(LA36_0>=26 && LA36_0<=27)||(LA36_0>=36 && LA36_0<=37)||(LA36_0>=41 && LA36_0<=42)||(LA36_0>=53 && LA36_0<=60)) ) {
                    alt36=1;
                }


                switch (alt36) {
            	case 1 :
            	    // InternalRailSL.g:1459:4: (lv_statements_1_0= ruleStatement )
            	    {
            	    // InternalRailSL.g:1459:4: (lv_statements_1_0= ruleStatement )
            	    // InternalRailSL.g:1460:5: lv_statements_1_0= ruleStatement
            	    {

            	    					newCompositeNode(grammarAccess.getConditionalLineAccess().getStatementsStatementParserRuleCall_1_0());
            	    				
            	    pushFollow(FOLLOW_31);
            	    lv_statements_1_0=ruleStatement();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getConditionalLineRule());
            	    					}
            	    					add(
            	    						current,
            	    						"statements",
            	    						lv_statements_1_0,
            	    						"de.cau.cs.kieler.railsl.RailSL.Statement");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt36 >= 1 ) break loop36;
                        EarlyExitException eee =
                            new EarlyExitException(36, input);
                        throw eee;
                }
                cnt36++;
            } while (true);

            // InternalRailSL.g:1477:3: ( (lv_end_2_0= ruleConditionalEnd ) )
            // InternalRailSL.g:1478:4: (lv_end_2_0= ruleConditionalEnd )
            {
            // InternalRailSL.g:1478:4: (lv_end_2_0= ruleConditionalEnd )
            // InternalRailSL.g:1479:5: lv_end_2_0= ruleConditionalEnd
            {

            					newCompositeNode(grammarAccess.getConditionalLineAccess().getEndConditionalEndEnumRuleCall_2_0());
            				
            pushFollow(FOLLOW_6);
            lv_end_2_0=ruleConditionalEnd();

            state._fsp--;


            					if (current==null) {
            						current = createModelElementForParent(grammarAccess.getConditionalLineRule());
            					}
            					set(
            						current,
            						"end",
            						lv_end_2_0,
            						"de.cau.cs.kieler.railsl.RailSL.ConditionalEnd");
            					afterParserOrEnumRuleCall();
            				

            }


            }

            otherlv_3=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_3, grammarAccess.getConditionalLineAccess().getFullStopKeyword_3());
            		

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
    // $ANTLR end "ruleConditionalLine"


    // $ANTLR start "entryRuleParallelStatement"
    // InternalRailSL.g:1504:1: entryRuleParallelStatement returns [EObject current=null] : iv_ruleParallelStatement= ruleParallelStatement EOF ;
    public final EObject entryRuleParallelStatement() throws RecognitionException {
        EObject current = null;

        EObject iv_ruleParallelStatement = null;


        try {
            // InternalRailSL.g:1504:58: (iv_ruleParallelStatement= ruleParallelStatement EOF )
            // InternalRailSL.g:1505:2: iv_ruleParallelStatement= ruleParallelStatement EOF
            {
             newCompositeNode(grammarAccess.getParallelStatementRule()); 
            pushFollow(FOLLOW_1);
            iv_ruleParallelStatement=ruleParallelStatement();

            state._fsp--;

             current =iv_ruleParallelStatement; 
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
    // $ANTLR end "entryRuleParallelStatement"


    // $ANTLR start "ruleParallelStatement"
    // InternalRailSL.g:1511:1: ruleParallelStatement returns [EObject current=null] : ( (otherlv_0= 'Parallel' | otherlv_1= 'parallel' ) otherlv_2= ':' ( (lv_blocks_3_0= ruleBlock ) )+ (otherlv_4= 'Join' | otherlv_5= 'join' ) otherlv_6= '.' ) ;
    public final EObject ruleParallelStatement() throws RecognitionException {
        EObject current = null;

        Token otherlv_0=null;
        Token otherlv_1=null;
        Token otherlv_2=null;
        Token otherlv_4=null;
        Token otherlv_5=null;
        Token otherlv_6=null;
        EObject lv_blocks_3_0 = null;



        	enterRule();

        try {
            // InternalRailSL.g:1517:2: ( ( (otherlv_0= 'Parallel' | otherlv_1= 'parallel' ) otherlv_2= ':' ( (lv_blocks_3_0= ruleBlock ) )+ (otherlv_4= 'Join' | otherlv_5= 'join' ) otherlv_6= '.' ) )
            // InternalRailSL.g:1518:2: ( (otherlv_0= 'Parallel' | otherlv_1= 'parallel' ) otherlv_2= ':' ( (lv_blocks_3_0= ruleBlock ) )+ (otherlv_4= 'Join' | otherlv_5= 'join' ) otherlv_6= '.' )
            {
            // InternalRailSL.g:1518:2: ( (otherlv_0= 'Parallel' | otherlv_1= 'parallel' ) otherlv_2= ':' ( (lv_blocks_3_0= ruleBlock ) )+ (otherlv_4= 'Join' | otherlv_5= 'join' ) otherlv_6= '.' )
            // InternalRailSL.g:1519:3: (otherlv_0= 'Parallel' | otherlv_1= 'parallel' ) otherlv_2= ':' ( (lv_blocks_3_0= ruleBlock ) )+ (otherlv_4= 'Join' | otherlv_5= 'join' ) otherlv_6= '.'
            {
            // InternalRailSL.g:1519:3: (otherlv_0= 'Parallel' | otherlv_1= 'parallel' )
            int alt37=2;
            int LA37_0 = input.LA(1);

            if ( (LA37_0==41) ) {
                alt37=1;
            }
            else if ( (LA37_0==42) ) {
                alt37=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 37, 0, input);

                throw nvae;
            }
            switch (alt37) {
                case 1 :
                    // InternalRailSL.g:1520:4: otherlv_0= 'Parallel'
                    {
                    otherlv_0=(Token)match(input,41,FOLLOW_3); 

                    				newLeafNode(otherlv_0, grammarAccess.getParallelStatementAccess().getParallelKeyword_0_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1525:4: otherlv_1= 'parallel'
                    {
                    otherlv_1=(Token)match(input,42,FOLLOW_3); 

                    				newLeafNode(otherlv_1, grammarAccess.getParallelStatementAccess().getParallelKeyword_0_1());
                    			

                    }
                    break;

            }

            otherlv_2=(Token)match(input,13,FOLLOW_4); 

            			newLeafNode(otherlv_2, grammarAccess.getParallelStatementAccess().getColonKeyword_1());
            		
            // InternalRailSL.g:1534:3: ( (lv_blocks_3_0= ruleBlock ) )+
            int cnt38=0;
            loop38:
            do {
                int alt38=2;
                int LA38_0 = input.LA(1);

                if ( ((LA38_0>=11 && LA38_0<=12)) ) {
                    alt38=1;
                }


                switch (alt38) {
            	case 1 :
            	    // InternalRailSL.g:1535:4: (lv_blocks_3_0= ruleBlock )
            	    {
            	    // InternalRailSL.g:1535:4: (lv_blocks_3_0= ruleBlock )
            	    // InternalRailSL.g:1536:5: lv_blocks_3_0= ruleBlock
            	    {

            	    					newCompositeNode(grammarAccess.getParallelStatementAccess().getBlocksBlockParserRuleCall_2_0());
            	    				
            	    pushFollow(FOLLOW_32);
            	    lv_blocks_3_0=ruleBlock();

            	    state._fsp--;


            	    					if (current==null) {
            	    						current = createModelElementForParent(grammarAccess.getParallelStatementRule());
            	    					}
            	    					add(
            	    						current,
            	    						"blocks",
            	    						lv_blocks_3_0,
            	    						"de.cau.cs.kieler.railsl.RailSL.Block");
            	    					afterParserOrEnumRuleCall();
            	    				

            	    }


            	    }
            	    break;

            	default :
            	    if ( cnt38 >= 1 ) break loop38;
                        EarlyExitException eee =
                            new EarlyExitException(38, input);
                        throw eee;
                }
                cnt38++;
            } while (true);

            // InternalRailSL.g:1553:3: (otherlv_4= 'Join' | otherlv_5= 'join' )
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==43) ) {
                alt39=1;
            }
            else if ( (LA39_0==44) ) {
                alt39=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 39, 0, input);

                throw nvae;
            }
            switch (alt39) {
                case 1 :
                    // InternalRailSL.g:1554:4: otherlv_4= 'Join'
                    {
                    otherlv_4=(Token)match(input,43,FOLLOW_6); 

                    				newLeafNode(otherlv_4, grammarAccess.getParallelStatementAccess().getJoinKeyword_3_0());
                    			

                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1559:4: otherlv_5= 'join'
                    {
                    otherlv_5=(Token)match(input,44,FOLLOW_6); 

                    				newLeafNode(otherlv_5, grammarAccess.getParallelStatementAccess().getJoinKeyword_3_1());
                    			

                    }
                    break;

            }

            otherlv_6=(Token)match(input,14,FOLLOW_2); 

            			newLeafNode(otherlv_6, grammarAccess.getParallelStatementAccess().getFullStopKeyword_4());
            		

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
    // $ANTLR end "ruleParallelStatement"


    // $ANTLR start "ruleTrackSpeedStop"
    // InternalRailSL.g:1572:1: ruleTrackSpeedStop returns [Enumerator current=null] : (enumLiteral_0= 'stop' ) ;
    public final Enumerator ruleTrackSpeedStop() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;


        	enterRule();

        try {
            // InternalRailSL.g:1578:2: ( (enumLiteral_0= 'stop' ) )
            // InternalRailSL.g:1579:2: (enumLiteral_0= 'stop' )
            {
            // InternalRailSL.g:1579:2: (enumLiteral_0= 'stop' )
            // InternalRailSL.g:1580:3: enumLiteral_0= 'stop'
            {
            enumLiteral_0=(Token)match(input,45,FOLLOW_2); 

            			current = grammarAccess.getTrackSpeedStopAccess().getSTOPEnumLiteralDeclaration().getEnumLiteral().getInstance();
            			newLeafNode(enumLiteral_0, grammarAccess.getTrackSpeedStopAccess().getSTOPEnumLiteralDeclaration());
            		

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
    // $ANTLR end "ruleTrackSpeedStop"


    // $ANTLR start "ruleTrackSpeedDrive"
    // InternalRailSL.g:1589:1: ruleTrackSpeedDrive returns [Enumerator current=null] : ( (enumLiteral_0= 'fast' ) | (enumLiteral_1= 'slow' ) ) ;
    public final Enumerator ruleTrackSpeedDrive() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalRailSL.g:1595:2: ( ( (enumLiteral_0= 'fast' ) | (enumLiteral_1= 'slow' ) ) )
            // InternalRailSL.g:1596:2: ( (enumLiteral_0= 'fast' ) | (enumLiteral_1= 'slow' ) )
            {
            // InternalRailSL.g:1596:2: ( (enumLiteral_0= 'fast' ) | (enumLiteral_1= 'slow' ) )
            int alt40=2;
            int LA40_0 = input.LA(1);

            if ( (LA40_0==46) ) {
                alt40=1;
            }
            else if ( (LA40_0==47) ) {
                alt40=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 40, 0, input);

                throw nvae;
            }
            switch (alt40) {
                case 1 :
                    // InternalRailSL.g:1597:3: (enumLiteral_0= 'fast' )
                    {
                    // InternalRailSL.g:1597:3: (enumLiteral_0= 'fast' )
                    // InternalRailSL.g:1598:4: enumLiteral_0= 'fast'
                    {
                    enumLiteral_0=(Token)match(input,46,FOLLOW_2); 

                    				current = grammarAccess.getTrackSpeedDriveAccess().getFASTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getTrackSpeedDriveAccess().getFASTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1605:3: (enumLiteral_1= 'slow' )
                    {
                    // InternalRailSL.g:1605:3: (enumLiteral_1= 'slow' )
                    // InternalRailSL.g:1606:4: enumLiteral_1= 'slow'
                    {
                    enumLiteral_1=(Token)match(input,47,FOLLOW_2); 

                    				current = grammarAccess.getTrackSpeedDriveAccess().getSLOWEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getTrackSpeedDriveAccess().getSLOWEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleTrackSpeedDrive"


    // $ANTLR start "rulePointOrientation"
    // InternalRailSL.g:1616:1: rulePointOrientation returns [Enumerator current=null] : ( (enumLiteral_0= 'straight' ) | (enumLiteral_1= 'branch' ) ) ;
    public final Enumerator rulePointOrientation() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalRailSL.g:1622:2: ( ( (enumLiteral_0= 'straight' ) | (enumLiteral_1= 'branch' ) ) )
            // InternalRailSL.g:1623:2: ( (enumLiteral_0= 'straight' ) | (enumLiteral_1= 'branch' ) )
            {
            // InternalRailSL.g:1623:2: ( (enumLiteral_0= 'straight' ) | (enumLiteral_1= 'branch' ) )
            int alt41=2;
            int LA41_0 = input.LA(1);

            if ( (LA41_0==48) ) {
                alt41=1;
            }
            else if ( (LA41_0==49) ) {
                alt41=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 41, 0, input);

                throw nvae;
            }
            switch (alt41) {
                case 1 :
                    // InternalRailSL.g:1624:3: (enumLiteral_0= 'straight' )
                    {
                    // InternalRailSL.g:1624:3: (enumLiteral_0= 'straight' )
                    // InternalRailSL.g:1625:4: enumLiteral_0= 'straight'
                    {
                    enumLiteral_0=(Token)match(input,48,FOLLOW_2); 

                    				current = grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1632:3: (enumLiteral_1= 'branch' )
                    {
                    // InternalRailSL.g:1632:3: (enumLiteral_1= 'branch' )
                    // InternalRailSL.g:1633:4: enumLiteral_1= 'branch'
                    {
                    enumLiteral_1=(Token)match(input,49,FOLLOW_2); 

                    				current = grammarAccess.getPointOrientationAccess().getBRANCHEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getPointOrientationAccess().getBRANCHEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "rulePointOrientation"


    // $ANTLR start "ruleContactEvent"
    // InternalRailSL.g:1643:1: ruleContactEvent returns [Enumerator current=null] : ( (enumLiteral_0= 'reached' ) | (enumLiteral_1= 'passed' ) ) ;
    public final Enumerator ruleContactEvent() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalRailSL.g:1649:2: ( ( (enumLiteral_0= 'reached' ) | (enumLiteral_1= 'passed' ) ) )
            // InternalRailSL.g:1650:2: ( (enumLiteral_0= 'reached' ) | (enumLiteral_1= 'passed' ) )
            {
            // InternalRailSL.g:1650:2: ( (enumLiteral_0= 'reached' ) | (enumLiteral_1= 'passed' ) )
            int alt42=2;
            int LA42_0 = input.LA(1);

            if ( (LA42_0==50) ) {
                alt42=1;
            }
            else if ( (LA42_0==51) ) {
                alt42=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 42, 0, input);

                throw nvae;
            }
            switch (alt42) {
                case 1 :
                    // InternalRailSL.g:1651:3: (enumLiteral_0= 'reached' )
                    {
                    // InternalRailSL.g:1651:3: (enumLiteral_0= 'reached' )
                    // InternalRailSL.g:1652:4: enumLiteral_0= 'reached'
                    {
                    enumLiteral_0=(Token)match(input,50,FOLLOW_2); 

                    				current = grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1659:3: (enumLiteral_1= 'passed' )
                    {
                    // InternalRailSL.g:1659:3: (enumLiteral_1= 'passed' )
                    // InternalRailSL.g:1660:4: enumLiteral_1= 'passed'
                    {
                    enumLiteral_1=(Token)match(input,51,FOLLOW_2); 

                    				current = grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleContactEvent"


    // $ANTLR start "ruleContactPosition"
    // InternalRailSL.g:1670:1: ruleContactPosition returns [Enumerator current=null] : ( (enumLiteral_0= 'first' ) | (enumLiteral_1= 'second' ) ) ;
    public final Enumerator ruleContactPosition() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalRailSL.g:1676:2: ( ( (enumLiteral_0= 'first' ) | (enumLiteral_1= 'second' ) ) )
            // InternalRailSL.g:1677:2: ( (enumLiteral_0= 'first' ) | (enumLiteral_1= 'second' ) )
            {
            // InternalRailSL.g:1677:2: ( (enumLiteral_0= 'first' ) | (enumLiteral_1= 'second' ) )
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==52) ) {
                alt43=1;
            }
            else if ( (LA43_0==30) ) {
                alt43=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 43, 0, input);

                throw nvae;
            }
            switch (alt43) {
                case 1 :
                    // InternalRailSL.g:1678:3: (enumLiteral_0= 'first' )
                    {
                    // InternalRailSL.g:1678:3: (enumLiteral_0= 'first' )
                    // InternalRailSL.g:1679:4: enumLiteral_0= 'first'
                    {
                    enumLiteral_0=(Token)match(input,52,FOLLOW_2); 

                    				current = grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1686:3: (enumLiteral_1= 'second' )
                    {
                    // InternalRailSL.g:1686:3: (enumLiteral_1= 'second' )
                    // InternalRailSL.g:1687:4: enumLiteral_1= 'second'
                    {
                    enumLiteral_1=(Token)match(input,30,FOLLOW_2); 

                    				current = grammarAccess.getContactPositionAccess().getSECONDEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getContactPositionAccess().getSECONDEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleContactPosition"


    // $ANTLR start "ruleCrossingMode"
    // InternalRailSL.g:1697:1: ruleCrossingMode returns [Enumerator current=null] : ( (enumLiteral_0= 'Open' ) | (enumLiteral_1= 'open' ) | (enumLiteral_2= 'Close' ) | (enumLiteral_3= 'close' ) ) ;
    public final Enumerator ruleCrossingMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalRailSL.g:1703:2: ( ( (enumLiteral_0= 'Open' ) | (enumLiteral_1= 'open' ) | (enumLiteral_2= 'Close' ) | (enumLiteral_3= 'close' ) ) )
            // InternalRailSL.g:1704:2: ( (enumLiteral_0= 'Open' ) | (enumLiteral_1= 'open' ) | (enumLiteral_2= 'Close' ) | (enumLiteral_3= 'close' ) )
            {
            // InternalRailSL.g:1704:2: ( (enumLiteral_0= 'Open' ) | (enumLiteral_1= 'open' ) | (enumLiteral_2= 'Close' ) | (enumLiteral_3= 'close' ) )
            int alt44=4;
            switch ( input.LA(1) ) {
            case 53:
                {
                alt44=1;
                }
                break;
            case 54:
                {
                alt44=2;
                }
                break;
            case 55:
                {
                alt44=3;
                }
                break;
            case 56:
                {
                alt44=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 44, 0, input);

                throw nvae;
            }

            switch (alt44) {
                case 1 :
                    // InternalRailSL.g:1705:3: (enumLiteral_0= 'Open' )
                    {
                    // InternalRailSL.g:1705:3: (enumLiteral_0= 'Open' )
                    // InternalRailSL.g:1706:4: enumLiteral_0= 'Open'
                    {
                    enumLiteral_0=(Token)match(input,53,FOLLOW_2); 

                    				current = grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1713:3: (enumLiteral_1= 'open' )
                    {
                    // InternalRailSL.g:1713:3: (enumLiteral_1= 'open' )
                    // InternalRailSL.g:1714:4: enumLiteral_1= 'open'
                    {
                    enumLiteral_1=(Token)match(input,54,FOLLOW_2); 

                    				current = grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1721:3: (enumLiteral_2= 'Close' )
                    {
                    // InternalRailSL.g:1721:3: (enumLiteral_2= 'Close' )
                    // InternalRailSL.g:1722:4: enumLiteral_2= 'Close'
                    {
                    enumLiteral_2=(Token)match(input,55,FOLLOW_2); 

                    				current = grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1729:3: (enumLiteral_3= 'close' )
                    {
                    // InternalRailSL.g:1729:3: (enumLiteral_3= 'close' )
                    // InternalRailSL.g:1730:4: enumLiteral_3= 'close'
                    {
                    enumLiteral_3=(Token)match(input,56,FOLLOW_2); 

                    				current = grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_3());
                    			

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
    // $ANTLR end "ruleCrossingMode"


    // $ANTLR start "ruleMuteOP"
    // InternalRailSL.g:1740:1: ruleMuteOP returns [Enumerator current=null] : ( (enumLiteral_0= 'mute' ) | (enumLiteral_1= 'Mute' ) | (enumLiteral_2= 'unmute' ) | (enumLiteral_3= 'Unmute' ) ) ;
    public final Enumerator ruleMuteOP() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalRailSL.g:1746:2: ( ( (enumLiteral_0= 'mute' ) | (enumLiteral_1= 'Mute' ) | (enumLiteral_2= 'unmute' ) | (enumLiteral_3= 'Unmute' ) ) )
            // InternalRailSL.g:1747:2: ( (enumLiteral_0= 'mute' ) | (enumLiteral_1= 'Mute' ) | (enumLiteral_2= 'unmute' ) | (enumLiteral_3= 'Unmute' ) )
            {
            // InternalRailSL.g:1747:2: ( (enumLiteral_0= 'mute' ) | (enumLiteral_1= 'Mute' ) | (enumLiteral_2= 'unmute' ) | (enumLiteral_3= 'Unmute' ) )
            int alt45=4;
            switch ( input.LA(1) ) {
            case 57:
                {
                alt45=1;
                }
                break;
            case 58:
                {
                alt45=2;
                }
                break;
            case 59:
                {
                alt45=3;
                }
                break;
            case 60:
                {
                alt45=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 45, 0, input);

                throw nvae;
            }

            switch (alt45) {
                case 1 :
                    // InternalRailSL.g:1748:3: (enumLiteral_0= 'mute' )
                    {
                    // InternalRailSL.g:1748:3: (enumLiteral_0= 'mute' )
                    // InternalRailSL.g:1749:4: enumLiteral_0= 'mute'
                    {
                    enumLiteral_0=(Token)match(input,57,FOLLOW_2); 

                    				current = grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1756:3: (enumLiteral_1= 'Mute' )
                    {
                    // InternalRailSL.g:1756:3: (enumLiteral_1= 'Mute' )
                    // InternalRailSL.g:1757:4: enumLiteral_1= 'Mute'
                    {
                    enumLiteral_1=(Token)match(input,58,FOLLOW_2); 

                    				current = grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1764:3: (enumLiteral_2= 'unmute' )
                    {
                    // InternalRailSL.g:1764:3: (enumLiteral_2= 'unmute' )
                    // InternalRailSL.g:1765:4: enumLiteral_2= 'unmute'
                    {
                    enumLiteral_2=(Token)match(input,59,FOLLOW_2); 

                    				current = grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1772:3: (enumLiteral_3= 'Unmute' )
                    {
                    // InternalRailSL.g:1772:3: (enumLiteral_3= 'Unmute' )
                    // InternalRailSL.g:1773:4: enumLiteral_3= 'Unmute'
                    {
                    enumLiteral_3=(Token)match(input,60,FOLLOW_2); 

                    				current = grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_3());
                    			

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
    // $ANTLR end "ruleMuteOP"


    // $ANTLR start "ruleLightMode"
    // InternalRailSL.g:1783:1: ruleLightMode returns [Enumerator current=null] : ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) ) ;
    public final Enumerator ruleLightMode() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;


        	enterRule();

        try {
            // InternalRailSL.g:1789:2: ( ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) ) )
            // InternalRailSL.g:1790:2: ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) )
            {
            // InternalRailSL.g:1790:2: ( (enumLiteral_0= 'on' ) | (enumLiteral_1= 'off' ) )
            int alt46=2;
            int LA46_0 = input.LA(1);

            if ( (LA46_0==61) ) {
                alt46=1;
            }
            else if ( (LA46_0==62) ) {
                alt46=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 46, 0, input);

                throw nvae;
            }
            switch (alt46) {
                case 1 :
                    // InternalRailSL.g:1791:3: (enumLiteral_0= 'on' )
                    {
                    // InternalRailSL.g:1791:3: (enumLiteral_0= 'on' )
                    // InternalRailSL.g:1792:4: enumLiteral_0= 'on'
                    {
                    enumLiteral_0=(Token)match(input,61,FOLLOW_2); 

                    				current = grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1799:3: (enumLiteral_1= 'off' )
                    {
                    // InternalRailSL.g:1799:3: (enumLiteral_1= 'off' )
                    // InternalRailSL.g:1800:4: enumLiteral_1= 'off'
                    {
                    enumLiteral_1=(Token)match(input,62,FOLLOW_2); 

                    				current = grammarAccess.getLightModeAccess().getOFFEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getLightModeAccess().getOFFEnumLiteralDeclaration_1());
                    			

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
    // $ANTLR end "ruleLightMode"


    // $ANTLR start "ruleConditionalEnd"
    // InternalRailSL.g:1810:1: ruleConditionalEnd returns [Enumerator current=null] : ( (enumLiteral_0= 'Done' ) | (enumLiteral_1= 'done' ) | (enumLiteral_2= 'Continue' ) | (enumLiteral_3= 'continue' ) ) ;
    public final Enumerator ruleConditionalEnd() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;


        	enterRule();

        try {
            // InternalRailSL.g:1816:2: ( ( (enumLiteral_0= 'Done' ) | (enumLiteral_1= 'done' ) | (enumLiteral_2= 'Continue' ) | (enumLiteral_3= 'continue' ) ) )
            // InternalRailSL.g:1817:2: ( (enumLiteral_0= 'Done' ) | (enumLiteral_1= 'done' ) | (enumLiteral_2= 'Continue' ) | (enumLiteral_3= 'continue' ) )
            {
            // InternalRailSL.g:1817:2: ( (enumLiteral_0= 'Done' ) | (enumLiteral_1= 'done' ) | (enumLiteral_2= 'Continue' ) | (enumLiteral_3= 'continue' ) )
            int alt47=4;
            switch ( input.LA(1) ) {
            case 63:
                {
                alt47=1;
                }
                break;
            case 64:
                {
                alt47=2;
                }
                break;
            case 65:
                {
                alt47=3;
                }
                break;
            case 66:
                {
                alt47=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 47, 0, input);

                throw nvae;
            }

            switch (alt47) {
                case 1 :
                    // InternalRailSL.g:1818:3: (enumLiteral_0= 'Done' )
                    {
                    // InternalRailSL.g:1818:3: (enumLiteral_0= 'Done' )
                    // InternalRailSL.g:1819:4: enumLiteral_0= 'Done'
                    {
                    enumLiteral_0=(Token)match(input,63,FOLLOW_2); 

                    				current = grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1826:3: (enumLiteral_1= 'done' )
                    {
                    // InternalRailSL.g:1826:3: (enumLiteral_1= 'done' )
                    // InternalRailSL.g:1827:4: enumLiteral_1= 'done'
                    {
                    enumLiteral_1=(Token)match(input,64,FOLLOW_2); 

                    				current = grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1834:3: (enumLiteral_2= 'Continue' )
                    {
                    // InternalRailSL.g:1834:3: (enumLiteral_2= 'Continue' )
                    // InternalRailSL.g:1835:4: enumLiteral_2= 'Continue'
                    {
                    enumLiteral_2=(Token)match(input,65,FOLLOW_2); 

                    				current = grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1842:3: (enumLiteral_3= 'continue' )
                    {
                    // InternalRailSL.g:1842:3: (enumLiteral_3= 'continue' )
                    // InternalRailSL.g:1843:4: enumLiteral_3= 'continue'
                    {
                    enumLiteral_3=(Token)match(input,66,FOLLOW_2); 

                    				current = grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_3());
                    			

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
    // $ANTLR end "ruleConditionalEnd"


    // $ANTLR start "ruleRailLine"
    // InternalRailSL.g:1853:1: ruleRailLine returns [Enumerator current=null] : ( (enumLiteral_0= 'KH' ) | (enumLiteral_1= 'KH_LN' ) | (enumLiteral_2= 'OC' ) | (enumLiteral_3= 'OC_LN' ) | (enumLiteral_4= 'IC' ) | (enumLiteral_5= 'IC_LN' ) | (enumLiteral_6= 'OI' ) | (enumLiteral_7= 'IO' ) ) ;
    public final Enumerator ruleRailLine() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;


        	enterRule();

        try {
            // InternalRailSL.g:1859:2: ( ( (enumLiteral_0= 'KH' ) | (enumLiteral_1= 'KH_LN' ) | (enumLiteral_2= 'OC' ) | (enumLiteral_3= 'OC_LN' ) | (enumLiteral_4= 'IC' ) | (enumLiteral_5= 'IC_LN' ) | (enumLiteral_6= 'OI' ) | (enumLiteral_7= 'IO' ) ) )
            // InternalRailSL.g:1860:2: ( (enumLiteral_0= 'KH' ) | (enumLiteral_1= 'KH_LN' ) | (enumLiteral_2= 'OC' ) | (enumLiteral_3= 'OC_LN' ) | (enumLiteral_4= 'IC' ) | (enumLiteral_5= 'IC_LN' ) | (enumLiteral_6= 'OI' ) | (enumLiteral_7= 'IO' ) )
            {
            // InternalRailSL.g:1860:2: ( (enumLiteral_0= 'KH' ) | (enumLiteral_1= 'KH_LN' ) | (enumLiteral_2= 'OC' ) | (enumLiteral_3= 'OC_LN' ) | (enumLiteral_4= 'IC' ) | (enumLiteral_5= 'IC_LN' ) | (enumLiteral_6= 'OI' ) | (enumLiteral_7= 'IO' ) )
            int alt48=8;
            switch ( input.LA(1) ) {
            case 67:
                {
                alt48=1;
                }
                break;
            case 68:
                {
                alt48=2;
                }
                break;
            case 69:
                {
                alt48=3;
                }
                break;
            case 70:
                {
                alt48=4;
                }
                break;
            case 71:
                {
                alt48=5;
                }
                break;
            case 72:
                {
                alt48=6;
                }
                break;
            case 73:
                {
                alt48=7;
                }
                break;
            case 74:
                {
                alt48=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 48, 0, input);

                throw nvae;
            }

            switch (alt48) {
                case 1 :
                    // InternalRailSL.g:1861:3: (enumLiteral_0= 'KH' )
                    {
                    // InternalRailSL.g:1861:3: (enumLiteral_0= 'KH' )
                    // InternalRailSL.g:1862:4: enumLiteral_0= 'KH'
                    {
                    enumLiteral_0=(Token)match(input,67,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getKHEnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getRailLineAccess().getKHEnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1869:3: (enumLiteral_1= 'KH_LN' )
                    {
                    // InternalRailSL.g:1869:3: (enumLiteral_1= 'KH_LN' )
                    // InternalRailSL.g:1870:4: enumLiteral_1= 'KH_LN'
                    {
                    enumLiteral_1=(Token)match(input,68,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getKH_LNEnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getRailLineAccess().getKH_LNEnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1877:3: (enumLiteral_2= 'OC' )
                    {
                    // InternalRailSL.g:1877:3: (enumLiteral_2= 'OC' )
                    // InternalRailSL.g:1878:4: enumLiteral_2= 'OC'
                    {
                    enumLiteral_2=(Token)match(input,69,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getOCEnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getRailLineAccess().getOCEnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1885:3: (enumLiteral_3= 'OC_LN' )
                    {
                    // InternalRailSL.g:1885:3: (enumLiteral_3= 'OC_LN' )
                    // InternalRailSL.g:1886:4: enumLiteral_3= 'OC_LN'
                    {
                    enumLiteral_3=(Token)match(input,70,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getOC_LNEnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getRailLineAccess().getOC_LNEnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:1893:3: (enumLiteral_4= 'IC' )
                    {
                    // InternalRailSL.g:1893:3: (enumLiteral_4= 'IC' )
                    // InternalRailSL.g:1894:4: enumLiteral_4= 'IC'
                    {
                    enumLiteral_4=(Token)match(input,71,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getICEnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getRailLineAccess().getICEnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:1901:3: (enumLiteral_5= 'IC_LN' )
                    {
                    // InternalRailSL.g:1901:3: (enumLiteral_5= 'IC_LN' )
                    // InternalRailSL.g:1902:4: enumLiteral_5= 'IC_LN'
                    {
                    enumLiteral_5=(Token)match(input,72,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getIC_LNEnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getRailLineAccess().getIC_LNEnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalRailSL.g:1909:3: (enumLiteral_6= 'OI' )
                    {
                    // InternalRailSL.g:1909:3: (enumLiteral_6= 'OI' )
                    // InternalRailSL.g:1910:4: enumLiteral_6= 'OI'
                    {
                    enumLiteral_6=(Token)match(input,73,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getOIEnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getRailLineAccess().getOIEnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalRailSL.g:1917:3: (enumLiteral_7= 'IO' )
                    {
                    // InternalRailSL.g:1917:3: (enumLiteral_7= 'IO' )
                    // InternalRailSL.g:1918:4: enumLiteral_7= 'IO'
                    {
                    enumLiteral_7=(Token)match(input,74,FOLLOW_2); 

                    				current = grammarAccess.getRailLineAccess().getIOEnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getRailLineAccess().getIOEnumLiteralDeclaration_7());
                    			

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
    // $ANTLR end "ruleRailLine"


    // $ANTLR start "ruleRailSegment"
    // InternalRailSL.g:1928:1: ruleRailSegment returns [Enumerator current=null] : ( (enumLiteral_0= 'KH_ST_0' ) | (enumLiteral_1= 'KH_ST_1' ) | (enumLiteral_2= 'KH_ST_2' ) | (enumLiteral_3= 'KH_ST_3' ) | (enumLiteral_4= 'KH_ST_4' ) | (enumLiteral_5= 'KH_ST_5' ) | (enumLiteral_6= 'KH_ST_6' ) | (enumLiteral_7= 'KH_LN_0' ) | (enumLiteral_8= 'KH_LN_1' ) | (enumLiteral_9= 'KH_LN_2' ) | (enumLiteral_10= 'KH_LN_3' ) | (enumLiteral_11= 'KH_LN_4' ) | (enumLiteral_12= 'KH_LN_5' ) | (enumLiteral_13= 'KH_LN_6' ) | (enumLiteral_14= 'KH_LN_7' ) | (enumLiteral_15= 'KH_LN_8' ) | (enumLiteral_16= 'KIO_LN_0' ) | (enumLiteral_17= 'KIO_LN_1' ) | (enumLiteral_18= 'OC_ST_0' ) | (enumLiteral_19= 'OC_ST_1' ) | (enumLiteral_20= 'OC_ST_2' ) | (enumLiteral_21= 'OC_ST_3' ) | (enumLiteral_22= 'OC_ST_4' ) | (enumLiteral_23= 'OC_LN_0' ) | (enumLiteral_24= 'OC_LN_1' ) | (enumLiteral_25= 'OC_LN_2' ) | (enumLiteral_26= 'OC_LN_3' ) | (enumLiteral_27= 'OC_LN_4' ) | (enumLiteral_28= 'OC_LN_5' ) | (enumLiteral_29= 'OC_JCT_0' ) | (enumLiteral_30= 'IC_JCT_0' ) | (enumLiteral_31= 'IC_LN_0' ) | (enumLiteral_32= 'IC_LN_1' ) | (enumLiteral_33= 'IC_LN_2' ) | (enumLiteral_34= 'IC_LN_3' ) | (enumLiteral_35= 'IC_LN_4' ) | (enumLiteral_36= 'IC_LN_5' ) | (enumLiteral_37= 'IC_ST_0' ) | (enumLiteral_38= 'IC_ST_1' ) | (enumLiteral_39= 'IC_ST_2' ) | (enumLiteral_40= 'IC_ST_3' ) | (enumLiteral_41= 'IC_ST_4' ) | (enumLiteral_42= 'IO_LN_0' ) | (enumLiteral_43= 'IO_LN_1' ) | (enumLiteral_44= 'IO_LN_2' ) | (enumLiteral_45= 'OI_LN_0' ) | (enumLiteral_46= 'OI_LN_1' ) | (enumLiteral_47= 'OI_LN_2' ) ) ;
    public final Enumerator ruleRailSegment() throws RecognitionException {
        Enumerator current = null;

        Token enumLiteral_0=null;
        Token enumLiteral_1=null;
        Token enumLiteral_2=null;
        Token enumLiteral_3=null;
        Token enumLiteral_4=null;
        Token enumLiteral_5=null;
        Token enumLiteral_6=null;
        Token enumLiteral_7=null;
        Token enumLiteral_8=null;
        Token enumLiteral_9=null;
        Token enumLiteral_10=null;
        Token enumLiteral_11=null;
        Token enumLiteral_12=null;
        Token enumLiteral_13=null;
        Token enumLiteral_14=null;
        Token enumLiteral_15=null;
        Token enumLiteral_16=null;
        Token enumLiteral_17=null;
        Token enumLiteral_18=null;
        Token enumLiteral_19=null;
        Token enumLiteral_20=null;
        Token enumLiteral_21=null;
        Token enumLiteral_22=null;
        Token enumLiteral_23=null;
        Token enumLiteral_24=null;
        Token enumLiteral_25=null;
        Token enumLiteral_26=null;
        Token enumLiteral_27=null;
        Token enumLiteral_28=null;
        Token enumLiteral_29=null;
        Token enumLiteral_30=null;
        Token enumLiteral_31=null;
        Token enumLiteral_32=null;
        Token enumLiteral_33=null;
        Token enumLiteral_34=null;
        Token enumLiteral_35=null;
        Token enumLiteral_36=null;
        Token enumLiteral_37=null;
        Token enumLiteral_38=null;
        Token enumLiteral_39=null;
        Token enumLiteral_40=null;
        Token enumLiteral_41=null;
        Token enumLiteral_42=null;
        Token enumLiteral_43=null;
        Token enumLiteral_44=null;
        Token enumLiteral_45=null;
        Token enumLiteral_46=null;
        Token enumLiteral_47=null;


        	enterRule();

        try {
            // InternalRailSL.g:1934:2: ( ( (enumLiteral_0= 'KH_ST_0' ) | (enumLiteral_1= 'KH_ST_1' ) | (enumLiteral_2= 'KH_ST_2' ) | (enumLiteral_3= 'KH_ST_3' ) | (enumLiteral_4= 'KH_ST_4' ) | (enumLiteral_5= 'KH_ST_5' ) | (enumLiteral_6= 'KH_ST_6' ) | (enumLiteral_7= 'KH_LN_0' ) | (enumLiteral_8= 'KH_LN_1' ) | (enumLiteral_9= 'KH_LN_2' ) | (enumLiteral_10= 'KH_LN_3' ) | (enumLiteral_11= 'KH_LN_4' ) | (enumLiteral_12= 'KH_LN_5' ) | (enumLiteral_13= 'KH_LN_6' ) | (enumLiteral_14= 'KH_LN_7' ) | (enumLiteral_15= 'KH_LN_8' ) | (enumLiteral_16= 'KIO_LN_0' ) | (enumLiteral_17= 'KIO_LN_1' ) | (enumLiteral_18= 'OC_ST_0' ) | (enumLiteral_19= 'OC_ST_1' ) | (enumLiteral_20= 'OC_ST_2' ) | (enumLiteral_21= 'OC_ST_3' ) | (enumLiteral_22= 'OC_ST_4' ) | (enumLiteral_23= 'OC_LN_0' ) | (enumLiteral_24= 'OC_LN_1' ) | (enumLiteral_25= 'OC_LN_2' ) | (enumLiteral_26= 'OC_LN_3' ) | (enumLiteral_27= 'OC_LN_4' ) | (enumLiteral_28= 'OC_LN_5' ) | (enumLiteral_29= 'OC_JCT_0' ) | (enumLiteral_30= 'IC_JCT_0' ) | (enumLiteral_31= 'IC_LN_0' ) | (enumLiteral_32= 'IC_LN_1' ) | (enumLiteral_33= 'IC_LN_2' ) | (enumLiteral_34= 'IC_LN_3' ) | (enumLiteral_35= 'IC_LN_4' ) | (enumLiteral_36= 'IC_LN_5' ) | (enumLiteral_37= 'IC_ST_0' ) | (enumLiteral_38= 'IC_ST_1' ) | (enumLiteral_39= 'IC_ST_2' ) | (enumLiteral_40= 'IC_ST_3' ) | (enumLiteral_41= 'IC_ST_4' ) | (enumLiteral_42= 'IO_LN_0' ) | (enumLiteral_43= 'IO_LN_1' ) | (enumLiteral_44= 'IO_LN_2' ) | (enumLiteral_45= 'OI_LN_0' ) | (enumLiteral_46= 'OI_LN_1' ) | (enumLiteral_47= 'OI_LN_2' ) ) )
            // InternalRailSL.g:1935:2: ( (enumLiteral_0= 'KH_ST_0' ) | (enumLiteral_1= 'KH_ST_1' ) | (enumLiteral_2= 'KH_ST_2' ) | (enumLiteral_3= 'KH_ST_3' ) | (enumLiteral_4= 'KH_ST_4' ) | (enumLiteral_5= 'KH_ST_5' ) | (enumLiteral_6= 'KH_ST_6' ) | (enumLiteral_7= 'KH_LN_0' ) | (enumLiteral_8= 'KH_LN_1' ) | (enumLiteral_9= 'KH_LN_2' ) | (enumLiteral_10= 'KH_LN_3' ) | (enumLiteral_11= 'KH_LN_4' ) | (enumLiteral_12= 'KH_LN_5' ) | (enumLiteral_13= 'KH_LN_6' ) | (enumLiteral_14= 'KH_LN_7' ) | (enumLiteral_15= 'KH_LN_8' ) | (enumLiteral_16= 'KIO_LN_0' ) | (enumLiteral_17= 'KIO_LN_1' ) | (enumLiteral_18= 'OC_ST_0' ) | (enumLiteral_19= 'OC_ST_1' ) | (enumLiteral_20= 'OC_ST_2' ) | (enumLiteral_21= 'OC_ST_3' ) | (enumLiteral_22= 'OC_ST_4' ) | (enumLiteral_23= 'OC_LN_0' ) | (enumLiteral_24= 'OC_LN_1' ) | (enumLiteral_25= 'OC_LN_2' ) | (enumLiteral_26= 'OC_LN_3' ) | (enumLiteral_27= 'OC_LN_4' ) | (enumLiteral_28= 'OC_LN_5' ) | (enumLiteral_29= 'OC_JCT_0' ) | (enumLiteral_30= 'IC_JCT_0' ) | (enumLiteral_31= 'IC_LN_0' ) | (enumLiteral_32= 'IC_LN_1' ) | (enumLiteral_33= 'IC_LN_2' ) | (enumLiteral_34= 'IC_LN_3' ) | (enumLiteral_35= 'IC_LN_4' ) | (enumLiteral_36= 'IC_LN_5' ) | (enumLiteral_37= 'IC_ST_0' ) | (enumLiteral_38= 'IC_ST_1' ) | (enumLiteral_39= 'IC_ST_2' ) | (enumLiteral_40= 'IC_ST_3' ) | (enumLiteral_41= 'IC_ST_4' ) | (enumLiteral_42= 'IO_LN_0' ) | (enumLiteral_43= 'IO_LN_1' ) | (enumLiteral_44= 'IO_LN_2' ) | (enumLiteral_45= 'OI_LN_0' ) | (enumLiteral_46= 'OI_LN_1' ) | (enumLiteral_47= 'OI_LN_2' ) )
            {
            // InternalRailSL.g:1935:2: ( (enumLiteral_0= 'KH_ST_0' ) | (enumLiteral_1= 'KH_ST_1' ) | (enumLiteral_2= 'KH_ST_2' ) | (enumLiteral_3= 'KH_ST_3' ) | (enumLiteral_4= 'KH_ST_4' ) | (enumLiteral_5= 'KH_ST_5' ) | (enumLiteral_6= 'KH_ST_6' ) | (enumLiteral_7= 'KH_LN_0' ) | (enumLiteral_8= 'KH_LN_1' ) | (enumLiteral_9= 'KH_LN_2' ) | (enumLiteral_10= 'KH_LN_3' ) | (enumLiteral_11= 'KH_LN_4' ) | (enumLiteral_12= 'KH_LN_5' ) | (enumLiteral_13= 'KH_LN_6' ) | (enumLiteral_14= 'KH_LN_7' ) | (enumLiteral_15= 'KH_LN_8' ) | (enumLiteral_16= 'KIO_LN_0' ) | (enumLiteral_17= 'KIO_LN_1' ) | (enumLiteral_18= 'OC_ST_0' ) | (enumLiteral_19= 'OC_ST_1' ) | (enumLiteral_20= 'OC_ST_2' ) | (enumLiteral_21= 'OC_ST_3' ) | (enumLiteral_22= 'OC_ST_4' ) | (enumLiteral_23= 'OC_LN_0' ) | (enumLiteral_24= 'OC_LN_1' ) | (enumLiteral_25= 'OC_LN_2' ) | (enumLiteral_26= 'OC_LN_3' ) | (enumLiteral_27= 'OC_LN_4' ) | (enumLiteral_28= 'OC_LN_5' ) | (enumLiteral_29= 'OC_JCT_0' ) | (enumLiteral_30= 'IC_JCT_0' ) | (enumLiteral_31= 'IC_LN_0' ) | (enumLiteral_32= 'IC_LN_1' ) | (enumLiteral_33= 'IC_LN_2' ) | (enumLiteral_34= 'IC_LN_3' ) | (enumLiteral_35= 'IC_LN_4' ) | (enumLiteral_36= 'IC_LN_5' ) | (enumLiteral_37= 'IC_ST_0' ) | (enumLiteral_38= 'IC_ST_1' ) | (enumLiteral_39= 'IC_ST_2' ) | (enumLiteral_40= 'IC_ST_3' ) | (enumLiteral_41= 'IC_ST_4' ) | (enumLiteral_42= 'IO_LN_0' ) | (enumLiteral_43= 'IO_LN_1' ) | (enumLiteral_44= 'IO_LN_2' ) | (enumLiteral_45= 'OI_LN_0' ) | (enumLiteral_46= 'OI_LN_1' ) | (enumLiteral_47= 'OI_LN_2' ) )
            int alt49=48;
            switch ( input.LA(1) ) {
            case 75:
                {
                alt49=1;
                }
                break;
            case 76:
                {
                alt49=2;
                }
                break;
            case 77:
                {
                alt49=3;
                }
                break;
            case 78:
                {
                alt49=4;
                }
                break;
            case 79:
                {
                alt49=5;
                }
                break;
            case 80:
                {
                alt49=6;
                }
                break;
            case 81:
                {
                alt49=7;
                }
                break;
            case 82:
                {
                alt49=8;
                }
                break;
            case 83:
                {
                alt49=9;
                }
                break;
            case 84:
                {
                alt49=10;
                }
                break;
            case 85:
                {
                alt49=11;
                }
                break;
            case 86:
                {
                alt49=12;
                }
                break;
            case 87:
                {
                alt49=13;
                }
                break;
            case 88:
                {
                alt49=14;
                }
                break;
            case 89:
                {
                alt49=15;
                }
                break;
            case 90:
                {
                alt49=16;
                }
                break;
            case 91:
                {
                alt49=17;
                }
                break;
            case 92:
                {
                alt49=18;
                }
                break;
            case 93:
                {
                alt49=19;
                }
                break;
            case 94:
                {
                alt49=20;
                }
                break;
            case 95:
                {
                alt49=21;
                }
                break;
            case 96:
                {
                alt49=22;
                }
                break;
            case 97:
                {
                alt49=23;
                }
                break;
            case 98:
                {
                alt49=24;
                }
                break;
            case 99:
                {
                alt49=25;
                }
                break;
            case 100:
                {
                alt49=26;
                }
                break;
            case 101:
                {
                alt49=27;
                }
                break;
            case 102:
                {
                alt49=28;
                }
                break;
            case 103:
                {
                alt49=29;
                }
                break;
            case 104:
                {
                alt49=30;
                }
                break;
            case 105:
                {
                alt49=31;
                }
                break;
            case 106:
                {
                alt49=32;
                }
                break;
            case 107:
                {
                alt49=33;
                }
                break;
            case 108:
                {
                alt49=34;
                }
                break;
            case 109:
                {
                alt49=35;
                }
                break;
            case 110:
                {
                alt49=36;
                }
                break;
            case 111:
                {
                alt49=37;
                }
                break;
            case 112:
                {
                alt49=38;
                }
                break;
            case 113:
                {
                alt49=39;
                }
                break;
            case 114:
                {
                alt49=40;
                }
                break;
            case 115:
                {
                alt49=41;
                }
                break;
            case 116:
                {
                alt49=42;
                }
                break;
            case 117:
                {
                alt49=43;
                }
                break;
            case 118:
                {
                alt49=44;
                }
                break;
            case 119:
                {
                alt49=45;
                }
                break;
            case 120:
                {
                alt49=46;
                }
                break;
            case 121:
                {
                alt49=47;
                }
                break;
            case 122:
                {
                alt49=48;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 49, 0, input);

                throw nvae;
            }

            switch (alt49) {
                case 1 :
                    // InternalRailSL.g:1936:3: (enumLiteral_0= 'KH_ST_0' )
                    {
                    // InternalRailSL.g:1936:3: (enumLiteral_0= 'KH_ST_0' )
                    // InternalRailSL.g:1937:4: enumLiteral_0= 'KH_ST_0'
                    {
                    enumLiteral_0=(Token)match(input,75,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_0, grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0());
                    			

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1944:3: (enumLiteral_1= 'KH_ST_1' )
                    {
                    // InternalRailSL.g:1944:3: (enumLiteral_1= 'KH_ST_1' )
                    // InternalRailSL.g:1945:4: enumLiteral_1= 'KH_ST_1'
                    {
                    enumLiteral_1=(Token)match(input,76,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_1, grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1());
                    			

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1952:3: (enumLiteral_2= 'KH_ST_2' )
                    {
                    // InternalRailSL.g:1952:3: (enumLiteral_2= 'KH_ST_2' )
                    // InternalRailSL.g:1953:4: enumLiteral_2= 'KH_ST_2'
                    {
                    enumLiteral_2=(Token)match(input,77,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_2, grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2());
                    			

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1960:3: (enumLiteral_3= 'KH_ST_3' )
                    {
                    // InternalRailSL.g:1960:3: (enumLiteral_3= 'KH_ST_3' )
                    // InternalRailSL.g:1961:4: enumLiteral_3= 'KH_ST_3'
                    {
                    enumLiteral_3=(Token)match(input,78,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_3, grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3());
                    			

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:1968:3: (enumLiteral_4= 'KH_ST_4' )
                    {
                    // InternalRailSL.g:1968:3: (enumLiteral_4= 'KH_ST_4' )
                    // InternalRailSL.g:1969:4: enumLiteral_4= 'KH_ST_4'
                    {
                    enumLiteral_4=(Token)match(input,79,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_4, grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4());
                    			

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:1976:3: (enumLiteral_5= 'KH_ST_5' )
                    {
                    // InternalRailSL.g:1976:3: (enumLiteral_5= 'KH_ST_5' )
                    // InternalRailSL.g:1977:4: enumLiteral_5= 'KH_ST_5'
                    {
                    enumLiteral_5=(Token)match(input,80,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_5, grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5());
                    			

                    }


                    }
                    break;
                case 7 :
                    // InternalRailSL.g:1984:3: (enumLiteral_6= 'KH_ST_6' )
                    {
                    // InternalRailSL.g:1984:3: (enumLiteral_6= 'KH_ST_6' )
                    // InternalRailSL.g:1985:4: enumLiteral_6= 'KH_ST_6'
                    {
                    enumLiteral_6=(Token)match(input,81,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_6, grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6());
                    			

                    }


                    }
                    break;
                case 8 :
                    // InternalRailSL.g:1992:3: (enumLiteral_7= 'KH_LN_0' )
                    {
                    // InternalRailSL.g:1992:3: (enumLiteral_7= 'KH_LN_0' )
                    // InternalRailSL.g:1993:4: enumLiteral_7= 'KH_LN_0'
                    {
                    enumLiteral_7=(Token)match(input,82,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_7, grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7());
                    			

                    }


                    }
                    break;
                case 9 :
                    // InternalRailSL.g:2000:3: (enumLiteral_8= 'KH_LN_1' )
                    {
                    // InternalRailSL.g:2000:3: (enumLiteral_8= 'KH_LN_1' )
                    // InternalRailSL.g:2001:4: enumLiteral_8= 'KH_LN_1'
                    {
                    enumLiteral_8=(Token)match(input,83,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_8, grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8());
                    			

                    }


                    }
                    break;
                case 10 :
                    // InternalRailSL.g:2008:3: (enumLiteral_9= 'KH_LN_2' )
                    {
                    // InternalRailSL.g:2008:3: (enumLiteral_9= 'KH_LN_2' )
                    // InternalRailSL.g:2009:4: enumLiteral_9= 'KH_LN_2'
                    {
                    enumLiteral_9=(Token)match(input,84,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_9, grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9());
                    			

                    }


                    }
                    break;
                case 11 :
                    // InternalRailSL.g:2016:3: (enumLiteral_10= 'KH_LN_3' )
                    {
                    // InternalRailSL.g:2016:3: (enumLiteral_10= 'KH_LN_3' )
                    // InternalRailSL.g:2017:4: enumLiteral_10= 'KH_LN_3'
                    {
                    enumLiteral_10=(Token)match(input,85,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_10, grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10());
                    			

                    }


                    }
                    break;
                case 12 :
                    // InternalRailSL.g:2024:3: (enumLiteral_11= 'KH_LN_4' )
                    {
                    // InternalRailSL.g:2024:3: (enumLiteral_11= 'KH_LN_4' )
                    // InternalRailSL.g:2025:4: enumLiteral_11= 'KH_LN_4'
                    {
                    enumLiteral_11=(Token)match(input,86,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_11, grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11());
                    			

                    }


                    }
                    break;
                case 13 :
                    // InternalRailSL.g:2032:3: (enumLiteral_12= 'KH_LN_5' )
                    {
                    // InternalRailSL.g:2032:3: (enumLiteral_12= 'KH_LN_5' )
                    // InternalRailSL.g:2033:4: enumLiteral_12= 'KH_LN_5'
                    {
                    enumLiteral_12=(Token)match(input,87,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_12, grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12());
                    			

                    }


                    }
                    break;
                case 14 :
                    // InternalRailSL.g:2040:3: (enumLiteral_13= 'KH_LN_6' )
                    {
                    // InternalRailSL.g:2040:3: (enumLiteral_13= 'KH_LN_6' )
                    // InternalRailSL.g:2041:4: enumLiteral_13= 'KH_LN_6'
                    {
                    enumLiteral_13=(Token)match(input,88,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_13, grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13());
                    			

                    }


                    }
                    break;
                case 15 :
                    // InternalRailSL.g:2048:3: (enumLiteral_14= 'KH_LN_7' )
                    {
                    // InternalRailSL.g:2048:3: (enumLiteral_14= 'KH_LN_7' )
                    // InternalRailSL.g:2049:4: enumLiteral_14= 'KH_LN_7'
                    {
                    enumLiteral_14=(Token)match(input,89,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_14, grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14());
                    			

                    }


                    }
                    break;
                case 16 :
                    // InternalRailSL.g:2056:3: (enumLiteral_15= 'KH_LN_8' )
                    {
                    // InternalRailSL.g:2056:3: (enumLiteral_15= 'KH_LN_8' )
                    // InternalRailSL.g:2057:4: enumLiteral_15= 'KH_LN_8'
                    {
                    enumLiteral_15=(Token)match(input,90,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_15, grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15());
                    			

                    }


                    }
                    break;
                case 17 :
                    // InternalRailSL.g:2064:3: (enumLiteral_16= 'KIO_LN_0' )
                    {
                    // InternalRailSL.g:2064:3: (enumLiteral_16= 'KIO_LN_0' )
                    // InternalRailSL.g:2065:4: enumLiteral_16= 'KIO_LN_0'
                    {
                    enumLiteral_16=(Token)match(input,91,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_16, grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16());
                    			

                    }


                    }
                    break;
                case 18 :
                    // InternalRailSL.g:2072:3: (enumLiteral_17= 'KIO_LN_1' )
                    {
                    // InternalRailSL.g:2072:3: (enumLiteral_17= 'KIO_LN_1' )
                    // InternalRailSL.g:2073:4: enumLiteral_17= 'KIO_LN_1'
                    {
                    enumLiteral_17=(Token)match(input,92,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_17, grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17());
                    			

                    }


                    }
                    break;
                case 19 :
                    // InternalRailSL.g:2080:3: (enumLiteral_18= 'OC_ST_0' )
                    {
                    // InternalRailSL.g:2080:3: (enumLiteral_18= 'OC_ST_0' )
                    // InternalRailSL.g:2081:4: enumLiteral_18= 'OC_ST_0'
                    {
                    enumLiteral_18=(Token)match(input,93,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_18, grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18());
                    			

                    }


                    }
                    break;
                case 20 :
                    // InternalRailSL.g:2088:3: (enumLiteral_19= 'OC_ST_1' )
                    {
                    // InternalRailSL.g:2088:3: (enumLiteral_19= 'OC_ST_1' )
                    // InternalRailSL.g:2089:4: enumLiteral_19= 'OC_ST_1'
                    {
                    enumLiteral_19=(Token)match(input,94,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_19, grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19());
                    			

                    }


                    }
                    break;
                case 21 :
                    // InternalRailSL.g:2096:3: (enumLiteral_20= 'OC_ST_2' )
                    {
                    // InternalRailSL.g:2096:3: (enumLiteral_20= 'OC_ST_2' )
                    // InternalRailSL.g:2097:4: enumLiteral_20= 'OC_ST_2'
                    {
                    enumLiteral_20=(Token)match(input,95,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_20, grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20());
                    			

                    }


                    }
                    break;
                case 22 :
                    // InternalRailSL.g:2104:3: (enumLiteral_21= 'OC_ST_3' )
                    {
                    // InternalRailSL.g:2104:3: (enumLiteral_21= 'OC_ST_3' )
                    // InternalRailSL.g:2105:4: enumLiteral_21= 'OC_ST_3'
                    {
                    enumLiteral_21=(Token)match(input,96,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_21, grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21());
                    			

                    }


                    }
                    break;
                case 23 :
                    // InternalRailSL.g:2112:3: (enumLiteral_22= 'OC_ST_4' )
                    {
                    // InternalRailSL.g:2112:3: (enumLiteral_22= 'OC_ST_4' )
                    // InternalRailSL.g:2113:4: enumLiteral_22= 'OC_ST_4'
                    {
                    enumLiteral_22=(Token)match(input,97,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_22, grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22());
                    			

                    }


                    }
                    break;
                case 24 :
                    // InternalRailSL.g:2120:3: (enumLiteral_23= 'OC_LN_0' )
                    {
                    // InternalRailSL.g:2120:3: (enumLiteral_23= 'OC_LN_0' )
                    // InternalRailSL.g:2121:4: enumLiteral_23= 'OC_LN_0'
                    {
                    enumLiteral_23=(Token)match(input,98,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_23, grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23());
                    			

                    }


                    }
                    break;
                case 25 :
                    // InternalRailSL.g:2128:3: (enumLiteral_24= 'OC_LN_1' )
                    {
                    // InternalRailSL.g:2128:3: (enumLiteral_24= 'OC_LN_1' )
                    // InternalRailSL.g:2129:4: enumLiteral_24= 'OC_LN_1'
                    {
                    enumLiteral_24=(Token)match(input,99,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_24, grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24());
                    			

                    }


                    }
                    break;
                case 26 :
                    // InternalRailSL.g:2136:3: (enumLiteral_25= 'OC_LN_2' )
                    {
                    // InternalRailSL.g:2136:3: (enumLiteral_25= 'OC_LN_2' )
                    // InternalRailSL.g:2137:4: enumLiteral_25= 'OC_LN_2'
                    {
                    enumLiteral_25=(Token)match(input,100,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_25, grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25());
                    			

                    }


                    }
                    break;
                case 27 :
                    // InternalRailSL.g:2144:3: (enumLiteral_26= 'OC_LN_3' )
                    {
                    // InternalRailSL.g:2144:3: (enumLiteral_26= 'OC_LN_3' )
                    // InternalRailSL.g:2145:4: enumLiteral_26= 'OC_LN_3'
                    {
                    enumLiteral_26=(Token)match(input,101,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_26, grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26());
                    			

                    }


                    }
                    break;
                case 28 :
                    // InternalRailSL.g:2152:3: (enumLiteral_27= 'OC_LN_4' )
                    {
                    // InternalRailSL.g:2152:3: (enumLiteral_27= 'OC_LN_4' )
                    // InternalRailSL.g:2153:4: enumLiteral_27= 'OC_LN_4'
                    {
                    enumLiteral_27=(Token)match(input,102,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_27, grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27());
                    			

                    }


                    }
                    break;
                case 29 :
                    // InternalRailSL.g:2160:3: (enumLiteral_28= 'OC_LN_5' )
                    {
                    // InternalRailSL.g:2160:3: (enumLiteral_28= 'OC_LN_5' )
                    // InternalRailSL.g:2161:4: enumLiteral_28= 'OC_LN_5'
                    {
                    enumLiteral_28=(Token)match(input,103,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_28, grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28());
                    			

                    }


                    }
                    break;
                case 30 :
                    // InternalRailSL.g:2168:3: (enumLiteral_29= 'OC_JCT_0' )
                    {
                    // InternalRailSL.g:2168:3: (enumLiteral_29= 'OC_JCT_0' )
                    // InternalRailSL.g:2169:4: enumLiteral_29= 'OC_JCT_0'
                    {
                    enumLiteral_29=(Token)match(input,104,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_29, grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29());
                    			

                    }


                    }
                    break;
                case 31 :
                    // InternalRailSL.g:2176:3: (enumLiteral_30= 'IC_JCT_0' )
                    {
                    // InternalRailSL.g:2176:3: (enumLiteral_30= 'IC_JCT_0' )
                    // InternalRailSL.g:2177:4: enumLiteral_30= 'IC_JCT_0'
                    {
                    enumLiteral_30=(Token)match(input,105,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_30, grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30());
                    			

                    }


                    }
                    break;
                case 32 :
                    // InternalRailSL.g:2184:3: (enumLiteral_31= 'IC_LN_0' )
                    {
                    // InternalRailSL.g:2184:3: (enumLiteral_31= 'IC_LN_0' )
                    // InternalRailSL.g:2185:4: enumLiteral_31= 'IC_LN_0'
                    {
                    enumLiteral_31=(Token)match(input,106,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_31, grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31());
                    			

                    }


                    }
                    break;
                case 33 :
                    // InternalRailSL.g:2192:3: (enumLiteral_32= 'IC_LN_1' )
                    {
                    // InternalRailSL.g:2192:3: (enumLiteral_32= 'IC_LN_1' )
                    // InternalRailSL.g:2193:4: enumLiteral_32= 'IC_LN_1'
                    {
                    enumLiteral_32=(Token)match(input,107,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_32, grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32());
                    			

                    }


                    }
                    break;
                case 34 :
                    // InternalRailSL.g:2200:3: (enumLiteral_33= 'IC_LN_2' )
                    {
                    // InternalRailSL.g:2200:3: (enumLiteral_33= 'IC_LN_2' )
                    // InternalRailSL.g:2201:4: enumLiteral_33= 'IC_LN_2'
                    {
                    enumLiteral_33=(Token)match(input,108,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_33, grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33());
                    			

                    }


                    }
                    break;
                case 35 :
                    // InternalRailSL.g:2208:3: (enumLiteral_34= 'IC_LN_3' )
                    {
                    // InternalRailSL.g:2208:3: (enumLiteral_34= 'IC_LN_3' )
                    // InternalRailSL.g:2209:4: enumLiteral_34= 'IC_LN_3'
                    {
                    enumLiteral_34=(Token)match(input,109,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_34, grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34());
                    			

                    }


                    }
                    break;
                case 36 :
                    // InternalRailSL.g:2216:3: (enumLiteral_35= 'IC_LN_4' )
                    {
                    // InternalRailSL.g:2216:3: (enumLiteral_35= 'IC_LN_4' )
                    // InternalRailSL.g:2217:4: enumLiteral_35= 'IC_LN_4'
                    {
                    enumLiteral_35=(Token)match(input,110,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_35, grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35());
                    			

                    }


                    }
                    break;
                case 37 :
                    // InternalRailSL.g:2224:3: (enumLiteral_36= 'IC_LN_5' )
                    {
                    // InternalRailSL.g:2224:3: (enumLiteral_36= 'IC_LN_5' )
                    // InternalRailSL.g:2225:4: enumLiteral_36= 'IC_LN_5'
                    {
                    enumLiteral_36=(Token)match(input,111,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_36, grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36());
                    			

                    }


                    }
                    break;
                case 38 :
                    // InternalRailSL.g:2232:3: (enumLiteral_37= 'IC_ST_0' )
                    {
                    // InternalRailSL.g:2232:3: (enumLiteral_37= 'IC_ST_0' )
                    // InternalRailSL.g:2233:4: enumLiteral_37= 'IC_ST_0'
                    {
                    enumLiteral_37=(Token)match(input,112,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_37, grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37());
                    			

                    }


                    }
                    break;
                case 39 :
                    // InternalRailSL.g:2240:3: (enumLiteral_38= 'IC_ST_1' )
                    {
                    // InternalRailSL.g:2240:3: (enumLiteral_38= 'IC_ST_1' )
                    // InternalRailSL.g:2241:4: enumLiteral_38= 'IC_ST_1'
                    {
                    enumLiteral_38=(Token)match(input,113,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_38, grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38());
                    			

                    }


                    }
                    break;
                case 40 :
                    // InternalRailSL.g:2248:3: (enumLiteral_39= 'IC_ST_2' )
                    {
                    // InternalRailSL.g:2248:3: (enumLiteral_39= 'IC_ST_2' )
                    // InternalRailSL.g:2249:4: enumLiteral_39= 'IC_ST_2'
                    {
                    enumLiteral_39=(Token)match(input,114,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_39, grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39());
                    			

                    }


                    }
                    break;
                case 41 :
                    // InternalRailSL.g:2256:3: (enumLiteral_40= 'IC_ST_3' )
                    {
                    // InternalRailSL.g:2256:3: (enumLiteral_40= 'IC_ST_3' )
                    // InternalRailSL.g:2257:4: enumLiteral_40= 'IC_ST_3'
                    {
                    enumLiteral_40=(Token)match(input,115,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_40, grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40());
                    			

                    }


                    }
                    break;
                case 42 :
                    // InternalRailSL.g:2264:3: (enumLiteral_41= 'IC_ST_4' )
                    {
                    // InternalRailSL.g:2264:3: (enumLiteral_41= 'IC_ST_4' )
                    // InternalRailSL.g:2265:4: enumLiteral_41= 'IC_ST_4'
                    {
                    enumLiteral_41=(Token)match(input,116,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_41, grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41());
                    			

                    }


                    }
                    break;
                case 43 :
                    // InternalRailSL.g:2272:3: (enumLiteral_42= 'IO_LN_0' )
                    {
                    // InternalRailSL.g:2272:3: (enumLiteral_42= 'IO_LN_0' )
                    // InternalRailSL.g:2273:4: enumLiteral_42= 'IO_LN_0'
                    {
                    enumLiteral_42=(Token)match(input,117,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_42, grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42());
                    			

                    }


                    }
                    break;
                case 44 :
                    // InternalRailSL.g:2280:3: (enumLiteral_43= 'IO_LN_1' )
                    {
                    // InternalRailSL.g:2280:3: (enumLiteral_43= 'IO_LN_1' )
                    // InternalRailSL.g:2281:4: enumLiteral_43= 'IO_LN_1'
                    {
                    enumLiteral_43=(Token)match(input,118,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_43, grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43());
                    			

                    }


                    }
                    break;
                case 45 :
                    // InternalRailSL.g:2288:3: (enumLiteral_44= 'IO_LN_2' )
                    {
                    // InternalRailSL.g:2288:3: (enumLiteral_44= 'IO_LN_2' )
                    // InternalRailSL.g:2289:4: enumLiteral_44= 'IO_LN_2'
                    {
                    enumLiteral_44=(Token)match(input,119,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_44, grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44());
                    			

                    }


                    }
                    break;
                case 46 :
                    // InternalRailSL.g:2296:3: (enumLiteral_45= 'OI_LN_0' )
                    {
                    // InternalRailSL.g:2296:3: (enumLiteral_45= 'OI_LN_0' )
                    // InternalRailSL.g:2297:4: enumLiteral_45= 'OI_LN_0'
                    {
                    enumLiteral_45=(Token)match(input,120,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_45, grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45());
                    			

                    }


                    }
                    break;
                case 47 :
                    // InternalRailSL.g:2304:3: (enumLiteral_46= 'OI_LN_1' )
                    {
                    // InternalRailSL.g:2304:3: (enumLiteral_46= 'OI_LN_1' )
                    // InternalRailSL.g:2305:4: enumLiteral_46= 'OI_LN_1'
                    {
                    enumLiteral_46=(Token)match(input,121,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_46, grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46());
                    			

                    }


                    }
                    break;
                case 48 :
                    // InternalRailSL.g:2312:3: (enumLiteral_47= 'OI_LN_2' )
                    {
                    // InternalRailSL.g:2312:3: (enumLiteral_47= 'OI_LN_2' )
                    // InternalRailSL.g:2313:4: enumLiteral_47= 'OI_LN_2'
                    {
                    enumLiteral_47=(Token)match(input,122,FOLLOW_2); 

                    				current = grammarAccess.getRailSegmentAccess().getOI_LN_2EnumLiteralDeclaration_47().getEnumLiteral().getInstance();
                    				newLeafNode(enumLiteral_47, grammarAccess.getRailSegmentAccess().getOI_LN_2EnumLiteralDeclaration_47());
                    			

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
    // $ANTLR end "ruleRailSegment"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000002000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x1FE006300C061800L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x1FE006300C079800L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000000000004000L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000080000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000000L,0x00000000000007F8L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x0000000000700000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000E00000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000804000L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000001000000L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000000000L,0x07FFFFFFFFFFF800L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000002000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0003000000000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000010000010L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000060000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000080000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0010000040000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000100000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000200000000L,0x07FFFFFFFFFFF800L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000400000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x000C000000000000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000800000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000004000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x6000000000300000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000008000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000010090000010L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000010090018010L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x9FE006300C061800L,0x0000000000000007L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x1FE01E300C061800L});

}