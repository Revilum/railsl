package de.cau.cs.kieler.railsl.ide.contentassist.antlr.internal;

import java.io.InputStream;
import org.eclipse.xtext.*;
import org.eclipse.xtext.parser.*;
import org.eclipse.xtext.parser.impl.*;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.xtext.parser.antlr.XtextTokenStream;
import org.eclipse.xtext.parser.antlr.XtextTokenStream.HiddenTokens;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.AbstractInternalContentAssistParser;
import org.eclipse.xtext.ide.editor.contentassist.antlr.internal.DFA;
import de.cau.cs.kieler.railsl.services.RailSLGrammarAccess;



import org.antlr.runtime.*;
import java.util.Stack;
import java.util.List;
import java.util.ArrayList;

@SuppressWarnings("all")
public class InternalRailSLParser extends AbstractInternalContentAssistParser {
    public static final String[] tokenNames = new String[] {
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'stop'", "'Start'", "'start'", "'Set'", "'set'", "','", "'and'", "'Wait'", "'wait'", "'seconds'", "'second'", "'Turn'", "'turn'", "'Branch'", "'branch'", "'End'", "'end'", "'If'", "'if'", "'Parallel'", "'parallel'", "'Join'", "'join'", "'Loop'", "'loop'", "'full'", "'slow'", "'straight'", "'Reach'", "'reach'", "'Pass'", "'pass'", "'first'", "'Open'", "'open'", "'Close'", "'close'", "'on'", "'off'", "'Done'", "'done'", "'Continue'", "'continue'", "'KH_ST_0'", "'KH_ST_1'", "'KH_ST_2'", "'KH_ST_3'", "'KH_ST_4'", "'KH_ST_5'", "'KH_ST_6'", "'KH_LN_0'", "'KH_LN_1'", "'KH_LN_2'", "'KH_LN_3'", "'KH_LN_4'", "'KH_LN_5'", "'KH_LN_6'", "'KH_LN_7'", "'KH_LN_8'", "'KIO_LN_0'", "'KIO_LN_1'", "'OC_ST_0'", "'OC_ST_1'", "'OC_ST_2'", "'OC_ST_3'", "'OC_ST_4'", "'OC_LN_0'", "'OC_LN_1'", "'OC_LN_2'", "'OC_LN_3'", "'OC_LN_4'", "'OC_LN_5'", "'OC_JCT_0'", "'IC_JCT_0'", "'IC_LN_0'", "'IC_LN_1'", "'IC_LN_2'", "'IC_LN_3'", "'IC_LN_4'", "'IC_LN_5'", "'IC_ST_0'", "'IC_ST_1'", "'IC_ST_2'", "'IC_ST_3'", "'IC_ST_4'", "'IO_LN_0'", "'IO_LN_1'", "'IO_LN_2'", "'OI_LN_0'", "'OI_LN_1'", "'OI_LN_2'", "':'", "'.'", "'track'", "'to'", "'point'", "'for'", "'contact'", "'of'", "'crossing'", "'light'", "'any'", "'is'", "'reached'", "'do'", "'reverse'"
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
    public static final int T__70=70;
    public static final int T__71=71;
    public static final int T__72=72;
    public static final int RULE_STRING=6;
    public static final int RULE_SL_COMMENT=8;
    public static final int T__77=77;
    public static final int T__78=78;
    public static final int T__79=79;
    public static final int T__73=73;
    public static final int T__115=115;
    public static final int EOF=-1;
    public static final int T__74=74;
    public static final int T__114=114;
    public static final int T__75=75;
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

    	public void setGrammarAccess(RailSLGrammarAccess grammarAccess) {
    		this.grammarAccess = grammarAccess;
    	}

    	@Override
    	protected Grammar getGrammar() {
    		return grammarAccess.getGrammar();
    	}

    	@Override
    	protected String getValueForTokenName(String tokenName) {
    		return tokenName;
    	}



    // $ANTLR start "entryRuleRailProgram"
    // InternalRailSL.g:53:1: entryRuleRailProgram : ruleRailProgram EOF ;
    public final void entryRuleRailProgram() throws RecognitionException {
        try {
            // InternalRailSL.g:54:1: ( ruleRailProgram EOF )
            // InternalRailSL.g:55:1: ruleRailProgram EOF
            {
             before(grammarAccess.getRailProgramRule()); 
            pushFollow(FOLLOW_1);
            ruleRailProgram();

            state._fsp--;

             after(grammarAccess.getRailProgramRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleRailProgram"


    // $ANTLR start "ruleRailProgram"
    // InternalRailSL.g:62:1: ruleRailProgram : ( ( rule__RailProgram__BlockAssignment ) ) ;
    public final void ruleRailProgram() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:66:2: ( ( ( rule__RailProgram__BlockAssignment ) ) )
            // InternalRailSL.g:67:2: ( ( rule__RailProgram__BlockAssignment ) )
            {
            // InternalRailSL.g:67:2: ( ( rule__RailProgram__BlockAssignment ) )
            // InternalRailSL.g:68:3: ( rule__RailProgram__BlockAssignment )
            {
             before(grammarAccess.getRailProgramAccess().getBlockAssignment()); 
            // InternalRailSL.g:69:3: ( rule__RailProgram__BlockAssignment )
            // InternalRailSL.g:69:4: rule__RailProgram__BlockAssignment
            {
            pushFollow(FOLLOW_2);
            rule__RailProgram__BlockAssignment();

            state._fsp--;


            }

             after(grammarAccess.getRailProgramAccess().getBlockAssignment()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRailProgram"


    // $ANTLR start "entryRuleBlock"
    // InternalRailSL.g:78:1: entryRuleBlock : ruleBlock EOF ;
    public final void entryRuleBlock() throws RecognitionException {
        try {
            // InternalRailSL.g:79:1: ( ruleBlock EOF )
            // InternalRailSL.g:80:1: ruleBlock EOF
            {
             before(grammarAccess.getBlockRule()); 
            pushFollow(FOLLOW_1);
            ruleBlock();

            state._fsp--;

             after(grammarAccess.getBlockRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleBlock"


    // $ANTLR start "ruleBlock"
    // InternalRailSL.g:87:1: ruleBlock : ( ( rule__Block__Group__0 ) ) ;
    public final void ruleBlock() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:91:2: ( ( ( rule__Block__Group__0 ) ) )
            // InternalRailSL.g:92:2: ( ( rule__Block__Group__0 ) )
            {
            // InternalRailSL.g:92:2: ( ( rule__Block__Group__0 ) )
            // InternalRailSL.g:93:3: ( rule__Block__Group__0 )
            {
             before(grammarAccess.getBlockAccess().getGroup()); 
            // InternalRailSL.g:94:3: ( rule__Block__Group__0 )
            // InternalRailSL.g:94:4: rule__Block__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__Block__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getBlockAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleBlock"


    // $ANTLR start "entryRuleStatement"
    // InternalRailSL.g:103:1: entryRuleStatement : ruleStatement EOF ;
    public final void entryRuleStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:104:1: ( ruleStatement EOF )
            // InternalRailSL.g:105:1: ruleStatement EOF
            {
             before(grammarAccess.getStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleStatement"


    // $ANTLR start "ruleStatement"
    // InternalRailSL.g:112:1: ruleStatement : ( ( rule__Statement__Alternatives ) ) ;
    public final void ruleStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:116:2: ( ( ( rule__Statement__Alternatives ) ) )
            // InternalRailSL.g:117:2: ( ( rule__Statement__Alternatives ) )
            {
            // InternalRailSL.g:117:2: ( ( rule__Statement__Alternatives ) )
            // InternalRailSL.g:118:3: ( rule__Statement__Alternatives )
            {
             before(grammarAccess.getStatementAccess().getAlternatives()); 
            // InternalRailSL.g:119:3: ( rule__Statement__Alternatives )
            // InternalRailSL.g:119:4: rule__Statement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__Statement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getStatementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleStatement"


    // $ANTLR start "entryRuleSetStatement"
    // InternalRailSL.g:128:1: entryRuleSetStatement : ruleSetStatement EOF ;
    public final void entryRuleSetStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:129:1: ( ruleSetStatement EOF )
            // InternalRailSL.g:130:1: ruleSetStatement EOF
            {
             before(grammarAccess.getSetStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleSetStatement();

            state._fsp--;

             after(grammarAccess.getSetStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleSetStatement"


    // $ANTLR start "ruleSetStatement"
    // InternalRailSL.g:137:1: ruleSetStatement : ( ( rule__SetStatement__Alternatives ) ) ;
    public final void ruleSetStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:141:2: ( ( ( rule__SetStatement__Alternatives ) ) )
            // InternalRailSL.g:142:2: ( ( rule__SetStatement__Alternatives ) )
            {
            // InternalRailSL.g:142:2: ( ( rule__SetStatement__Alternatives ) )
            // InternalRailSL.g:143:3: ( rule__SetStatement__Alternatives )
            {
             before(grammarAccess.getSetStatementAccess().getAlternatives()); 
            // InternalRailSL.g:144:3: ( rule__SetStatement__Alternatives )
            // InternalRailSL.g:144:4: rule__SetStatement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__SetStatement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getSetStatementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleSetStatement"


    // $ANTLR start "entryRuleTrackStatement"
    // InternalRailSL.g:153:1: entryRuleTrackStatement : ruleTrackStatement EOF ;
    public final void entryRuleTrackStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:154:1: ( ruleTrackStatement EOF )
            // InternalRailSL.g:155:1: ruleTrackStatement EOF
            {
             before(grammarAccess.getTrackStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleTrackStatement();

            state._fsp--;

             after(grammarAccess.getTrackStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTrackStatement"


    // $ANTLR start "ruleTrackStatement"
    // InternalRailSL.g:162:1: ruleTrackStatement : ( ( rule__TrackStatement__Group__0 ) ) ;
    public final void ruleTrackStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:166:2: ( ( ( rule__TrackStatement__Group__0 ) ) )
            // InternalRailSL.g:167:2: ( ( rule__TrackStatement__Group__0 ) )
            {
            // InternalRailSL.g:167:2: ( ( rule__TrackStatement__Group__0 ) )
            // InternalRailSL.g:168:3: ( rule__TrackStatement__Group__0 )
            {
             before(grammarAccess.getTrackStatementAccess().getGroup()); 
            // InternalRailSL.g:169:3: ( rule__TrackStatement__Group__0 )
            // InternalRailSL.g:169:4: rule__TrackStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTrackStatement"


    // $ANTLR start "entryRulePointStatement"
    // InternalRailSL.g:178:1: entryRulePointStatement : rulePointStatement EOF ;
    public final void entryRulePointStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:179:1: ( rulePointStatement EOF )
            // InternalRailSL.g:180:1: rulePointStatement EOF
            {
             before(grammarAccess.getPointStatementRule()); 
            pushFollow(FOLLOW_1);
            rulePointStatement();

            state._fsp--;

             after(grammarAccess.getPointStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRulePointStatement"


    // $ANTLR start "rulePointStatement"
    // InternalRailSL.g:187:1: rulePointStatement : ( ( rule__PointStatement__Group__0 ) ) ;
    public final void rulePointStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:191:2: ( ( ( rule__PointStatement__Group__0 ) ) )
            // InternalRailSL.g:192:2: ( ( rule__PointStatement__Group__0 ) )
            {
            // InternalRailSL.g:192:2: ( ( rule__PointStatement__Group__0 ) )
            // InternalRailSL.g:193:3: ( rule__PointStatement__Group__0 )
            {
             before(grammarAccess.getPointStatementAccess().getGroup()); 
            // InternalRailSL.g:194:3: ( rule__PointStatement__Group__0 )
            // InternalRailSL.g:194:4: rule__PointStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePointStatement"


    // $ANTLR start "entryRuleWaitStatement"
    // InternalRailSL.g:203:1: entryRuleWaitStatement : ruleWaitStatement EOF ;
    public final void entryRuleWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:204:1: ( ruleWaitStatement EOF )
            // InternalRailSL.g:205:1: ruleWaitStatement EOF
            {
             before(grammarAccess.getWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleWaitStatement();

            state._fsp--;

             after(grammarAccess.getWaitStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleWaitStatement"


    // $ANTLR start "ruleWaitStatement"
    // InternalRailSL.g:212:1: ruleWaitStatement : ( ( rule__WaitStatement__Alternatives ) ) ;
    public final void ruleWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:216:2: ( ( ( rule__WaitStatement__Alternatives ) ) )
            // InternalRailSL.g:217:2: ( ( rule__WaitStatement__Alternatives ) )
            {
            // InternalRailSL.g:217:2: ( ( rule__WaitStatement__Alternatives ) )
            // InternalRailSL.g:218:3: ( rule__WaitStatement__Alternatives )
            {
             before(grammarAccess.getWaitStatementAccess().getAlternatives()); 
            // InternalRailSL.g:219:3: ( rule__WaitStatement__Alternatives )
            // InternalRailSL.g:219:4: rule__WaitStatement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__WaitStatement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getWaitStatementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleWaitStatement"


    // $ANTLR start "entryRuleTimeWaitStatement"
    // InternalRailSL.g:228:1: entryRuleTimeWaitStatement : ruleTimeWaitStatement EOF ;
    public final void entryRuleTimeWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:229:1: ( ruleTimeWaitStatement EOF )
            // InternalRailSL.g:230:1: ruleTimeWaitStatement EOF
            {
             before(grammarAccess.getTimeWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleTimeWaitStatement();

            state._fsp--;

             after(grammarAccess.getTimeWaitStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleTimeWaitStatement"


    // $ANTLR start "ruleTimeWaitStatement"
    // InternalRailSL.g:237:1: ruleTimeWaitStatement : ( ( rule__TimeWaitStatement__Group__0 ) ) ;
    public final void ruleTimeWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:241:2: ( ( ( rule__TimeWaitStatement__Group__0 ) ) )
            // InternalRailSL.g:242:2: ( ( rule__TimeWaitStatement__Group__0 ) )
            {
            // InternalRailSL.g:242:2: ( ( rule__TimeWaitStatement__Group__0 ) )
            // InternalRailSL.g:243:3: ( rule__TimeWaitStatement__Group__0 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getGroup()); 
            // InternalRailSL.g:244:3: ( rule__TimeWaitStatement__Group__0 )
            // InternalRailSL.g:244:4: rule__TimeWaitStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTimeWaitStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTimeWaitStatement"


    // $ANTLR start "entryRuleContactWaitStatement"
    // InternalRailSL.g:253:1: entryRuleContactWaitStatement : ruleContactWaitStatement EOF ;
    public final void entryRuleContactWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:254:1: ( ruleContactWaitStatement EOF )
            // InternalRailSL.g:255:1: ruleContactWaitStatement EOF
            {
             before(grammarAccess.getContactWaitStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleContactWaitStatement();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleContactWaitStatement"


    // $ANTLR start "ruleContactWaitStatement"
    // InternalRailSL.g:262:1: ruleContactWaitStatement : ( ( rule__ContactWaitStatement__Group__0 ) ) ;
    public final void ruleContactWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:266:2: ( ( ( rule__ContactWaitStatement__Group__0 ) ) )
            // InternalRailSL.g:267:2: ( ( rule__ContactWaitStatement__Group__0 ) )
            {
            // InternalRailSL.g:267:2: ( ( rule__ContactWaitStatement__Group__0 ) )
            // InternalRailSL.g:268:3: ( rule__ContactWaitStatement__Group__0 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getGroup()); 
            // InternalRailSL.g:269:3: ( rule__ContactWaitStatement__Group__0 )
            // InternalRailSL.g:269:4: rule__ContactWaitStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleContactWaitStatement"


    // $ANTLR start "entryRuleOpStatement"
    // InternalRailSL.g:278:1: entryRuleOpStatement : ruleOpStatement EOF ;
    public final void entryRuleOpStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:279:1: ( ruleOpStatement EOF )
            // InternalRailSL.g:280:1: ruleOpStatement EOF
            {
             before(grammarAccess.getOpStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleOpStatement();

            state._fsp--;

             after(grammarAccess.getOpStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleOpStatement"


    // $ANTLR start "ruleOpStatement"
    // InternalRailSL.g:287:1: ruleOpStatement : ( ( rule__OpStatement__Alternatives ) ) ;
    public final void ruleOpStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:291:2: ( ( ( rule__OpStatement__Alternatives ) ) )
            // InternalRailSL.g:292:2: ( ( rule__OpStatement__Alternatives ) )
            {
            // InternalRailSL.g:292:2: ( ( rule__OpStatement__Alternatives ) )
            // InternalRailSL.g:293:3: ( rule__OpStatement__Alternatives )
            {
             before(grammarAccess.getOpStatementAccess().getAlternatives()); 
            // InternalRailSL.g:294:3: ( rule__OpStatement__Alternatives )
            // InternalRailSL.g:294:4: rule__OpStatement__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__OpStatement__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getOpStatementAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleOpStatement"


    // $ANTLR start "entryRuleCrossingStatement"
    // InternalRailSL.g:303:1: entryRuleCrossingStatement : ruleCrossingStatement EOF ;
    public final void entryRuleCrossingStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:304:1: ( ruleCrossingStatement EOF )
            // InternalRailSL.g:305:1: ruleCrossingStatement EOF
            {
             before(grammarAccess.getCrossingStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleCrossingStatement();

            state._fsp--;

             after(grammarAccess.getCrossingStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleCrossingStatement"


    // $ANTLR start "ruleCrossingStatement"
    // InternalRailSL.g:312:1: ruleCrossingStatement : ( ( rule__CrossingStatement__Group__0 ) ) ;
    public final void ruleCrossingStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:316:2: ( ( ( rule__CrossingStatement__Group__0 ) ) )
            // InternalRailSL.g:317:2: ( ( rule__CrossingStatement__Group__0 ) )
            {
            // InternalRailSL.g:317:2: ( ( rule__CrossingStatement__Group__0 ) )
            // InternalRailSL.g:318:3: ( rule__CrossingStatement__Group__0 )
            {
             before(grammarAccess.getCrossingStatementAccess().getGroup()); 
            // InternalRailSL.g:319:3: ( rule__CrossingStatement__Group__0 )
            // InternalRailSL.g:319:4: rule__CrossingStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__CrossingStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getCrossingStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCrossingStatement"


    // $ANTLR start "entryRuleLightStatement"
    // InternalRailSL.g:328:1: entryRuleLightStatement : ruleLightStatement EOF ;
    public final void entryRuleLightStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:329:1: ( ruleLightStatement EOF )
            // InternalRailSL.g:330:1: ruleLightStatement EOF
            {
             before(grammarAccess.getLightStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleLightStatement();

            state._fsp--;

             after(grammarAccess.getLightStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleLightStatement"


    // $ANTLR start "ruleLightStatement"
    // InternalRailSL.g:337:1: ruleLightStatement : ( ( rule__LightStatement__Group__0 ) ) ;
    public final void ruleLightStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:341:2: ( ( ( rule__LightStatement__Group__0 ) ) )
            // InternalRailSL.g:342:2: ( ( rule__LightStatement__Group__0 ) )
            {
            // InternalRailSL.g:342:2: ( ( rule__LightStatement__Group__0 ) )
            // InternalRailSL.g:343:3: ( rule__LightStatement__Group__0 )
            {
             before(grammarAccess.getLightStatementAccess().getGroup()); 
            // InternalRailSL.g:344:3: ( rule__LightStatement__Group__0 )
            // InternalRailSL.g:344:4: rule__LightStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleLightStatement"


    // $ANTLR start "entryRuleConditionalStatement"
    // InternalRailSL.g:353:1: entryRuleConditionalStatement : ruleConditionalStatement EOF ;
    public final void entryRuleConditionalStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:354:1: ( ruleConditionalStatement EOF )
            // InternalRailSL.g:355:1: ruleConditionalStatement EOF
            {
             before(grammarAccess.getConditionalStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleConditionalStatement();

            state._fsp--;

             after(grammarAccess.getConditionalStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleConditionalStatement"


    // $ANTLR start "ruleConditionalStatement"
    // InternalRailSL.g:362:1: ruleConditionalStatement : ( ( rule__ConditionalStatement__Group__0 ) ) ;
    public final void ruleConditionalStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:366:2: ( ( ( rule__ConditionalStatement__Group__0 ) ) )
            // InternalRailSL.g:367:2: ( ( rule__ConditionalStatement__Group__0 ) )
            {
            // InternalRailSL.g:367:2: ( ( rule__ConditionalStatement__Group__0 ) )
            // InternalRailSL.g:368:3: ( rule__ConditionalStatement__Group__0 )
            {
             before(grammarAccess.getConditionalStatementAccess().getGroup()); 
            // InternalRailSL.g:369:3: ( rule__ConditionalStatement__Group__0 )
            // InternalRailSL.g:369:4: rule__ConditionalStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConditionalStatement"


    // $ANTLR start "entryRuleConditionalLine"
    // InternalRailSL.g:378:1: entryRuleConditionalLine : ruleConditionalLine EOF ;
    public final void entryRuleConditionalLine() throws RecognitionException {
        try {
            // InternalRailSL.g:379:1: ( ruleConditionalLine EOF )
            // InternalRailSL.g:380:1: ruleConditionalLine EOF
            {
             before(grammarAccess.getConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            ruleConditionalLine();

            state._fsp--;

             after(grammarAccess.getConditionalLineRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleConditionalLine"


    // $ANTLR start "ruleConditionalLine"
    // InternalRailSL.g:387:1: ruleConditionalLine : ( ( rule__ConditionalLine__Group__0 ) ) ;
    public final void ruleConditionalLine() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:391:2: ( ( ( rule__ConditionalLine__Group__0 ) ) )
            // InternalRailSL.g:392:2: ( ( rule__ConditionalLine__Group__0 ) )
            {
            // InternalRailSL.g:392:2: ( ( rule__ConditionalLine__Group__0 ) )
            // InternalRailSL.g:393:3: ( rule__ConditionalLine__Group__0 )
            {
             before(grammarAccess.getConditionalLineAccess().getGroup()); 
            // InternalRailSL.g:394:3: ( rule__ConditionalLine__Group__0 )
            // InternalRailSL.g:394:4: rule__ConditionalLine__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConditionalLine"


    // $ANTLR start "entryRuleParallelStatement"
    // InternalRailSL.g:403:1: entryRuleParallelStatement : ruleParallelStatement EOF ;
    public final void entryRuleParallelStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:404:1: ( ruleParallelStatement EOF )
            // InternalRailSL.g:405:1: ruleParallelStatement EOF
            {
             before(grammarAccess.getParallelStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleParallelStatement();

            state._fsp--;

             after(grammarAccess.getParallelStatementRule()); 
            match(input,EOF,FOLLOW_2); 

            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {
        }
        return ;
    }
    // $ANTLR end "entryRuleParallelStatement"


    // $ANTLR start "ruleParallelStatement"
    // InternalRailSL.g:412:1: ruleParallelStatement : ( ( rule__ParallelStatement__Group__0 ) ) ;
    public final void ruleParallelStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:416:2: ( ( ( rule__ParallelStatement__Group__0 ) ) )
            // InternalRailSL.g:417:2: ( ( rule__ParallelStatement__Group__0 ) )
            {
            // InternalRailSL.g:417:2: ( ( rule__ParallelStatement__Group__0 ) )
            // InternalRailSL.g:418:3: ( rule__ParallelStatement__Group__0 )
            {
             before(grammarAccess.getParallelStatementAccess().getGroup()); 
            // InternalRailSL.g:419:3: ( rule__ParallelStatement__Group__0 )
            // InternalRailSL.g:419:4: rule__ParallelStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getGroup()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleParallelStatement"


    // $ANTLR start "ruleBlockEnd"
    // InternalRailSL.g:428:1: ruleBlockEnd : ( ( rule__BlockEnd__Alternatives ) ) ;
    public final void ruleBlockEnd() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:432:1: ( ( ( rule__BlockEnd__Alternatives ) ) )
            // InternalRailSL.g:433:2: ( ( rule__BlockEnd__Alternatives ) )
            {
            // InternalRailSL.g:433:2: ( ( rule__BlockEnd__Alternatives ) )
            // InternalRailSL.g:434:3: ( rule__BlockEnd__Alternatives )
            {
             before(grammarAccess.getBlockEndAccess().getAlternatives()); 
            // InternalRailSL.g:435:3: ( rule__BlockEnd__Alternatives )
            // InternalRailSL.g:435:4: rule__BlockEnd__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__BlockEnd__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getBlockEndAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleBlockEnd"


    // $ANTLR start "ruleTrackSpeedStop"
    // InternalRailSL.g:444:1: ruleTrackSpeedStop : ( ( 'stop' ) ) ;
    public final void ruleTrackSpeedStop() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:448:1: ( ( ( 'stop' ) ) )
            // InternalRailSL.g:449:2: ( ( 'stop' ) )
            {
            // InternalRailSL.g:449:2: ( ( 'stop' ) )
            // InternalRailSL.g:450:3: ( 'stop' )
            {
             before(grammarAccess.getTrackSpeedStopAccess().getSTOPEnumLiteralDeclaration()); 
            // InternalRailSL.g:451:3: ( 'stop' )
            // InternalRailSL.g:451:4: 'stop'
            {
            match(input,11,FOLLOW_2); 

            }

             after(grammarAccess.getTrackSpeedStopAccess().getSTOPEnumLiteralDeclaration()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTrackSpeedStop"


    // $ANTLR start "ruleTrackSpeedDrive"
    // InternalRailSL.g:460:1: ruleTrackSpeedDrive : ( ( rule__TrackSpeedDrive__Alternatives ) ) ;
    public final void ruleTrackSpeedDrive() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:464:1: ( ( ( rule__TrackSpeedDrive__Alternatives ) ) )
            // InternalRailSL.g:465:2: ( ( rule__TrackSpeedDrive__Alternatives ) )
            {
            // InternalRailSL.g:465:2: ( ( rule__TrackSpeedDrive__Alternatives ) )
            // InternalRailSL.g:466:3: ( rule__TrackSpeedDrive__Alternatives )
            {
             before(grammarAccess.getTrackSpeedDriveAccess().getAlternatives()); 
            // InternalRailSL.g:467:3: ( rule__TrackSpeedDrive__Alternatives )
            // InternalRailSL.g:467:4: rule__TrackSpeedDrive__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__TrackSpeedDrive__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getTrackSpeedDriveAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleTrackSpeedDrive"


    // $ANTLR start "rulePointOrientation"
    // InternalRailSL.g:476:1: rulePointOrientation : ( ( rule__PointOrientation__Alternatives ) ) ;
    public final void rulePointOrientation() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:480:1: ( ( ( rule__PointOrientation__Alternatives ) ) )
            // InternalRailSL.g:481:2: ( ( rule__PointOrientation__Alternatives ) )
            {
            // InternalRailSL.g:481:2: ( ( rule__PointOrientation__Alternatives ) )
            // InternalRailSL.g:482:3: ( rule__PointOrientation__Alternatives )
            {
             before(grammarAccess.getPointOrientationAccess().getAlternatives()); 
            // InternalRailSL.g:483:3: ( rule__PointOrientation__Alternatives )
            // InternalRailSL.g:483:4: rule__PointOrientation__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__PointOrientation__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getPointOrientationAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rulePointOrientation"


    // $ANTLR start "ruleContactEvent"
    // InternalRailSL.g:492:1: ruleContactEvent : ( ( rule__ContactEvent__Alternatives ) ) ;
    public final void ruleContactEvent() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:496:1: ( ( ( rule__ContactEvent__Alternatives ) ) )
            // InternalRailSL.g:497:2: ( ( rule__ContactEvent__Alternatives ) )
            {
            // InternalRailSL.g:497:2: ( ( rule__ContactEvent__Alternatives ) )
            // InternalRailSL.g:498:3: ( rule__ContactEvent__Alternatives )
            {
             before(grammarAccess.getContactEventAccess().getAlternatives()); 
            // InternalRailSL.g:499:3: ( rule__ContactEvent__Alternatives )
            // InternalRailSL.g:499:4: rule__ContactEvent__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ContactEvent__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getContactEventAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleContactEvent"


    // $ANTLR start "ruleContactPosition"
    // InternalRailSL.g:508:1: ruleContactPosition : ( ( rule__ContactPosition__Alternatives ) ) ;
    public final void ruleContactPosition() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:512:1: ( ( ( rule__ContactPosition__Alternatives ) ) )
            // InternalRailSL.g:513:2: ( ( rule__ContactPosition__Alternatives ) )
            {
            // InternalRailSL.g:513:2: ( ( rule__ContactPosition__Alternatives ) )
            // InternalRailSL.g:514:3: ( rule__ContactPosition__Alternatives )
            {
             before(grammarAccess.getContactPositionAccess().getAlternatives()); 
            // InternalRailSL.g:515:3: ( rule__ContactPosition__Alternatives )
            // InternalRailSL.g:515:4: rule__ContactPosition__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ContactPosition__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getContactPositionAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleContactPosition"


    // $ANTLR start "ruleCrossingMode"
    // InternalRailSL.g:524:1: ruleCrossingMode : ( ( rule__CrossingMode__Alternatives ) ) ;
    public final void ruleCrossingMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:528:1: ( ( ( rule__CrossingMode__Alternatives ) ) )
            // InternalRailSL.g:529:2: ( ( rule__CrossingMode__Alternatives ) )
            {
            // InternalRailSL.g:529:2: ( ( rule__CrossingMode__Alternatives ) )
            // InternalRailSL.g:530:3: ( rule__CrossingMode__Alternatives )
            {
             before(grammarAccess.getCrossingModeAccess().getAlternatives()); 
            // InternalRailSL.g:531:3: ( rule__CrossingMode__Alternatives )
            // InternalRailSL.g:531:4: rule__CrossingMode__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__CrossingMode__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getCrossingModeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleCrossingMode"


    // $ANTLR start "ruleLightMode"
    // InternalRailSL.g:540:1: ruleLightMode : ( ( rule__LightMode__Alternatives ) ) ;
    public final void ruleLightMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:544:1: ( ( ( rule__LightMode__Alternatives ) ) )
            // InternalRailSL.g:545:2: ( ( rule__LightMode__Alternatives ) )
            {
            // InternalRailSL.g:545:2: ( ( rule__LightMode__Alternatives ) )
            // InternalRailSL.g:546:3: ( rule__LightMode__Alternatives )
            {
             before(grammarAccess.getLightModeAccess().getAlternatives()); 
            // InternalRailSL.g:547:3: ( rule__LightMode__Alternatives )
            // InternalRailSL.g:547:4: rule__LightMode__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__LightMode__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getLightModeAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleLightMode"


    // $ANTLR start "ruleConditionalEnd"
    // InternalRailSL.g:556:1: ruleConditionalEnd : ( ( rule__ConditionalEnd__Alternatives ) ) ;
    public final void ruleConditionalEnd() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:560:1: ( ( ( rule__ConditionalEnd__Alternatives ) ) )
            // InternalRailSL.g:561:2: ( ( rule__ConditionalEnd__Alternatives ) )
            {
            // InternalRailSL.g:561:2: ( ( rule__ConditionalEnd__Alternatives ) )
            // InternalRailSL.g:562:3: ( rule__ConditionalEnd__Alternatives )
            {
             before(grammarAccess.getConditionalEndAccess().getAlternatives()); 
            // InternalRailSL.g:563:3: ( rule__ConditionalEnd__Alternatives )
            // InternalRailSL.g:563:4: rule__ConditionalEnd__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalEnd__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getConditionalEndAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleConditionalEnd"


    // $ANTLR start "ruleRailSegment"
    // InternalRailSL.g:572:1: ruleRailSegment : ( ( rule__RailSegment__Alternatives ) ) ;
    public final void ruleRailSegment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:576:1: ( ( ( rule__RailSegment__Alternatives ) ) )
            // InternalRailSL.g:577:2: ( ( rule__RailSegment__Alternatives ) )
            {
            // InternalRailSL.g:577:2: ( ( rule__RailSegment__Alternatives ) )
            // InternalRailSL.g:578:3: ( rule__RailSegment__Alternatives )
            {
             before(grammarAccess.getRailSegmentAccess().getAlternatives()); 
            // InternalRailSL.g:579:3: ( rule__RailSegment__Alternatives )
            // InternalRailSL.g:579:4: rule__RailSegment__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__RailSegment__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getRailSegmentAccess().getAlternatives()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "ruleRailSegment"


    // $ANTLR start "rule__Block__Alternatives_0"
    // InternalRailSL.g:587:1: rule__Block__Alternatives_0 : ( ( 'Start' ) | ( 'start' ) );
    public final void rule__Block__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:591:1: ( ( 'Start' ) | ( 'start' ) )
            int alt1=2;
            int LA1_0 = input.LA(1);

            if ( (LA1_0==12) ) {
                alt1=1;
            }
            else if ( (LA1_0==13) ) {
                alt1=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 1, 0, input);

                throw nvae;
            }
            switch (alt1) {
                case 1 :
                    // InternalRailSL.g:592:2: ( 'Start' )
                    {
                    // InternalRailSL.g:592:2: ( 'Start' )
                    // InternalRailSL.g:593:3: 'Start'
                    {
                     before(grammarAccess.getBlockAccess().getStartKeyword_0_0()); 
                    match(input,12,FOLLOW_2); 
                     after(grammarAccess.getBlockAccess().getStartKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:598:2: ( 'start' )
                    {
                    // InternalRailSL.g:598:2: ( 'start' )
                    // InternalRailSL.g:599:3: 'start'
                    {
                     before(grammarAccess.getBlockAccess().getStartKeyword_0_1()); 
                    match(input,13,FOLLOW_2); 
                     after(grammarAccess.getBlockAccess().getStartKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Alternatives_0"


    // $ANTLR start "rule__Statement__Alternatives"
    // InternalRailSL.g:608:1: rule__Statement__Alternatives : ( ( ruleSetStatement ) | ( ruleWaitStatement ) | ( ruleOpStatement ) | ( ruleConditionalStatement ) | ( ruleParallelStatement ) | ( ruleBlock ) );
    public final void rule__Statement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:612:1: ( ( ruleSetStatement ) | ( ruleWaitStatement ) | ( ruleOpStatement ) | ( ruleConditionalStatement ) | ( ruleParallelStatement ) | ( ruleBlock ) )
            int alt2=6;
            switch ( input.LA(1) ) {
            case 14:
            case 15:
                {
                alt2=1;
                }
                break;
            case 18:
                {
                int LA2_2 = input.LA(2);

                if ( (LA2_2==RULE_INT||LA2_2==107) ) {
                    alt2=2;
                }
                else if ( (LA2_2==112) ) {
                    alt2=4;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 2, 2, input);

                    throw nvae;
                }
                }
                break;
            case 19:
                {
                int LA2_3 = input.LA(2);

                if ( (LA2_3==112) ) {
                    alt2=4;
                }
                else if ( (LA2_3==RULE_INT||LA2_3==107) ) {
                    alt2=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 2, 3, input);

                    throw nvae;
                }
                }
                break;
            case 39:
            case 40:
            case 41:
            case 42:
                {
                alt2=2;
                }
                break;
            case 22:
            case 23:
            case 44:
            case 45:
            case 46:
            case 47:
                {
                alt2=3;
                }
                break;
            case 24:
            case 25:
                {
                alt2=4;
                }
                break;
            case 30:
            case 31:
                {
                alt2=5;
                }
                break;
            case 12:
            case 13:
                {
                alt2=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }

            switch (alt2) {
                case 1 :
                    // InternalRailSL.g:613:2: ( ruleSetStatement )
                    {
                    // InternalRailSL.g:613:2: ( ruleSetStatement )
                    // InternalRailSL.g:614:3: ruleSetStatement
                    {
                     before(grammarAccess.getStatementAccess().getSetStatementParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleSetStatement();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getSetStatementParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:619:2: ( ruleWaitStatement )
                    {
                    // InternalRailSL.g:619:2: ( ruleWaitStatement )
                    // InternalRailSL.g:620:3: ruleWaitStatement
                    {
                     before(grammarAccess.getStatementAccess().getWaitStatementParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleWaitStatement();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getWaitStatementParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:625:2: ( ruleOpStatement )
                    {
                    // InternalRailSL.g:625:2: ( ruleOpStatement )
                    // InternalRailSL.g:626:3: ruleOpStatement
                    {
                     before(grammarAccess.getStatementAccess().getOpStatementParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleOpStatement();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getOpStatementParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:631:2: ( ruleConditionalStatement )
                    {
                    // InternalRailSL.g:631:2: ( ruleConditionalStatement )
                    // InternalRailSL.g:632:3: ruleConditionalStatement
                    {
                     before(grammarAccess.getStatementAccess().getConditionalStatementParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleConditionalStatement();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getConditionalStatementParserRuleCall_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:637:2: ( ruleParallelStatement )
                    {
                    // InternalRailSL.g:637:2: ( ruleParallelStatement )
                    // InternalRailSL.g:638:3: ruleParallelStatement
                    {
                     before(grammarAccess.getStatementAccess().getParallelStatementParserRuleCall_4()); 
                    pushFollow(FOLLOW_2);
                    ruleParallelStatement();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getParallelStatementParserRuleCall_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:643:2: ( ruleBlock )
                    {
                    // InternalRailSL.g:643:2: ( ruleBlock )
                    // InternalRailSL.g:644:3: ruleBlock
                    {
                     before(grammarAccess.getStatementAccess().getBlockParserRuleCall_5()); 
                    pushFollow(FOLLOW_2);
                    ruleBlock();

                    state._fsp--;

                     after(grammarAccess.getStatementAccess().getBlockParserRuleCall_5()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Statement__Alternatives"


    // $ANTLR start "rule__SetStatement__Alternatives"
    // InternalRailSL.g:653:1: rule__SetStatement__Alternatives : ( ( ruleTrackStatement ) | ( rulePointStatement ) );
    public final void rule__SetStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:657:1: ( ( ruleTrackStatement ) | ( rulePointStatement ) )
            int alt3=2;
            int LA3_0 = input.LA(1);

            if ( (LA3_0==14) ) {
                int LA3_1 = input.LA(2);

                if ( (LA3_1==106) ) {
                    alt3=2;
                }
                else if ( (LA3_1==104) ) {
                    alt3=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 1, input);

                    throw nvae;
                }
            }
            else if ( (LA3_0==15) ) {
                int LA3_2 = input.LA(2);

                if ( (LA3_2==106) ) {
                    alt3=2;
                }
                else if ( (LA3_2==104) ) {
                    alt3=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 2, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }
            switch (alt3) {
                case 1 :
                    // InternalRailSL.g:658:2: ( ruleTrackStatement )
                    {
                    // InternalRailSL.g:658:2: ( ruleTrackStatement )
                    // InternalRailSL.g:659:3: ruleTrackStatement
                    {
                     before(grammarAccess.getSetStatementAccess().getTrackStatementParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleTrackStatement();

                    state._fsp--;

                     after(grammarAccess.getSetStatementAccess().getTrackStatementParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:664:2: ( rulePointStatement )
                    {
                    // InternalRailSL.g:664:2: ( rulePointStatement )
                    // InternalRailSL.g:665:3: rulePointStatement
                    {
                     before(grammarAccess.getSetStatementAccess().getPointStatementParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    rulePointStatement();

                    state._fsp--;

                     after(grammarAccess.getSetStatementAccess().getPointStatementParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__SetStatement__Alternatives"


    // $ANTLR start "rule__TrackStatement__Alternatives_0"
    // InternalRailSL.g:674:1: rule__TrackStatement__Alternatives_0 : ( ( 'Set' ) | ( 'set' ) );
    public final void rule__TrackStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:678:1: ( ( 'Set' ) | ( 'set' ) )
            int alt4=2;
            int LA4_0 = input.LA(1);

            if ( (LA4_0==14) ) {
                alt4=1;
            }
            else if ( (LA4_0==15) ) {
                alt4=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }
            switch (alt4) {
                case 1 :
                    // InternalRailSL.g:679:2: ( 'Set' )
                    {
                    // InternalRailSL.g:679:2: ( 'Set' )
                    // InternalRailSL.g:680:3: 'Set'
                    {
                     before(grammarAccess.getTrackStatementAccess().getSetKeyword_0_0()); 
                    match(input,14,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getSetKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:685:2: ( 'set' )
                    {
                    // InternalRailSL.g:685:2: ( 'set' )
                    // InternalRailSL.g:686:3: 'set'
                    {
                     before(grammarAccess.getTrackStatementAccess().getSetKeyword_0_1()); 
                    match(input,15,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getSetKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Alternatives_0"


    // $ANTLR start "rule__TrackStatement__Alternatives_3_0"
    // InternalRailSL.g:695:1: rule__TrackStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__TrackStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:699:1: ( ( ',' ) | ( 'and' ) )
            int alt5=2;
            int LA5_0 = input.LA(1);

            if ( (LA5_0==16) ) {
                alt5=1;
            }
            else if ( (LA5_0==17) ) {
                alt5=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 5, 0, input);

                throw nvae;
            }
            switch (alt5) {
                case 1 :
                    // InternalRailSL.g:700:2: ( ',' )
                    {
                    // InternalRailSL.g:700:2: ( ',' )
                    // InternalRailSL.g:701:3: ','
                    {
                     before(grammarAccess.getTrackStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:706:2: ( 'and' )
                    {
                    // InternalRailSL.g:706:2: ( 'and' )
                    // InternalRailSL.g:707:3: 'and'
                    {
                     before(grammarAccess.getTrackStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,17,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getAndKeyword_3_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Alternatives_3_0"


    // $ANTLR start "rule__TrackStatement__Alternatives_5"
    // InternalRailSL.g:716:1: rule__TrackStatement__Alternatives_5 : ( ( ( rule__TrackStatement__SpeedAssignment_5_0 ) ) | ( ( rule__TrackStatement__Group_5_1__0 ) ) );
    public final void rule__TrackStatement__Alternatives_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:720:1: ( ( ( rule__TrackStatement__SpeedAssignment_5_0 ) ) | ( ( rule__TrackStatement__Group_5_1__0 ) ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==11) ) {
                alt6=1;
            }
            else if ( ((LA6_0>=36 && LA6_0<=37)) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalRailSL.g:721:2: ( ( rule__TrackStatement__SpeedAssignment_5_0 ) )
                    {
                    // InternalRailSL.g:721:2: ( ( rule__TrackStatement__SpeedAssignment_5_0 ) )
                    // InternalRailSL.g:722:3: ( rule__TrackStatement__SpeedAssignment_5_0 )
                    {
                     before(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_0()); 
                    // InternalRailSL.g:723:3: ( rule__TrackStatement__SpeedAssignment_5_0 )
                    // InternalRailSL.g:723:4: rule__TrackStatement__SpeedAssignment_5_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__TrackStatement__SpeedAssignment_5_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:727:2: ( ( rule__TrackStatement__Group_5_1__0 ) )
                    {
                    // InternalRailSL.g:727:2: ( ( rule__TrackStatement__Group_5_1__0 ) )
                    // InternalRailSL.g:728:3: ( rule__TrackStatement__Group_5_1__0 )
                    {
                     before(grammarAccess.getTrackStatementAccess().getGroup_5_1()); 
                    // InternalRailSL.g:729:3: ( rule__TrackStatement__Group_5_1__0 )
                    // InternalRailSL.g:729:4: rule__TrackStatement__Group_5_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__TrackStatement__Group_5_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getTrackStatementAccess().getGroup_5_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Alternatives_5"


    // $ANTLR start "rule__PointStatement__Alternatives_0"
    // InternalRailSL.g:737:1: rule__PointStatement__Alternatives_0 : ( ( 'Set' ) | ( 'set' ) );
    public final void rule__PointStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:741:1: ( ( 'Set' ) | ( 'set' ) )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==14) ) {
                alt7=1;
            }
            else if ( (LA7_0==15) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalRailSL.g:742:2: ( 'Set' )
                    {
                    // InternalRailSL.g:742:2: ( 'Set' )
                    // InternalRailSL.g:743:3: 'Set'
                    {
                     before(grammarAccess.getPointStatementAccess().getSetKeyword_0_0()); 
                    match(input,14,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getSetKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:748:2: ( 'set' )
                    {
                    // InternalRailSL.g:748:2: ( 'set' )
                    // InternalRailSL.g:749:3: 'set'
                    {
                     before(grammarAccess.getPointStatementAccess().getSetKeyword_0_1()); 
                    match(input,15,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getSetKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Alternatives_0"


    // $ANTLR start "rule__PointStatement__Alternatives_3_0"
    // InternalRailSL.g:758:1: rule__PointStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__PointStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:762:1: ( ( ',' ) | ( 'and' ) )
            int alt8=2;
            int LA8_0 = input.LA(1);

            if ( (LA8_0==16) ) {
                alt8=1;
            }
            else if ( (LA8_0==17) ) {
                alt8=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 8, 0, input);

                throw nvae;
            }
            switch (alt8) {
                case 1 :
                    // InternalRailSL.g:763:2: ( ',' )
                    {
                    // InternalRailSL.g:763:2: ( ',' )
                    // InternalRailSL.g:764:3: ','
                    {
                     before(grammarAccess.getPointStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:769:2: ( 'and' )
                    {
                    // InternalRailSL.g:769:2: ( 'and' )
                    // InternalRailSL.g:770:3: 'and'
                    {
                     before(grammarAccess.getPointStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,17,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getAndKeyword_3_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Alternatives_3_0"


    // $ANTLR start "rule__WaitStatement__Alternatives"
    // InternalRailSL.g:779:1: rule__WaitStatement__Alternatives : ( ( ruleTimeWaitStatement ) | ( ruleContactWaitStatement ) );
    public final void rule__WaitStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:783:1: ( ( ruleTimeWaitStatement ) | ( ruleContactWaitStatement ) )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( ((LA9_0>=18 && LA9_0<=19)) ) {
                alt9=1;
            }
            else if ( ((LA9_0>=39 && LA9_0<=42)) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalRailSL.g:784:2: ( ruleTimeWaitStatement )
                    {
                    // InternalRailSL.g:784:2: ( ruleTimeWaitStatement )
                    // InternalRailSL.g:785:3: ruleTimeWaitStatement
                    {
                     before(grammarAccess.getWaitStatementAccess().getTimeWaitStatementParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleTimeWaitStatement();

                    state._fsp--;

                     after(grammarAccess.getWaitStatementAccess().getTimeWaitStatementParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:790:2: ( ruleContactWaitStatement )
                    {
                    // InternalRailSL.g:790:2: ( ruleContactWaitStatement )
                    // InternalRailSL.g:791:3: ruleContactWaitStatement
                    {
                     before(grammarAccess.getWaitStatementAccess().getContactWaitStatementParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleContactWaitStatement();

                    state._fsp--;

                     after(grammarAccess.getWaitStatementAccess().getContactWaitStatementParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__WaitStatement__Alternatives"


    // $ANTLR start "rule__TimeWaitStatement__Alternatives_0"
    // InternalRailSL.g:800:1: rule__TimeWaitStatement__Alternatives_0 : ( ( 'Wait' ) | ( 'wait' ) );
    public final void rule__TimeWaitStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:804:1: ( ( 'Wait' ) | ( 'wait' ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==18) ) {
                alt10=1;
            }
            else if ( (LA10_0==19) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalRailSL.g:805:2: ( 'Wait' )
                    {
                    // InternalRailSL.g:805:2: ( 'Wait' )
                    // InternalRailSL.g:806:3: 'Wait'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_0()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:811:2: ( 'wait' )
                    {
                    // InternalRailSL.g:811:2: ( 'wait' )
                    // InternalRailSL.g:812:3: 'wait'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_1()); 
                    match(input,19,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Alternatives_0"


    // $ANTLR start "rule__TimeWaitStatement__Alternatives_3"
    // InternalRailSL.g:821:1: rule__TimeWaitStatement__Alternatives_3 : ( ( 'seconds' ) | ( 'second' ) );
    public final void rule__TimeWaitStatement__Alternatives_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:825:1: ( ( 'seconds' ) | ( 'second' ) )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==20) ) {
                alt11=1;
            }
            else if ( (LA11_0==21) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalRailSL.g:826:2: ( 'seconds' )
                    {
                    // InternalRailSL.g:826:2: ( 'seconds' )
                    // InternalRailSL.g:827:3: 'seconds'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getSecondsKeyword_3_0()); 
                    match(input,20,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getSecondsKeyword_3_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:832:2: ( 'second' )
                    {
                    // InternalRailSL.g:832:2: ( 'second' )
                    // InternalRailSL.g:833:3: 'second'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getSecondKeyword_3_1()); 
                    match(input,21,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getSecondKeyword_3_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Alternatives_3"


    // $ANTLR start "rule__OpStatement__Alternatives"
    // InternalRailSL.g:842:1: rule__OpStatement__Alternatives : ( ( ruleCrossingStatement ) | ( ruleLightStatement ) );
    public final void rule__OpStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:846:1: ( ( ruleCrossingStatement ) | ( ruleLightStatement ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( ((LA12_0>=44 && LA12_0<=47)) ) {
                alt12=1;
            }
            else if ( ((LA12_0>=22 && LA12_0<=23)) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalRailSL.g:847:2: ( ruleCrossingStatement )
                    {
                    // InternalRailSL.g:847:2: ( ruleCrossingStatement )
                    // InternalRailSL.g:848:3: ruleCrossingStatement
                    {
                     before(grammarAccess.getOpStatementAccess().getCrossingStatementParserRuleCall_0()); 
                    pushFollow(FOLLOW_2);
                    ruleCrossingStatement();

                    state._fsp--;

                     after(grammarAccess.getOpStatementAccess().getCrossingStatementParserRuleCall_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:853:2: ( ruleLightStatement )
                    {
                    // InternalRailSL.g:853:2: ( ruleLightStatement )
                    // InternalRailSL.g:854:3: ruleLightStatement
                    {
                     before(grammarAccess.getOpStatementAccess().getLightStatementParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    ruleLightStatement();

                    state._fsp--;

                     after(grammarAccess.getOpStatementAccess().getLightStatementParserRuleCall_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__OpStatement__Alternatives"


    // $ANTLR start "rule__LightStatement__Alternatives_0"
    // InternalRailSL.g:863:1: rule__LightStatement__Alternatives_0 : ( ( 'Turn' ) | ( 'turn' ) );
    public final void rule__LightStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:867:1: ( ( 'Turn' ) | ( 'turn' ) )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==22) ) {
                alt13=1;
            }
            else if ( (LA13_0==23) ) {
                alt13=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }
            switch (alt13) {
                case 1 :
                    // InternalRailSL.g:868:2: ( 'Turn' )
                    {
                    // InternalRailSL.g:868:2: ( 'Turn' )
                    // InternalRailSL.g:869:3: 'Turn'
                    {
                     before(grammarAccess.getLightStatementAccess().getTurnKeyword_0_0()); 
                    match(input,22,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getTurnKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:874:2: ( 'turn' )
                    {
                    // InternalRailSL.g:874:2: ( 'turn' )
                    // InternalRailSL.g:875:3: 'turn'
                    {
                     before(grammarAccess.getLightStatementAccess().getTurnKeyword_0_1()); 
                    match(input,23,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getTurnKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Alternatives_0"


    // $ANTLR start "rule__LightStatement__Alternatives_3_0"
    // InternalRailSL.g:884:1: rule__LightStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__LightStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:888:1: ( ( ',' ) | ( 'and' ) )
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==16) ) {
                alt14=1;
            }
            else if ( (LA14_0==17) ) {
                alt14=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }
            switch (alt14) {
                case 1 :
                    // InternalRailSL.g:889:2: ( ',' )
                    {
                    // InternalRailSL.g:889:2: ( ',' )
                    // InternalRailSL.g:890:3: ','
                    {
                     before(grammarAccess.getLightStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:895:2: ( 'and' )
                    {
                    // InternalRailSL.g:895:2: ( 'and' )
                    // InternalRailSL.g:896:3: 'and'
                    {
                     before(grammarAccess.getLightStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,17,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getAndKeyword_3_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Alternatives_3_0"


    // $ANTLR start "rule__ConditionalStatement__Alternatives_0"
    // InternalRailSL.g:905:1: rule__ConditionalStatement__Alternatives_0 : ( ( 'Branch' ) | ( 'branch' ) | ( ( rule__ConditionalStatement__Group_0_2__0 ) ) );
    public final void rule__ConditionalStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:909:1: ( ( 'Branch' ) | ( 'branch' ) | ( ( rule__ConditionalStatement__Group_0_2__0 ) ) )
            int alt15=3;
            switch ( input.LA(1) ) {
            case 24:
                {
                alt15=1;
                }
                break;
            case 25:
                {
                alt15=2;
                }
                break;
            case 18:
            case 19:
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
                    // InternalRailSL.g:910:2: ( 'Branch' )
                    {
                    // InternalRailSL.g:910:2: ( 'Branch' )
                    // InternalRailSL.g:911:3: 'Branch'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getBranchKeyword_0_0()); 
                    match(input,24,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getBranchKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:916:2: ( 'branch' )
                    {
                    // InternalRailSL.g:916:2: ( 'branch' )
                    // InternalRailSL.g:917:3: 'branch'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getBranchKeyword_0_1()); 
                    match(input,25,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getBranchKeyword_0_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:922:2: ( ( rule__ConditionalStatement__Group_0_2__0 ) )
                    {
                    // InternalRailSL.g:922:2: ( ( rule__ConditionalStatement__Group_0_2__0 ) )
                    // InternalRailSL.g:923:3: ( rule__ConditionalStatement__Group_0_2__0 )
                    {
                     before(grammarAccess.getConditionalStatementAccess().getGroup_0_2()); 
                    // InternalRailSL.g:924:3: ( rule__ConditionalStatement__Group_0_2__0 )
                    // InternalRailSL.g:924:4: rule__ConditionalStatement__Group_0_2__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__ConditionalStatement__Group_0_2__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getConditionalStatementAccess().getGroup_0_2()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Alternatives_0"


    // $ANTLR start "rule__ConditionalStatement__Alternatives_0_2_0"
    // InternalRailSL.g:932:1: rule__ConditionalStatement__Alternatives_0_2_0 : ( ( 'wait' ) | ( 'Wait' ) );
    public final void rule__ConditionalStatement__Alternatives_0_2_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:936:1: ( ( 'wait' ) | ( 'Wait' ) )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==19) ) {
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
                    // InternalRailSL.g:937:2: ( 'wait' )
                    {
                    // InternalRailSL.g:937:2: ( 'wait' )
                    // InternalRailSL.g:938:3: 'wait'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_2_0_0()); 
                    match(input,19,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_2_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:943:2: ( 'Wait' )
                    {
                    // InternalRailSL.g:943:2: ( 'Wait' )
                    // InternalRailSL.g:944:3: 'Wait'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_2_0_1()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_2_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Alternatives_0_2_0"


    // $ANTLR start "rule__ConditionalStatement__Alternatives_4"
    // InternalRailSL.g:953:1: rule__ConditionalStatement__Alternatives_4 : ( ( 'End' ) | ( 'end' ) );
    public final void rule__ConditionalStatement__Alternatives_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:957:1: ( ( 'End' ) | ( 'end' ) )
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
                    // InternalRailSL.g:958:2: ( 'End' )
                    {
                    // InternalRailSL.g:958:2: ( 'End' )
                    // InternalRailSL.g:959:3: 'End'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getEndKeyword_4_0()); 
                    match(input,26,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getEndKeyword_4_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:964:2: ( 'end' )
                    {
                    // InternalRailSL.g:964:2: ( 'end' )
                    // InternalRailSL.g:965:3: 'end'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getEndKeyword_4_1()); 
                    match(input,27,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getEndKeyword_4_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Alternatives_4"


    // $ANTLR start "rule__ConditionalLine__Alternatives_0"
    // InternalRailSL.g:974:1: rule__ConditionalLine__Alternatives_0 : ( ( 'If' ) | ( 'if' ) );
    public final void rule__ConditionalLine__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:978:1: ( ( 'If' ) | ( 'if' ) )
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==28) ) {
                alt18=1;
            }
            else if ( (LA18_0==29) ) {
                alt18=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }
            switch (alt18) {
                case 1 :
                    // InternalRailSL.g:979:2: ( 'If' )
                    {
                    // InternalRailSL.g:979:2: ( 'If' )
                    // InternalRailSL.g:980:3: 'If'
                    {
                     before(grammarAccess.getConditionalLineAccess().getIfKeyword_0_0()); 
                    match(input,28,FOLLOW_2); 
                     after(grammarAccess.getConditionalLineAccess().getIfKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:985:2: ( 'if' )
                    {
                    // InternalRailSL.g:985:2: ( 'if' )
                    // InternalRailSL.g:986:3: 'if'
                    {
                     before(grammarAccess.getConditionalLineAccess().getIfKeyword_0_1()); 
                    match(input,29,FOLLOW_2); 
                     after(grammarAccess.getConditionalLineAccess().getIfKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Alternatives_0"


    // $ANTLR start "rule__ParallelStatement__Alternatives_0"
    // InternalRailSL.g:995:1: rule__ParallelStatement__Alternatives_0 : ( ( 'Parallel' ) | ( 'parallel' ) );
    public final void rule__ParallelStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:999:1: ( ( 'Parallel' ) | ( 'parallel' ) )
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==30) ) {
                alt19=1;
            }
            else if ( (LA19_0==31) ) {
                alt19=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }
            switch (alt19) {
                case 1 :
                    // InternalRailSL.g:1000:2: ( 'Parallel' )
                    {
                    // InternalRailSL.g:1000:2: ( 'Parallel' )
                    // InternalRailSL.g:1001:3: 'Parallel'
                    {
                     before(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_0()); 
                    match(input,30,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1006:2: ( 'parallel' )
                    {
                    // InternalRailSL.g:1006:2: ( 'parallel' )
                    // InternalRailSL.g:1007:3: 'parallel'
                    {
                     before(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_1()); 
                    match(input,31,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Alternatives_0"


    // $ANTLR start "rule__ParallelStatement__Alternatives_4"
    // InternalRailSL.g:1016:1: rule__ParallelStatement__Alternatives_4 : ( ( 'Join' ) | ( 'join' ) );
    public final void rule__ParallelStatement__Alternatives_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1020:1: ( ( 'Join' ) | ( 'join' ) )
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==32) ) {
                alt20=1;
            }
            else if ( (LA20_0==33) ) {
                alt20=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalRailSL.g:1021:2: ( 'Join' )
                    {
                    // InternalRailSL.g:1021:2: ( 'Join' )
                    // InternalRailSL.g:1022:3: 'Join'
                    {
                     before(grammarAccess.getParallelStatementAccess().getJoinKeyword_4_0()); 
                    match(input,32,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getJoinKeyword_4_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1027:2: ( 'join' )
                    {
                    // InternalRailSL.g:1027:2: ( 'join' )
                    // InternalRailSL.g:1028:3: 'join'
                    {
                     before(grammarAccess.getParallelStatementAccess().getJoinKeyword_4_1()); 
                    match(input,33,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getJoinKeyword_4_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Alternatives_4"


    // $ANTLR start "rule__BlockEnd__Alternatives"
    // InternalRailSL.g:1037:1: rule__BlockEnd__Alternatives : ( ( ( 'End' ) ) | ( ( 'end' ) ) | ( ( 'Loop' ) ) | ( ( 'loop' ) ) );
    public final void rule__BlockEnd__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1041:1: ( ( ( 'End' ) ) | ( ( 'end' ) ) | ( ( 'Loop' ) ) | ( ( 'loop' ) ) )
            int alt21=4;
            switch ( input.LA(1) ) {
            case 26:
                {
                alt21=1;
                }
                break;
            case 27:
                {
                alt21=2;
                }
                break;
            case 34:
                {
                alt21=3;
                }
                break;
            case 35:
                {
                alt21=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }

            switch (alt21) {
                case 1 :
                    // InternalRailSL.g:1042:2: ( ( 'End' ) )
                    {
                    // InternalRailSL.g:1042:2: ( ( 'End' ) )
                    // InternalRailSL.g:1043:3: ( 'End' )
                    {
                     before(grammarAccess.getBlockEndAccess().getENDEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1044:3: ( 'End' )
                    // InternalRailSL.g:1044:4: 'End'
                    {
                    match(input,26,FOLLOW_2); 

                    }

                     after(grammarAccess.getBlockEndAccess().getENDEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1048:2: ( ( 'end' ) )
                    {
                    // InternalRailSL.g:1048:2: ( ( 'end' ) )
                    // InternalRailSL.g:1049:3: ( 'end' )
                    {
                     before(grammarAccess.getBlockEndAccess().getENDEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1050:3: ( 'end' )
                    // InternalRailSL.g:1050:4: 'end'
                    {
                    match(input,27,FOLLOW_2); 

                    }

                     after(grammarAccess.getBlockEndAccess().getENDEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1054:2: ( ( 'Loop' ) )
                    {
                    // InternalRailSL.g:1054:2: ( ( 'Loop' ) )
                    // InternalRailSL.g:1055:3: ( 'Loop' )
                    {
                     before(grammarAccess.getBlockEndAccess().getLOOPEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1056:3: ( 'Loop' )
                    // InternalRailSL.g:1056:4: 'Loop'
                    {
                    match(input,34,FOLLOW_2); 

                    }

                     after(grammarAccess.getBlockEndAccess().getLOOPEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1060:2: ( ( 'loop' ) )
                    {
                    // InternalRailSL.g:1060:2: ( ( 'loop' ) )
                    // InternalRailSL.g:1061:3: ( 'loop' )
                    {
                     before(grammarAccess.getBlockEndAccess().getLOOPEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1062:3: ( 'loop' )
                    // InternalRailSL.g:1062:4: 'loop'
                    {
                    match(input,35,FOLLOW_2); 

                    }

                     after(grammarAccess.getBlockEndAccess().getLOOPEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__BlockEnd__Alternatives"


    // $ANTLR start "rule__TrackSpeedDrive__Alternatives"
    // InternalRailSL.g:1070:1: rule__TrackSpeedDrive__Alternatives : ( ( ( 'full' ) ) | ( ( 'slow' ) ) );
    public final void rule__TrackSpeedDrive__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1074:1: ( ( ( 'full' ) ) | ( ( 'slow' ) ) )
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==36) ) {
                alt22=1;
            }
            else if ( (LA22_0==37) ) {
                alt22=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 22, 0, input);

                throw nvae;
            }
            switch (alt22) {
                case 1 :
                    // InternalRailSL.g:1075:2: ( ( 'full' ) )
                    {
                    // InternalRailSL.g:1075:2: ( ( 'full' ) )
                    // InternalRailSL.g:1076:3: ( 'full' )
                    {
                     before(grammarAccess.getTrackSpeedDriveAccess().getFULLEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1077:3: ( 'full' )
                    // InternalRailSL.g:1077:4: 'full'
                    {
                    match(input,36,FOLLOW_2); 

                    }

                     after(grammarAccess.getTrackSpeedDriveAccess().getFULLEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1081:2: ( ( 'slow' ) )
                    {
                    // InternalRailSL.g:1081:2: ( ( 'slow' ) )
                    // InternalRailSL.g:1082:3: ( 'slow' )
                    {
                     before(grammarAccess.getTrackSpeedDriveAccess().getSLOWEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1083:3: ( 'slow' )
                    // InternalRailSL.g:1083:4: 'slow'
                    {
                    match(input,37,FOLLOW_2); 

                    }

                     after(grammarAccess.getTrackSpeedDriveAccess().getSLOWEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackSpeedDrive__Alternatives"


    // $ANTLR start "rule__PointOrientation__Alternatives"
    // InternalRailSL.g:1091:1: rule__PointOrientation__Alternatives : ( ( ( 'straight' ) ) | ( ( 'branch' ) ) );
    public final void rule__PointOrientation__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1095:1: ( ( ( 'straight' ) ) | ( ( 'branch' ) ) )
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( (LA23_0==38) ) {
                alt23=1;
            }
            else if ( (LA23_0==25) ) {
                alt23=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 23, 0, input);

                throw nvae;
            }
            switch (alt23) {
                case 1 :
                    // InternalRailSL.g:1096:2: ( ( 'straight' ) )
                    {
                    // InternalRailSL.g:1096:2: ( ( 'straight' ) )
                    // InternalRailSL.g:1097:3: ( 'straight' )
                    {
                     before(grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1098:3: ( 'straight' )
                    // InternalRailSL.g:1098:4: 'straight'
                    {
                    match(input,38,FOLLOW_2); 

                    }

                     after(grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1102:2: ( ( 'branch' ) )
                    {
                    // InternalRailSL.g:1102:2: ( ( 'branch' ) )
                    // InternalRailSL.g:1103:3: ( 'branch' )
                    {
                     before(grammarAccess.getPointOrientationAccess().getBRANCHEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1104:3: ( 'branch' )
                    // InternalRailSL.g:1104:4: 'branch'
                    {
                    match(input,25,FOLLOW_2); 

                    }

                     after(grammarAccess.getPointOrientationAccess().getBRANCHEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointOrientation__Alternatives"


    // $ANTLR start "rule__ContactEvent__Alternatives"
    // InternalRailSL.g:1112:1: rule__ContactEvent__Alternatives : ( ( ( 'Reach' ) ) | ( ( 'reach' ) ) | ( ( 'Pass' ) ) | ( ( 'pass' ) ) );
    public final void rule__ContactEvent__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1116:1: ( ( ( 'Reach' ) ) | ( ( 'reach' ) ) | ( ( 'Pass' ) ) | ( ( 'pass' ) ) )
            int alt24=4;
            switch ( input.LA(1) ) {
            case 39:
                {
                alt24=1;
                }
                break;
            case 40:
                {
                alt24=2;
                }
                break;
            case 41:
                {
                alt24=3;
                }
                break;
            case 42:
                {
                alt24=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }

            switch (alt24) {
                case 1 :
                    // InternalRailSL.g:1117:2: ( ( 'Reach' ) )
                    {
                    // InternalRailSL.g:1117:2: ( ( 'Reach' ) )
                    // InternalRailSL.g:1118:3: ( 'Reach' )
                    {
                     before(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1119:3: ( 'Reach' )
                    // InternalRailSL.g:1119:4: 'Reach'
                    {
                    match(input,39,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1123:2: ( ( 'reach' ) )
                    {
                    // InternalRailSL.g:1123:2: ( ( 'reach' ) )
                    // InternalRailSL.g:1124:3: ( 'reach' )
                    {
                     before(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1125:3: ( 'reach' )
                    // InternalRailSL.g:1125:4: 'reach'
                    {
                    match(input,40,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1129:2: ( ( 'Pass' ) )
                    {
                    // InternalRailSL.g:1129:2: ( ( 'Pass' ) )
                    // InternalRailSL.g:1130:3: ( 'Pass' )
                    {
                     before(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1131:3: ( 'Pass' )
                    // InternalRailSL.g:1131:4: 'Pass'
                    {
                    match(input,41,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1135:2: ( ( 'pass' ) )
                    {
                    // InternalRailSL.g:1135:2: ( ( 'pass' ) )
                    // InternalRailSL.g:1136:3: ( 'pass' )
                    {
                     before(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1137:3: ( 'pass' )
                    // InternalRailSL.g:1137:4: 'pass'
                    {
                    match(input,42,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactEvent__Alternatives"


    // $ANTLR start "rule__ContactPosition__Alternatives"
    // InternalRailSL.g:1145:1: rule__ContactPosition__Alternatives : ( ( ( 'first' ) ) | ( ( 'second' ) ) );
    public final void rule__ContactPosition__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1149:1: ( ( ( 'first' ) ) | ( ( 'second' ) ) )
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==43) ) {
                alt25=1;
            }
            else if ( (LA25_0==21) ) {
                alt25=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 25, 0, input);

                throw nvae;
            }
            switch (alt25) {
                case 1 :
                    // InternalRailSL.g:1150:2: ( ( 'first' ) )
                    {
                    // InternalRailSL.g:1150:2: ( ( 'first' ) )
                    // InternalRailSL.g:1151:3: ( 'first' )
                    {
                     before(grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1152:3: ( 'first' )
                    // InternalRailSL.g:1152:4: 'first'
                    {
                    match(input,43,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1156:2: ( ( 'second' ) )
                    {
                    // InternalRailSL.g:1156:2: ( ( 'second' ) )
                    // InternalRailSL.g:1157:3: ( 'second' )
                    {
                     before(grammarAccess.getContactPositionAccess().getSECONDEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1158:3: ( 'second' )
                    // InternalRailSL.g:1158:4: 'second'
                    {
                    match(input,21,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactPositionAccess().getSECONDEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactPosition__Alternatives"


    // $ANTLR start "rule__CrossingMode__Alternatives"
    // InternalRailSL.g:1166:1: rule__CrossingMode__Alternatives : ( ( ( 'Open' ) ) | ( ( 'open' ) ) | ( ( 'Close' ) ) | ( ( 'close' ) ) );
    public final void rule__CrossingMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1170:1: ( ( ( 'Open' ) ) | ( ( 'open' ) ) | ( ( 'Close' ) ) | ( ( 'close' ) ) )
            int alt26=4;
            switch ( input.LA(1) ) {
            case 44:
                {
                alt26=1;
                }
                break;
            case 45:
                {
                alt26=2;
                }
                break;
            case 46:
                {
                alt26=3;
                }
                break;
            case 47:
                {
                alt26=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 26, 0, input);

                throw nvae;
            }

            switch (alt26) {
                case 1 :
                    // InternalRailSL.g:1171:2: ( ( 'Open' ) )
                    {
                    // InternalRailSL.g:1171:2: ( ( 'Open' ) )
                    // InternalRailSL.g:1172:3: ( 'Open' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1173:3: ( 'Open' )
                    // InternalRailSL.g:1173:4: 'Open'
                    {
                    match(input,44,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1177:2: ( ( 'open' ) )
                    {
                    // InternalRailSL.g:1177:2: ( ( 'open' ) )
                    // InternalRailSL.g:1178:3: ( 'open' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1179:3: ( 'open' )
                    // InternalRailSL.g:1179:4: 'open'
                    {
                    match(input,45,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1183:2: ( ( 'Close' ) )
                    {
                    // InternalRailSL.g:1183:2: ( ( 'Close' ) )
                    // InternalRailSL.g:1184:3: ( 'Close' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1185:3: ( 'Close' )
                    // InternalRailSL.g:1185:4: 'Close'
                    {
                    match(input,46,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1189:2: ( ( 'close' ) )
                    {
                    // InternalRailSL.g:1189:2: ( ( 'close' ) )
                    // InternalRailSL.g:1190:3: ( 'close' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1191:3: ( 'close' )
                    // InternalRailSL.g:1191:4: 'close'
                    {
                    match(input,47,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingMode__Alternatives"


    // $ANTLR start "rule__LightMode__Alternatives"
    // InternalRailSL.g:1199:1: rule__LightMode__Alternatives : ( ( ( 'on' ) ) | ( ( 'off' ) ) );
    public final void rule__LightMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1203:1: ( ( ( 'on' ) ) | ( ( 'off' ) ) )
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==48) ) {
                alt27=1;
            }
            else if ( (LA27_0==49) ) {
                alt27=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }
            switch (alt27) {
                case 1 :
                    // InternalRailSL.g:1204:2: ( ( 'on' ) )
                    {
                    // InternalRailSL.g:1204:2: ( ( 'on' ) )
                    // InternalRailSL.g:1205:3: ( 'on' )
                    {
                     before(grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1206:3: ( 'on' )
                    // InternalRailSL.g:1206:4: 'on'
                    {
                    match(input,48,FOLLOW_2); 

                    }

                     after(grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1210:2: ( ( 'off' ) )
                    {
                    // InternalRailSL.g:1210:2: ( ( 'off' ) )
                    // InternalRailSL.g:1211:3: ( 'off' )
                    {
                     before(grammarAccess.getLightModeAccess().getOFFEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1212:3: ( 'off' )
                    // InternalRailSL.g:1212:4: 'off'
                    {
                    match(input,49,FOLLOW_2); 

                    }

                     after(grammarAccess.getLightModeAccess().getOFFEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightMode__Alternatives"


    // $ANTLR start "rule__ConditionalEnd__Alternatives"
    // InternalRailSL.g:1220:1: rule__ConditionalEnd__Alternatives : ( ( ( 'Done' ) ) | ( ( 'done' ) ) | ( ( 'Continue' ) ) | ( ( 'continue' ) ) );
    public final void rule__ConditionalEnd__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1224:1: ( ( ( 'Done' ) ) | ( ( 'done' ) ) | ( ( 'Continue' ) ) | ( ( 'continue' ) ) )
            int alt28=4;
            switch ( input.LA(1) ) {
            case 50:
                {
                alt28=1;
                }
                break;
            case 51:
                {
                alt28=2;
                }
                break;
            case 52:
                {
                alt28=3;
                }
                break;
            case 53:
                {
                alt28=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 28, 0, input);

                throw nvae;
            }

            switch (alt28) {
                case 1 :
                    // InternalRailSL.g:1225:2: ( ( 'Done' ) )
                    {
                    // InternalRailSL.g:1225:2: ( ( 'Done' ) )
                    // InternalRailSL.g:1226:3: ( 'Done' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1227:3: ( 'Done' )
                    // InternalRailSL.g:1227:4: 'Done'
                    {
                    match(input,50,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1231:2: ( ( 'done' ) )
                    {
                    // InternalRailSL.g:1231:2: ( ( 'done' ) )
                    // InternalRailSL.g:1232:3: ( 'done' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1233:3: ( 'done' )
                    // InternalRailSL.g:1233:4: 'done'
                    {
                    match(input,51,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1237:2: ( ( 'Continue' ) )
                    {
                    // InternalRailSL.g:1237:2: ( ( 'Continue' ) )
                    // InternalRailSL.g:1238:3: ( 'Continue' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1239:3: ( 'Continue' )
                    // InternalRailSL.g:1239:4: 'Continue'
                    {
                    match(input,52,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1243:2: ( ( 'continue' ) )
                    {
                    // InternalRailSL.g:1243:2: ( ( 'continue' ) )
                    // InternalRailSL.g:1244:3: ( 'continue' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1245:3: ( 'continue' )
                    // InternalRailSL.g:1245:4: 'continue'
                    {
                    match(input,53,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalEnd__Alternatives"


    // $ANTLR start "rule__RailSegment__Alternatives"
    // InternalRailSL.g:1253:1: rule__RailSegment__Alternatives : ( ( ( 'KH_ST_0' ) ) | ( ( 'KH_ST_1' ) ) | ( ( 'KH_ST_2' ) ) | ( ( 'KH_ST_3' ) ) | ( ( 'KH_ST_4' ) ) | ( ( 'KH_ST_5' ) ) | ( ( 'KH_ST_6' ) ) | ( ( 'KH_LN_0' ) ) | ( ( 'KH_LN_1' ) ) | ( ( 'KH_LN_2' ) ) | ( ( 'KH_LN_3' ) ) | ( ( 'KH_LN_4' ) ) | ( ( 'KH_LN_5' ) ) | ( ( 'KH_LN_6' ) ) | ( ( 'KH_LN_7' ) ) | ( ( 'KH_LN_8' ) ) | ( ( 'KIO_LN_0' ) ) | ( ( 'KIO_LN_1' ) ) | ( ( 'OC_ST_0' ) ) | ( ( 'OC_ST_1' ) ) | ( ( 'OC_ST_2' ) ) | ( ( 'OC_ST_3' ) ) | ( ( 'OC_ST_4' ) ) | ( ( 'OC_LN_0' ) ) | ( ( 'OC_LN_1' ) ) | ( ( 'OC_LN_2' ) ) | ( ( 'OC_LN_3' ) ) | ( ( 'OC_LN_4' ) ) | ( ( 'OC_LN_5' ) ) | ( ( 'OC_JCT_0' ) ) | ( ( 'IC_JCT_0' ) ) | ( ( 'IC_LN_0' ) ) | ( ( 'IC_LN_1' ) ) | ( ( 'IC_LN_2' ) ) | ( ( 'IC_LN_3' ) ) | ( ( 'IC_LN_4' ) ) | ( ( 'IC_LN_5' ) ) | ( ( 'IC_ST_0' ) ) | ( ( 'IC_ST_1' ) ) | ( ( 'IC_ST_2' ) ) | ( ( 'IC_ST_3' ) ) | ( ( 'IC_ST_4' ) ) | ( ( 'IO_LN_0' ) ) | ( ( 'IO_LN_1' ) ) | ( ( 'IO_LN_2' ) ) | ( ( 'OI_LN_0' ) ) | ( ( 'OI_LN_1' ) ) | ( ( 'OI_LN_2' ) ) );
    public final void rule__RailSegment__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1257:1: ( ( ( 'KH_ST_0' ) ) | ( ( 'KH_ST_1' ) ) | ( ( 'KH_ST_2' ) ) | ( ( 'KH_ST_3' ) ) | ( ( 'KH_ST_4' ) ) | ( ( 'KH_ST_5' ) ) | ( ( 'KH_ST_6' ) ) | ( ( 'KH_LN_0' ) ) | ( ( 'KH_LN_1' ) ) | ( ( 'KH_LN_2' ) ) | ( ( 'KH_LN_3' ) ) | ( ( 'KH_LN_4' ) ) | ( ( 'KH_LN_5' ) ) | ( ( 'KH_LN_6' ) ) | ( ( 'KH_LN_7' ) ) | ( ( 'KH_LN_8' ) ) | ( ( 'KIO_LN_0' ) ) | ( ( 'KIO_LN_1' ) ) | ( ( 'OC_ST_0' ) ) | ( ( 'OC_ST_1' ) ) | ( ( 'OC_ST_2' ) ) | ( ( 'OC_ST_3' ) ) | ( ( 'OC_ST_4' ) ) | ( ( 'OC_LN_0' ) ) | ( ( 'OC_LN_1' ) ) | ( ( 'OC_LN_2' ) ) | ( ( 'OC_LN_3' ) ) | ( ( 'OC_LN_4' ) ) | ( ( 'OC_LN_5' ) ) | ( ( 'OC_JCT_0' ) ) | ( ( 'IC_JCT_0' ) ) | ( ( 'IC_LN_0' ) ) | ( ( 'IC_LN_1' ) ) | ( ( 'IC_LN_2' ) ) | ( ( 'IC_LN_3' ) ) | ( ( 'IC_LN_4' ) ) | ( ( 'IC_LN_5' ) ) | ( ( 'IC_ST_0' ) ) | ( ( 'IC_ST_1' ) ) | ( ( 'IC_ST_2' ) ) | ( ( 'IC_ST_3' ) ) | ( ( 'IC_ST_4' ) ) | ( ( 'IO_LN_0' ) ) | ( ( 'IO_LN_1' ) ) | ( ( 'IO_LN_2' ) ) | ( ( 'OI_LN_0' ) ) | ( ( 'OI_LN_1' ) ) | ( ( 'OI_LN_2' ) ) )
            int alt29=48;
            switch ( input.LA(1) ) {
            case 54:
                {
                alt29=1;
                }
                break;
            case 55:
                {
                alt29=2;
                }
                break;
            case 56:
                {
                alt29=3;
                }
                break;
            case 57:
                {
                alt29=4;
                }
                break;
            case 58:
                {
                alt29=5;
                }
                break;
            case 59:
                {
                alt29=6;
                }
                break;
            case 60:
                {
                alt29=7;
                }
                break;
            case 61:
                {
                alt29=8;
                }
                break;
            case 62:
                {
                alt29=9;
                }
                break;
            case 63:
                {
                alt29=10;
                }
                break;
            case 64:
                {
                alt29=11;
                }
                break;
            case 65:
                {
                alt29=12;
                }
                break;
            case 66:
                {
                alt29=13;
                }
                break;
            case 67:
                {
                alt29=14;
                }
                break;
            case 68:
                {
                alt29=15;
                }
                break;
            case 69:
                {
                alt29=16;
                }
                break;
            case 70:
                {
                alt29=17;
                }
                break;
            case 71:
                {
                alt29=18;
                }
                break;
            case 72:
                {
                alt29=19;
                }
                break;
            case 73:
                {
                alt29=20;
                }
                break;
            case 74:
                {
                alt29=21;
                }
                break;
            case 75:
                {
                alt29=22;
                }
                break;
            case 76:
                {
                alt29=23;
                }
                break;
            case 77:
                {
                alt29=24;
                }
                break;
            case 78:
                {
                alt29=25;
                }
                break;
            case 79:
                {
                alt29=26;
                }
                break;
            case 80:
                {
                alt29=27;
                }
                break;
            case 81:
                {
                alt29=28;
                }
                break;
            case 82:
                {
                alt29=29;
                }
                break;
            case 83:
                {
                alt29=30;
                }
                break;
            case 84:
                {
                alt29=31;
                }
                break;
            case 85:
                {
                alt29=32;
                }
                break;
            case 86:
                {
                alt29=33;
                }
                break;
            case 87:
                {
                alt29=34;
                }
                break;
            case 88:
                {
                alt29=35;
                }
                break;
            case 89:
                {
                alt29=36;
                }
                break;
            case 90:
                {
                alt29=37;
                }
                break;
            case 91:
                {
                alt29=38;
                }
                break;
            case 92:
                {
                alt29=39;
                }
                break;
            case 93:
                {
                alt29=40;
                }
                break;
            case 94:
                {
                alt29=41;
                }
                break;
            case 95:
                {
                alt29=42;
                }
                break;
            case 96:
                {
                alt29=43;
                }
                break;
            case 97:
                {
                alt29=44;
                }
                break;
            case 98:
                {
                alt29=45;
                }
                break;
            case 99:
                {
                alt29=46;
                }
                break;
            case 100:
                {
                alt29=47;
                }
                break;
            case 101:
                {
                alt29=48;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }

            switch (alt29) {
                case 1 :
                    // InternalRailSL.g:1258:2: ( ( 'KH_ST_0' ) )
                    {
                    // InternalRailSL.g:1258:2: ( ( 'KH_ST_0' ) )
                    // InternalRailSL.g:1259:3: ( 'KH_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1260:3: ( 'KH_ST_0' )
                    // InternalRailSL.g:1260:4: 'KH_ST_0'
                    {
                    match(input,54,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1264:2: ( ( 'KH_ST_1' ) )
                    {
                    // InternalRailSL.g:1264:2: ( ( 'KH_ST_1' ) )
                    // InternalRailSL.g:1265:3: ( 'KH_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1266:3: ( 'KH_ST_1' )
                    // InternalRailSL.g:1266:4: 'KH_ST_1'
                    {
                    match(input,55,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1270:2: ( ( 'KH_ST_2' ) )
                    {
                    // InternalRailSL.g:1270:2: ( ( 'KH_ST_2' ) )
                    // InternalRailSL.g:1271:3: ( 'KH_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1272:3: ( 'KH_ST_2' )
                    // InternalRailSL.g:1272:4: 'KH_ST_2'
                    {
                    match(input,56,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1276:2: ( ( 'KH_ST_3' ) )
                    {
                    // InternalRailSL.g:1276:2: ( ( 'KH_ST_3' ) )
                    // InternalRailSL.g:1277:3: ( 'KH_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1278:3: ( 'KH_ST_3' )
                    // InternalRailSL.g:1278:4: 'KH_ST_3'
                    {
                    match(input,57,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:1282:2: ( ( 'KH_ST_4' ) )
                    {
                    // InternalRailSL.g:1282:2: ( ( 'KH_ST_4' ) )
                    // InternalRailSL.g:1283:3: ( 'KH_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4()); 
                    // InternalRailSL.g:1284:3: ( 'KH_ST_4' )
                    // InternalRailSL.g:1284:4: 'KH_ST_4'
                    {
                    match(input,58,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:1288:2: ( ( 'KH_ST_5' ) )
                    {
                    // InternalRailSL.g:1288:2: ( ( 'KH_ST_5' ) )
                    // InternalRailSL.g:1289:3: ( 'KH_ST_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5()); 
                    // InternalRailSL.g:1290:3: ( 'KH_ST_5' )
                    // InternalRailSL.g:1290:4: 'KH_ST_5'
                    {
                    match(input,59,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalRailSL.g:1294:2: ( ( 'KH_ST_6' ) )
                    {
                    // InternalRailSL.g:1294:2: ( ( 'KH_ST_6' ) )
                    // InternalRailSL.g:1295:3: ( 'KH_ST_6' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6()); 
                    // InternalRailSL.g:1296:3: ( 'KH_ST_6' )
                    // InternalRailSL.g:1296:4: 'KH_ST_6'
                    {
                    match(input,60,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalRailSL.g:1300:2: ( ( 'KH_LN_0' ) )
                    {
                    // InternalRailSL.g:1300:2: ( ( 'KH_LN_0' ) )
                    // InternalRailSL.g:1301:3: ( 'KH_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7()); 
                    // InternalRailSL.g:1302:3: ( 'KH_LN_0' )
                    // InternalRailSL.g:1302:4: 'KH_LN_0'
                    {
                    match(input,61,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7()); 

                    }


                    }
                    break;
                case 9 :
                    // InternalRailSL.g:1306:2: ( ( 'KH_LN_1' ) )
                    {
                    // InternalRailSL.g:1306:2: ( ( 'KH_LN_1' ) )
                    // InternalRailSL.g:1307:3: ( 'KH_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8()); 
                    // InternalRailSL.g:1308:3: ( 'KH_LN_1' )
                    // InternalRailSL.g:1308:4: 'KH_LN_1'
                    {
                    match(input,62,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8()); 

                    }


                    }
                    break;
                case 10 :
                    // InternalRailSL.g:1312:2: ( ( 'KH_LN_2' ) )
                    {
                    // InternalRailSL.g:1312:2: ( ( 'KH_LN_2' ) )
                    // InternalRailSL.g:1313:3: ( 'KH_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9()); 
                    // InternalRailSL.g:1314:3: ( 'KH_LN_2' )
                    // InternalRailSL.g:1314:4: 'KH_LN_2'
                    {
                    match(input,63,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9()); 

                    }


                    }
                    break;
                case 11 :
                    // InternalRailSL.g:1318:2: ( ( 'KH_LN_3' ) )
                    {
                    // InternalRailSL.g:1318:2: ( ( 'KH_LN_3' ) )
                    // InternalRailSL.g:1319:3: ( 'KH_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10()); 
                    // InternalRailSL.g:1320:3: ( 'KH_LN_3' )
                    // InternalRailSL.g:1320:4: 'KH_LN_3'
                    {
                    match(input,64,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10()); 

                    }


                    }
                    break;
                case 12 :
                    // InternalRailSL.g:1324:2: ( ( 'KH_LN_4' ) )
                    {
                    // InternalRailSL.g:1324:2: ( ( 'KH_LN_4' ) )
                    // InternalRailSL.g:1325:3: ( 'KH_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11()); 
                    // InternalRailSL.g:1326:3: ( 'KH_LN_4' )
                    // InternalRailSL.g:1326:4: 'KH_LN_4'
                    {
                    match(input,65,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11()); 

                    }


                    }
                    break;
                case 13 :
                    // InternalRailSL.g:1330:2: ( ( 'KH_LN_5' ) )
                    {
                    // InternalRailSL.g:1330:2: ( ( 'KH_LN_5' ) )
                    // InternalRailSL.g:1331:3: ( 'KH_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12()); 
                    // InternalRailSL.g:1332:3: ( 'KH_LN_5' )
                    // InternalRailSL.g:1332:4: 'KH_LN_5'
                    {
                    match(input,66,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12()); 

                    }


                    }
                    break;
                case 14 :
                    // InternalRailSL.g:1336:2: ( ( 'KH_LN_6' ) )
                    {
                    // InternalRailSL.g:1336:2: ( ( 'KH_LN_6' ) )
                    // InternalRailSL.g:1337:3: ( 'KH_LN_6' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13()); 
                    // InternalRailSL.g:1338:3: ( 'KH_LN_6' )
                    // InternalRailSL.g:1338:4: 'KH_LN_6'
                    {
                    match(input,67,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13()); 

                    }


                    }
                    break;
                case 15 :
                    // InternalRailSL.g:1342:2: ( ( 'KH_LN_7' ) )
                    {
                    // InternalRailSL.g:1342:2: ( ( 'KH_LN_7' ) )
                    // InternalRailSL.g:1343:3: ( 'KH_LN_7' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14()); 
                    // InternalRailSL.g:1344:3: ( 'KH_LN_7' )
                    // InternalRailSL.g:1344:4: 'KH_LN_7'
                    {
                    match(input,68,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14()); 

                    }


                    }
                    break;
                case 16 :
                    // InternalRailSL.g:1348:2: ( ( 'KH_LN_8' ) )
                    {
                    // InternalRailSL.g:1348:2: ( ( 'KH_LN_8' ) )
                    // InternalRailSL.g:1349:3: ( 'KH_LN_8' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15()); 
                    // InternalRailSL.g:1350:3: ( 'KH_LN_8' )
                    // InternalRailSL.g:1350:4: 'KH_LN_8'
                    {
                    match(input,69,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15()); 

                    }


                    }
                    break;
                case 17 :
                    // InternalRailSL.g:1354:2: ( ( 'KIO_LN_0' ) )
                    {
                    // InternalRailSL.g:1354:2: ( ( 'KIO_LN_0' ) )
                    // InternalRailSL.g:1355:3: ( 'KIO_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16()); 
                    // InternalRailSL.g:1356:3: ( 'KIO_LN_0' )
                    // InternalRailSL.g:1356:4: 'KIO_LN_0'
                    {
                    match(input,70,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16()); 

                    }


                    }
                    break;
                case 18 :
                    // InternalRailSL.g:1360:2: ( ( 'KIO_LN_1' ) )
                    {
                    // InternalRailSL.g:1360:2: ( ( 'KIO_LN_1' ) )
                    // InternalRailSL.g:1361:3: ( 'KIO_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17()); 
                    // InternalRailSL.g:1362:3: ( 'KIO_LN_1' )
                    // InternalRailSL.g:1362:4: 'KIO_LN_1'
                    {
                    match(input,71,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17()); 

                    }


                    }
                    break;
                case 19 :
                    // InternalRailSL.g:1366:2: ( ( 'OC_ST_0' ) )
                    {
                    // InternalRailSL.g:1366:2: ( ( 'OC_ST_0' ) )
                    // InternalRailSL.g:1367:3: ( 'OC_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18()); 
                    // InternalRailSL.g:1368:3: ( 'OC_ST_0' )
                    // InternalRailSL.g:1368:4: 'OC_ST_0'
                    {
                    match(input,72,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18()); 

                    }


                    }
                    break;
                case 20 :
                    // InternalRailSL.g:1372:2: ( ( 'OC_ST_1' ) )
                    {
                    // InternalRailSL.g:1372:2: ( ( 'OC_ST_1' ) )
                    // InternalRailSL.g:1373:3: ( 'OC_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19()); 
                    // InternalRailSL.g:1374:3: ( 'OC_ST_1' )
                    // InternalRailSL.g:1374:4: 'OC_ST_1'
                    {
                    match(input,73,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19()); 

                    }


                    }
                    break;
                case 21 :
                    // InternalRailSL.g:1378:2: ( ( 'OC_ST_2' ) )
                    {
                    // InternalRailSL.g:1378:2: ( ( 'OC_ST_2' ) )
                    // InternalRailSL.g:1379:3: ( 'OC_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20()); 
                    // InternalRailSL.g:1380:3: ( 'OC_ST_2' )
                    // InternalRailSL.g:1380:4: 'OC_ST_2'
                    {
                    match(input,74,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20()); 

                    }


                    }
                    break;
                case 22 :
                    // InternalRailSL.g:1384:2: ( ( 'OC_ST_3' ) )
                    {
                    // InternalRailSL.g:1384:2: ( ( 'OC_ST_3' ) )
                    // InternalRailSL.g:1385:3: ( 'OC_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21()); 
                    // InternalRailSL.g:1386:3: ( 'OC_ST_3' )
                    // InternalRailSL.g:1386:4: 'OC_ST_3'
                    {
                    match(input,75,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21()); 

                    }


                    }
                    break;
                case 23 :
                    // InternalRailSL.g:1390:2: ( ( 'OC_ST_4' ) )
                    {
                    // InternalRailSL.g:1390:2: ( ( 'OC_ST_4' ) )
                    // InternalRailSL.g:1391:3: ( 'OC_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22()); 
                    // InternalRailSL.g:1392:3: ( 'OC_ST_4' )
                    // InternalRailSL.g:1392:4: 'OC_ST_4'
                    {
                    match(input,76,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22()); 

                    }


                    }
                    break;
                case 24 :
                    // InternalRailSL.g:1396:2: ( ( 'OC_LN_0' ) )
                    {
                    // InternalRailSL.g:1396:2: ( ( 'OC_LN_0' ) )
                    // InternalRailSL.g:1397:3: ( 'OC_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23()); 
                    // InternalRailSL.g:1398:3: ( 'OC_LN_0' )
                    // InternalRailSL.g:1398:4: 'OC_LN_0'
                    {
                    match(input,77,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23()); 

                    }


                    }
                    break;
                case 25 :
                    // InternalRailSL.g:1402:2: ( ( 'OC_LN_1' ) )
                    {
                    // InternalRailSL.g:1402:2: ( ( 'OC_LN_1' ) )
                    // InternalRailSL.g:1403:3: ( 'OC_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24()); 
                    // InternalRailSL.g:1404:3: ( 'OC_LN_1' )
                    // InternalRailSL.g:1404:4: 'OC_LN_1'
                    {
                    match(input,78,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24()); 

                    }


                    }
                    break;
                case 26 :
                    // InternalRailSL.g:1408:2: ( ( 'OC_LN_2' ) )
                    {
                    // InternalRailSL.g:1408:2: ( ( 'OC_LN_2' ) )
                    // InternalRailSL.g:1409:3: ( 'OC_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25()); 
                    // InternalRailSL.g:1410:3: ( 'OC_LN_2' )
                    // InternalRailSL.g:1410:4: 'OC_LN_2'
                    {
                    match(input,79,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25()); 

                    }


                    }
                    break;
                case 27 :
                    // InternalRailSL.g:1414:2: ( ( 'OC_LN_3' ) )
                    {
                    // InternalRailSL.g:1414:2: ( ( 'OC_LN_3' ) )
                    // InternalRailSL.g:1415:3: ( 'OC_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26()); 
                    // InternalRailSL.g:1416:3: ( 'OC_LN_3' )
                    // InternalRailSL.g:1416:4: 'OC_LN_3'
                    {
                    match(input,80,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26()); 

                    }


                    }
                    break;
                case 28 :
                    // InternalRailSL.g:1420:2: ( ( 'OC_LN_4' ) )
                    {
                    // InternalRailSL.g:1420:2: ( ( 'OC_LN_4' ) )
                    // InternalRailSL.g:1421:3: ( 'OC_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27()); 
                    // InternalRailSL.g:1422:3: ( 'OC_LN_4' )
                    // InternalRailSL.g:1422:4: 'OC_LN_4'
                    {
                    match(input,81,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27()); 

                    }


                    }
                    break;
                case 29 :
                    // InternalRailSL.g:1426:2: ( ( 'OC_LN_5' ) )
                    {
                    // InternalRailSL.g:1426:2: ( ( 'OC_LN_5' ) )
                    // InternalRailSL.g:1427:3: ( 'OC_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28()); 
                    // InternalRailSL.g:1428:3: ( 'OC_LN_5' )
                    // InternalRailSL.g:1428:4: 'OC_LN_5'
                    {
                    match(input,82,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28()); 

                    }


                    }
                    break;
                case 30 :
                    // InternalRailSL.g:1432:2: ( ( 'OC_JCT_0' ) )
                    {
                    // InternalRailSL.g:1432:2: ( ( 'OC_JCT_0' ) )
                    // InternalRailSL.g:1433:3: ( 'OC_JCT_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29()); 
                    // InternalRailSL.g:1434:3: ( 'OC_JCT_0' )
                    // InternalRailSL.g:1434:4: 'OC_JCT_0'
                    {
                    match(input,83,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29()); 

                    }


                    }
                    break;
                case 31 :
                    // InternalRailSL.g:1438:2: ( ( 'IC_JCT_0' ) )
                    {
                    // InternalRailSL.g:1438:2: ( ( 'IC_JCT_0' ) )
                    // InternalRailSL.g:1439:3: ( 'IC_JCT_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30()); 
                    // InternalRailSL.g:1440:3: ( 'IC_JCT_0' )
                    // InternalRailSL.g:1440:4: 'IC_JCT_0'
                    {
                    match(input,84,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30()); 

                    }


                    }
                    break;
                case 32 :
                    // InternalRailSL.g:1444:2: ( ( 'IC_LN_0' ) )
                    {
                    // InternalRailSL.g:1444:2: ( ( 'IC_LN_0' ) )
                    // InternalRailSL.g:1445:3: ( 'IC_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31()); 
                    // InternalRailSL.g:1446:3: ( 'IC_LN_0' )
                    // InternalRailSL.g:1446:4: 'IC_LN_0'
                    {
                    match(input,85,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31()); 

                    }


                    }
                    break;
                case 33 :
                    // InternalRailSL.g:1450:2: ( ( 'IC_LN_1' ) )
                    {
                    // InternalRailSL.g:1450:2: ( ( 'IC_LN_1' ) )
                    // InternalRailSL.g:1451:3: ( 'IC_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32()); 
                    // InternalRailSL.g:1452:3: ( 'IC_LN_1' )
                    // InternalRailSL.g:1452:4: 'IC_LN_1'
                    {
                    match(input,86,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32()); 

                    }


                    }
                    break;
                case 34 :
                    // InternalRailSL.g:1456:2: ( ( 'IC_LN_2' ) )
                    {
                    // InternalRailSL.g:1456:2: ( ( 'IC_LN_2' ) )
                    // InternalRailSL.g:1457:3: ( 'IC_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33()); 
                    // InternalRailSL.g:1458:3: ( 'IC_LN_2' )
                    // InternalRailSL.g:1458:4: 'IC_LN_2'
                    {
                    match(input,87,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33()); 

                    }


                    }
                    break;
                case 35 :
                    // InternalRailSL.g:1462:2: ( ( 'IC_LN_3' ) )
                    {
                    // InternalRailSL.g:1462:2: ( ( 'IC_LN_3' ) )
                    // InternalRailSL.g:1463:3: ( 'IC_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34()); 
                    // InternalRailSL.g:1464:3: ( 'IC_LN_3' )
                    // InternalRailSL.g:1464:4: 'IC_LN_3'
                    {
                    match(input,88,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34()); 

                    }


                    }
                    break;
                case 36 :
                    // InternalRailSL.g:1468:2: ( ( 'IC_LN_4' ) )
                    {
                    // InternalRailSL.g:1468:2: ( ( 'IC_LN_4' ) )
                    // InternalRailSL.g:1469:3: ( 'IC_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35()); 
                    // InternalRailSL.g:1470:3: ( 'IC_LN_4' )
                    // InternalRailSL.g:1470:4: 'IC_LN_4'
                    {
                    match(input,89,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35()); 

                    }


                    }
                    break;
                case 37 :
                    // InternalRailSL.g:1474:2: ( ( 'IC_LN_5' ) )
                    {
                    // InternalRailSL.g:1474:2: ( ( 'IC_LN_5' ) )
                    // InternalRailSL.g:1475:3: ( 'IC_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36()); 
                    // InternalRailSL.g:1476:3: ( 'IC_LN_5' )
                    // InternalRailSL.g:1476:4: 'IC_LN_5'
                    {
                    match(input,90,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36()); 

                    }


                    }
                    break;
                case 38 :
                    // InternalRailSL.g:1480:2: ( ( 'IC_ST_0' ) )
                    {
                    // InternalRailSL.g:1480:2: ( ( 'IC_ST_0' ) )
                    // InternalRailSL.g:1481:3: ( 'IC_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37()); 
                    // InternalRailSL.g:1482:3: ( 'IC_ST_0' )
                    // InternalRailSL.g:1482:4: 'IC_ST_0'
                    {
                    match(input,91,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37()); 

                    }


                    }
                    break;
                case 39 :
                    // InternalRailSL.g:1486:2: ( ( 'IC_ST_1' ) )
                    {
                    // InternalRailSL.g:1486:2: ( ( 'IC_ST_1' ) )
                    // InternalRailSL.g:1487:3: ( 'IC_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38()); 
                    // InternalRailSL.g:1488:3: ( 'IC_ST_1' )
                    // InternalRailSL.g:1488:4: 'IC_ST_1'
                    {
                    match(input,92,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38()); 

                    }


                    }
                    break;
                case 40 :
                    // InternalRailSL.g:1492:2: ( ( 'IC_ST_2' ) )
                    {
                    // InternalRailSL.g:1492:2: ( ( 'IC_ST_2' ) )
                    // InternalRailSL.g:1493:3: ( 'IC_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39()); 
                    // InternalRailSL.g:1494:3: ( 'IC_ST_2' )
                    // InternalRailSL.g:1494:4: 'IC_ST_2'
                    {
                    match(input,93,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39()); 

                    }


                    }
                    break;
                case 41 :
                    // InternalRailSL.g:1498:2: ( ( 'IC_ST_3' ) )
                    {
                    // InternalRailSL.g:1498:2: ( ( 'IC_ST_3' ) )
                    // InternalRailSL.g:1499:3: ( 'IC_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40()); 
                    // InternalRailSL.g:1500:3: ( 'IC_ST_3' )
                    // InternalRailSL.g:1500:4: 'IC_ST_3'
                    {
                    match(input,94,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40()); 

                    }


                    }
                    break;
                case 42 :
                    // InternalRailSL.g:1504:2: ( ( 'IC_ST_4' ) )
                    {
                    // InternalRailSL.g:1504:2: ( ( 'IC_ST_4' ) )
                    // InternalRailSL.g:1505:3: ( 'IC_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41()); 
                    // InternalRailSL.g:1506:3: ( 'IC_ST_4' )
                    // InternalRailSL.g:1506:4: 'IC_ST_4'
                    {
                    match(input,95,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41()); 

                    }


                    }
                    break;
                case 43 :
                    // InternalRailSL.g:1510:2: ( ( 'IO_LN_0' ) )
                    {
                    // InternalRailSL.g:1510:2: ( ( 'IO_LN_0' ) )
                    // InternalRailSL.g:1511:3: ( 'IO_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42()); 
                    // InternalRailSL.g:1512:3: ( 'IO_LN_0' )
                    // InternalRailSL.g:1512:4: 'IO_LN_0'
                    {
                    match(input,96,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42()); 

                    }


                    }
                    break;
                case 44 :
                    // InternalRailSL.g:1516:2: ( ( 'IO_LN_1' ) )
                    {
                    // InternalRailSL.g:1516:2: ( ( 'IO_LN_1' ) )
                    // InternalRailSL.g:1517:3: ( 'IO_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43()); 
                    // InternalRailSL.g:1518:3: ( 'IO_LN_1' )
                    // InternalRailSL.g:1518:4: 'IO_LN_1'
                    {
                    match(input,97,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43()); 

                    }


                    }
                    break;
                case 45 :
                    // InternalRailSL.g:1522:2: ( ( 'IO_LN_2' ) )
                    {
                    // InternalRailSL.g:1522:2: ( ( 'IO_LN_2' ) )
                    // InternalRailSL.g:1523:3: ( 'IO_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44()); 
                    // InternalRailSL.g:1524:3: ( 'IO_LN_2' )
                    // InternalRailSL.g:1524:4: 'IO_LN_2'
                    {
                    match(input,98,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44()); 

                    }


                    }
                    break;
                case 46 :
                    // InternalRailSL.g:1528:2: ( ( 'OI_LN_0' ) )
                    {
                    // InternalRailSL.g:1528:2: ( ( 'OI_LN_0' ) )
                    // InternalRailSL.g:1529:3: ( 'OI_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45()); 
                    // InternalRailSL.g:1530:3: ( 'OI_LN_0' )
                    // InternalRailSL.g:1530:4: 'OI_LN_0'
                    {
                    match(input,99,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45()); 

                    }


                    }
                    break;
                case 47 :
                    // InternalRailSL.g:1534:2: ( ( 'OI_LN_1' ) )
                    {
                    // InternalRailSL.g:1534:2: ( ( 'OI_LN_1' ) )
                    // InternalRailSL.g:1535:3: ( 'OI_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46()); 
                    // InternalRailSL.g:1536:3: ( 'OI_LN_1' )
                    // InternalRailSL.g:1536:4: 'OI_LN_1'
                    {
                    match(input,100,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46()); 

                    }


                    }
                    break;
                case 48 :
                    // InternalRailSL.g:1540:2: ( ( 'OI_LN_2' ) )
                    {
                    // InternalRailSL.g:1540:2: ( ( 'OI_LN_2' ) )
                    // InternalRailSL.g:1541:3: ( 'OI_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_2EnumLiteralDeclaration_47()); 
                    // InternalRailSL.g:1542:3: ( 'OI_LN_2' )
                    // InternalRailSL.g:1542:4: 'OI_LN_2'
                    {
                    match(input,101,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOI_LN_2EnumLiteralDeclaration_47()); 

                    }


                    }
                    break;

            }
        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RailSegment__Alternatives"


    // $ANTLR start "rule__Block__Group__0"
    // InternalRailSL.g:1550:1: rule__Block__Group__0 : rule__Block__Group__0__Impl rule__Block__Group__1 ;
    public final void rule__Block__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1554:1: ( rule__Block__Group__0__Impl rule__Block__Group__1 )
            // InternalRailSL.g:1555:2: rule__Block__Group__0__Impl rule__Block__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__Block__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Block__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__0"


    // $ANTLR start "rule__Block__Group__0__Impl"
    // InternalRailSL.g:1562:1: rule__Block__Group__0__Impl : ( ( rule__Block__Alternatives_0 ) ) ;
    public final void rule__Block__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1566:1: ( ( ( rule__Block__Alternatives_0 ) ) )
            // InternalRailSL.g:1567:1: ( ( rule__Block__Alternatives_0 ) )
            {
            // InternalRailSL.g:1567:1: ( ( rule__Block__Alternatives_0 ) )
            // InternalRailSL.g:1568:2: ( rule__Block__Alternatives_0 )
            {
             before(grammarAccess.getBlockAccess().getAlternatives_0()); 
            // InternalRailSL.g:1569:2: ( rule__Block__Alternatives_0 )
            // InternalRailSL.g:1569:3: rule__Block__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__Block__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getBlockAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__0__Impl"


    // $ANTLR start "rule__Block__Group__1"
    // InternalRailSL.g:1577:1: rule__Block__Group__1 : rule__Block__Group__1__Impl rule__Block__Group__2 ;
    public final void rule__Block__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1581:1: ( rule__Block__Group__1__Impl rule__Block__Group__2 )
            // InternalRailSL.g:1582:2: rule__Block__Group__1__Impl rule__Block__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__Block__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Block__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__1"


    // $ANTLR start "rule__Block__Group__1__Impl"
    // InternalRailSL.g:1589:1: rule__Block__Group__1__Impl : ( ':' ) ;
    public final void rule__Block__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1593:1: ( ( ':' ) )
            // InternalRailSL.g:1594:1: ( ':' )
            {
            // InternalRailSL.g:1594:1: ( ':' )
            // InternalRailSL.g:1595:2: ':'
            {
             before(grammarAccess.getBlockAccess().getColonKeyword_1()); 
            match(input,102,FOLLOW_2); 
             after(grammarAccess.getBlockAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__1__Impl"


    // $ANTLR start "rule__Block__Group__2"
    // InternalRailSL.g:1604:1: rule__Block__Group__2 : rule__Block__Group__2__Impl rule__Block__Group__3 ;
    public final void rule__Block__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1608:1: ( rule__Block__Group__2__Impl rule__Block__Group__3 )
            // InternalRailSL.g:1609:2: rule__Block__Group__2__Impl rule__Block__Group__3
            {
            pushFollow(FOLLOW_5);
            rule__Block__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Block__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__2"


    // $ANTLR start "rule__Block__Group__2__Impl"
    // InternalRailSL.g:1616:1: rule__Block__Group__2__Impl : ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) ) ;
    public final void rule__Block__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1620:1: ( ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) ) )
            // InternalRailSL.g:1621:1: ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) )
            {
            // InternalRailSL.g:1621:1: ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) )
            // InternalRailSL.g:1622:2: ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* )
            {
            // InternalRailSL.g:1622:2: ( ( rule__Block__StatementsAssignment_2 ) )
            // InternalRailSL.g:1623:3: ( rule__Block__StatementsAssignment_2 )
            {
             before(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 
            // InternalRailSL.g:1624:3: ( rule__Block__StatementsAssignment_2 )
            // InternalRailSL.g:1624:4: rule__Block__StatementsAssignment_2
            {
            pushFollow(FOLLOW_6);
            rule__Block__StatementsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 

            }

            // InternalRailSL.g:1627:2: ( ( rule__Block__StatementsAssignment_2 )* )
            // InternalRailSL.g:1628:3: ( rule__Block__StatementsAssignment_2 )*
            {
             before(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 
            // InternalRailSL.g:1629:3: ( rule__Block__StatementsAssignment_2 )*
            loop30:
            do {
                int alt30=2;
                int LA30_0 = input.LA(1);

                if ( ((LA30_0>=12 && LA30_0<=15)||(LA30_0>=18 && LA30_0<=19)||(LA30_0>=22 && LA30_0<=25)||(LA30_0>=30 && LA30_0<=31)||(LA30_0>=39 && LA30_0<=42)||(LA30_0>=44 && LA30_0<=47)) ) {
                    alt30=1;
                }


                switch (alt30) {
            	case 1 :
            	    // InternalRailSL.g:1629:4: rule__Block__StatementsAssignment_2
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Block__StatementsAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop30;
                }
            } while (true);

             after(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__2__Impl"


    // $ANTLR start "rule__Block__Group__3"
    // InternalRailSL.g:1638:1: rule__Block__Group__3 : rule__Block__Group__3__Impl rule__Block__Group__4 ;
    public final void rule__Block__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1642:1: ( rule__Block__Group__3__Impl rule__Block__Group__4 )
            // InternalRailSL.g:1643:2: rule__Block__Group__3__Impl rule__Block__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__Block__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__Block__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__3"


    // $ANTLR start "rule__Block__Group__3__Impl"
    // InternalRailSL.g:1650:1: rule__Block__Group__3__Impl : ( ( rule__Block__EndAssignment_3 ) ) ;
    public final void rule__Block__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1654:1: ( ( ( rule__Block__EndAssignment_3 ) ) )
            // InternalRailSL.g:1655:1: ( ( rule__Block__EndAssignment_3 ) )
            {
            // InternalRailSL.g:1655:1: ( ( rule__Block__EndAssignment_3 ) )
            // InternalRailSL.g:1656:2: ( rule__Block__EndAssignment_3 )
            {
             before(grammarAccess.getBlockAccess().getEndAssignment_3()); 
            // InternalRailSL.g:1657:2: ( rule__Block__EndAssignment_3 )
            // InternalRailSL.g:1657:3: rule__Block__EndAssignment_3
            {
            pushFollow(FOLLOW_2);
            rule__Block__EndAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getBlockAccess().getEndAssignment_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__3__Impl"


    // $ANTLR start "rule__Block__Group__4"
    // InternalRailSL.g:1665:1: rule__Block__Group__4 : rule__Block__Group__4__Impl ;
    public final void rule__Block__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1669:1: ( rule__Block__Group__4__Impl )
            // InternalRailSL.g:1670:2: rule__Block__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__Block__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__4"


    // $ANTLR start "rule__Block__Group__4__Impl"
    // InternalRailSL.g:1676:1: rule__Block__Group__4__Impl : ( '.' ) ;
    public final void rule__Block__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1680:1: ( ( '.' ) )
            // InternalRailSL.g:1681:1: ( '.' )
            {
            // InternalRailSL.g:1681:1: ( '.' )
            // InternalRailSL.g:1682:2: '.'
            {
             before(grammarAccess.getBlockAccess().getFullStopKeyword_4()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getBlockAccess().getFullStopKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__Group__4__Impl"


    // $ANTLR start "rule__TrackStatement__Group__0"
    // InternalRailSL.g:1692:1: rule__TrackStatement__Group__0 : rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1 ;
    public final void rule__TrackStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1696:1: ( rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1 )
            // InternalRailSL.g:1697:2: rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1
            {
            pushFollow(FOLLOW_8);
            rule__TrackStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__0"


    // $ANTLR start "rule__TrackStatement__Group__0__Impl"
    // InternalRailSL.g:1704:1: rule__TrackStatement__Group__0__Impl : ( ( rule__TrackStatement__Alternatives_0 ) ) ;
    public final void rule__TrackStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1708:1: ( ( ( rule__TrackStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:1709:1: ( ( rule__TrackStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:1709:1: ( ( rule__TrackStatement__Alternatives_0 ) )
            // InternalRailSL.g:1710:2: ( rule__TrackStatement__Alternatives_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:1711:2: ( rule__TrackStatement__Alternatives_0 )
            // InternalRailSL.g:1711:3: rule__TrackStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__0__Impl"


    // $ANTLR start "rule__TrackStatement__Group__1"
    // InternalRailSL.g:1719:1: rule__TrackStatement__Group__1 : rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2 ;
    public final void rule__TrackStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1723:1: ( rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2 )
            // InternalRailSL.g:1724:2: rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__TrackStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__1"


    // $ANTLR start "rule__TrackStatement__Group__1__Impl"
    // InternalRailSL.g:1731:1: rule__TrackStatement__Group__1__Impl : ( 'track' ) ;
    public final void rule__TrackStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1735:1: ( ( 'track' ) )
            // InternalRailSL.g:1736:1: ( 'track' )
            {
            // InternalRailSL.g:1736:1: ( 'track' )
            // InternalRailSL.g:1737:2: 'track'
            {
             before(grammarAccess.getTrackStatementAccess().getTrackKeyword_1()); 
            match(input,104,FOLLOW_2); 
             after(grammarAccess.getTrackStatementAccess().getTrackKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__1__Impl"


    // $ANTLR start "rule__TrackStatement__Group__2"
    // InternalRailSL.g:1746:1: rule__TrackStatement__Group__2 : rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3 ;
    public final void rule__TrackStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1750:1: ( rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3 )
            // InternalRailSL.g:1751:2: rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__TrackStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__2"


    // $ANTLR start "rule__TrackStatement__Group__2__Impl"
    // InternalRailSL.g:1758:1: rule__TrackStatement__Group__2__Impl : ( ( rule__TrackStatement__SegmentsAssignment_2 ) ) ;
    public final void rule__TrackStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1762:1: ( ( ( rule__TrackStatement__SegmentsAssignment_2 ) ) )
            // InternalRailSL.g:1763:1: ( ( rule__TrackStatement__SegmentsAssignment_2 ) )
            {
            // InternalRailSL.g:1763:1: ( ( rule__TrackStatement__SegmentsAssignment_2 ) )
            // InternalRailSL.g:1764:2: ( rule__TrackStatement__SegmentsAssignment_2 )
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_2()); 
            // InternalRailSL.g:1765:2: ( rule__TrackStatement__SegmentsAssignment_2 )
            // InternalRailSL.g:1765:3: rule__TrackStatement__SegmentsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__SegmentsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__2__Impl"


    // $ANTLR start "rule__TrackStatement__Group__3"
    // InternalRailSL.g:1773:1: rule__TrackStatement__Group__3 : rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4 ;
    public final void rule__TrackStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1777:1: ( rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4 )
            // InternalRailSL.g:1778:2: rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__TrackStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__3"


    // $ANTLR start "rule__TrackStatement__Group__3__Impl"
    // InternalRailSL.g:1785:1: rule__TrackStatement__Group__3__Impl : ( ( rule__TrackStatement__Group_3__0 )* ) ;
    public final void rule__TrackStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1789:1: ( ( ( rule__TrackStatement__Group_3__0 )* ) )
            // InternalRailSL.g:1790:1: ( ( rule__TrackStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:1790:1: ( ( rule__TrackStatement__Group_3__0 )* )
            // InternalRailSL.g:1791:2: ( rule__TrackStatement__Group_3__0 )*
            {
             before(grammarAccess.getTrackStatementAccess().getGroup_3()); 
            // InternalRailSL.g:1792:2: ( rule__TrackStatement__Group_3__0 )*
            loop31:
            do {
                int alt31=2;
                int LA31_0 = input.LA(1);

                if ( ((LA31_0>=16 && LA31_0<=17)) ) {
                    alt31=1;
                }


                switch (alt31) {
            	case 1 :
            	    // InternalRailSL.g:1792:3: rule__TrackStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__TrackStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop31;
                }
            } while (true);

             after(grammarAccess.getTrackStatementAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__3__Impl"


    // $ANTLR start "rule__TrackStatement__Group__4"
    // InternalRailSL.g:1800:1: rule__TrackStatement__Group__4 : rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5 ;
    public final void rule__TrackStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1804:1: ( rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5 )
            // InternalRailSL.g:1805:2: rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5
            {
            pushFollow(FOLLOW_12);
            rule__TrackStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__4"


    // $ANTLR start "rule__TrackStatement__Group__4__Impl"
    // InternalRailSL.g:1812:1: rule__TrackStatement__Group__4__Impl : ( 'to' ) ;
    public final void rule__TrackStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1816:1: ( ( 'to' ) )
            // InternalRailSL.g:1817:1: ( 'to' )
            {
            // InternalRailSL.g:1817:1: ( 'to' )
            // InternalRailSL.g:1818:2: 'to'
            {
             before(grammarAccess.getTrackStatementAccess().getToKeyword_4()); 
            match(input,105,FOLLOW_2); 
             after(grammarAccess.getTrackStatementAccess().getToKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__4__Impl"


    // $ANTLR start "rule__TrackStatement__Group__5"
    // InternalRailSL.g:1827:1: rule__TrackStatement__Group__5 : rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6 ;
    public final void rule__TrackStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1831:1: ( rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6 )
            // InternalRailSL.g:1832:2: rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__TrackStatement__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__5"


    // $ANTLR start "rule__TrackStatement__Group__5__Impl"
    // InternalRailSL.g:1839:1: rule__TrackStatement__Group__5__Impl : ( ( rule__TrackStatement__Alternatives_5 ) ) ;
    public final void rule__TrackStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1843:1: ( ( ( rule__TrackStatement__Alternatives_5 ) ) )
            // InternalRailSL.g:1844:1: ( ( rule__TrackStatement__Alternatives_5 ) )
            {
            // InternalRailSL.g:1844:1: ( ( rule__TrackStatement__Alternatives_5 ) )
            // InternalRailSL.g:1845:2: ( rule__TrackStatement__Alternatives_5 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_5()); 
            // InternalRailSL.g:1846:2: ( rule__TrackStatement__Alternatives_5 )
            // InternalRailSL.g:1846:3: rule__TrackStatement__Alternatives_5
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Alternatives_5();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getAlternatives_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__5__Impl"


    // $ANTLR start "rule__TrackStatement__Group__6"
    // InternalRailSL.g:1854:1: rule__TrackStatement__Group__6 : rule__TrackStatement__Group__6__Impl ;
    public final void rule__TrackStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1858:1: ( rule__TrackStatement__Group__6__Impl )
            // InternalRailSL.g:1859:2: rule__TrackStatement__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__6"


    // $ANTLR start "rule__TrackStatement__Group__6__Impl"
    // InternalRailSL.g:1865:1: rule__TrackStatement__Group__6__Impl : ( '.' ) ;
    public final void rule__TrackStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1869:1: ( ( '.' ) )
            // InternalRailSL.g:1870:1: ( '.' )
            {
            // InternalRailSL.g:1870:1: ( '.' )
            // InternalRailSL.g:1871:2: '.'
            {
             before(grammarAccess.getTrackStatementAccess().getFullStopKeyword_6()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getTrackStatementAccess().getFullStopKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group__6__Impl"


    // $ANTLR start "rule__TrackStatement__Group_3__0"
    // InternalRailSL.g:1881:1: rule__TrackStatement__Group_3__0 : rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1 ;
    public final void rule__TrackStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1885:1: ( rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1 )
            // InternalRailSL.g:1886:2: rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1
            {
            pushFollow(FOLLOW_9);
            rule__TrackStatement__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_3__0"


    // $ANTLR start "rule__TrackStatement__Group_3__0__Impl"
    // InternalRailSL.g:1893:1: rule__TrackStatement__Group_3__0__Impl : ( ( rule__TrackStatement__Alternatives_3_0 ) ) ;
    public final void rule__TrackStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1897:1: ( ( ( rule__TrackStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:1898:1: ( ( rule__TrackStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:1898:1: ( ( rule__TrackStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:1899:2: ( rule__TrackStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:1900:2: ( rule__TrackStatement__Alternatives_3_0 )
            // InternalRailSL.g:1900:3: rule__TrackStatement__Alternatives_3_0
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Alternatives_3_0();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getAlternatives_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_3__0__Impl"


    // $ANTLR start "rule__TrackStatement__Group_3__1"
    // InternalRailSL.g:1908:1: rule__TrackStatement__Group_3__1 : rule__TrackStatement__Group_3__1__Impl ;
    public final void rule__TrackStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1912:1: ( rule__TrackStatement__Group_3__1__Impl )
            // InternalRailSL.g:1913:2: rule__TrackStatement__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_3__1"


    // $ANTLR start "rule__TrackStatement__Group_3__1__Impl"
    // InternalRailSL.g:1919:1: rule__TrackStatement__Group_3__1__Impl : ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) ) ;
    public final void rule__TrackStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1923:1: ( ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) ) )
            // InternalRailSL.g:1924:1: ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) )
            {
            // InternalRailSL.g:1924:1: ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) )
            // InternalRailSL.g:1925:2: ( rule__TrackStatement__SegmentsAssignment_3_1 )
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_3_1()); 
            // InternalRailSL.g:1926:2: ( rule__TrackStatement__SegmentsAssignment_3_1 )
            // InternalRailSL.g:1926:3: rule__TrackStatement__SegmentsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__SegmentsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_3__1__Impl"


    // $ANTLR start "rule__TrackStatement__Group_5_1__0"
    // InternalRailSL.g:1935:1: rule__TrackStatement__Group_5_1__0 : rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1 ;
    public final void rule__TrackStatement__Group_5_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1939:1: ( rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1 )
            // InternalRailSL.g:1940:2: rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1
            {
            pushFollow(FOLLOW_13);
            rule__TrackStatement__Group_5_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group_5_1__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_5_1__0"


    // $ANTLR start "rule__TrackStatement__Group_5_1__0__Impl"
    // InternalRailSL.g:1947:1: rule__TrackStatement__Group_5_1__0__Impl : ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) ) ;
    public final void rule__TrackStatement__Group_5_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1951:1: ( ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) ) )
            // InternalRailSL.g:1952:1: ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) )
            {
            // InternalRailSL.g:1952:1: ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) )
            // InternalRailSL.g:1953:2: ( rule__TrackStatement__SpeedAssignment_5_1_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_1_0()); 
            // InternalRailSL.g:1954:2: ( rule__TrackStatement__SpeedAssignment_5_1_0 )
            // InternalRailSL.g:1954:3: rule__TrackStatement__SpeedAssignment_5_1_0
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__SpeedAssignment_5_1_0();

            state._fsp--;


            }

             after(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_5_1__0__Impl"


    // $ANTLR start "rule__TrackStatement__Group_5_1__1"
    // InternalRailSL.g:1962:1: rule__TrackStatement__Group_5_1__1 : rule__TrackStatement__Group_5_1__1__Impl ;
    public final void rule__TrackStatement__Group_5_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1966:1: ( rule__TrackStatement__Group_5_1__1__Impl )
            // InternalRailSL.g:1967:2: rule__TrackStatement__Group_5_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TrackStatement__Group_5_1__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_5_1__1"


    // $ANTLR start "rule__TrackStatement__Group_5_1__1__Impl"
    // InternalRailSL.g:1973:1: rule__TrackStatement__Group_5_1__1__Impl : ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? ) ;
    public final void rule__TrackStatement__Group_5_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1977:1: ( ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? ) )
            // InternalRailSL.g:1978:1: ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? )
            {
            // InternalRailSL.g:1978:1: ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? )
            // InternalRailSL.g:1979:2: ( rule__TrackStatement__ReverseAssignment_5_1_1 )?
            {
             before(grammarAccess.getTrackStatementAccess().getReverseAssignment_5_1_1()); 
            // InternalRailSL.g:1980:2: ( rule__TrackStatement__ReverseAssignment_5_1_1 )?
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==116) ) {
                alt32=1;
            }
            switch (alt32) {
                case 1 :
                    // InternalRailSL.g:1980:3: rule__TrackStatement__ReverseAssignment_5_1_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__TrackStatement__ReverseAssignment_5_1_1();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getTrackStatementAccess().getReverseAssignment_5_1_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__Group_5_1__1__Impl"


    // $ANTLR start "rule__PointStatement__Group__0"
    // InternalRailSL.g:1989:1: rule__PointStatement__Group__0 : rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1 ;
    public final void rule__PointStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1993:1: ( rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1 )
            // InternalRailSL.g:1994:2: rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1
            {
            pushFollow(FOLLOW_14);
            rule__PointStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__0"


    // $ANTLR start "rule__PointStatement__Group__0__Impl"
    // InternalRailSL.g:2001:1: rule__PointStatement__Group__0__Impl : ( ( rule__PointStatement__Alternatives_0 ) ) ;
    public final void rule__PointStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2005:1: ( ( ( rule__PointStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2006:1: ( ( rule__PointStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2006:1: ( ( rule__PointStatement__Alternatives_0 ) )
            // InternalRailSL.g:2007:2: ( rule__PointStatement__Alternatives_0 )
            {
             before(grammarAccess.getPointStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2008:2: ( rule__PointStatement__Alternatives_0 )
            // InternalRailSL.g:2008:3: rule__PointStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__0__Impl"


    // $ANTLR start "rule__PointStatement__Group__1"
    // InternalRailSL.g:2016:1: rule__PointStatement__Group__1 : rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2 ;
    public final void rule__PointStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2020:1: ( rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2 )
            // InternalRailSL.g:2021:2: rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2
            {
            pushFollow(FOLLOW_15);
            rule__PointStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__1"


    // $ANTLR start "rule__PointStatement__Group__1__Impl"
    // InternalRailSL.g:2028:1: rule__PointStatement__Group__1__Impl : ( 'point' ) ;
    public final void rule__PointStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2032:1: ( ( 'point' ) )
            // InternalRailSL.g:2033:1: ( 'point' )
            {
            // InternalRailSL.g:2033:1: ( 'point' )
            // InternalRailSL.g:2034:2: 'point'
            {
             before(grammarAccess.getPointStatementAccess().getPointKeyword_1()); 
            match(input,106,FOLLOW_2); 
             after(grammarAccess.getPointStatementAccess().getPointKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__1__Impl"


    // $ANTLR start "rule__PointStatement__Group__2"
    // InternalRailSL.g:2043:1: rule__PointStatement__Group__2 : rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3 ;
    public final void rule__PointStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2047:1: ( rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3 )
            // InternalRailSL.g:2048:2: rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__PointStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__2"


    // $ANTLR start "rule__PointStatement__Group__2__Impl"
    // InternalRailSL.g:2055:1: rule__PointStatement__Group__2__Impl : ( ( rule__PointStatement__PointsAssignment_2 ) ) ;
    public final void rule__PointStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2059:1: ( ( ( rule__PointStatement__PointsAssignment_2 ) ) )
            // InternalRailSL.g:2060:1: ( ( rule__PointStatement__PointsAssignment_2 ) )
            {
            // InternalRailSL.g:2060:1: ( ( rule__PointStatement__PointsAssignment_2 ) )
            // InternalRailSL.g:2061:2: ( rule__PointStatement__PointsAssignment_2 )
            {
             before(grammarAccess.getPointStatementAccess().getPointsAssignment_2()); 
            // InternalRailSL.g:2062:2: ( rule__PointStatement__PointsAssignment_2 )
            // InternalRailSL.g:2062:3: rule__PointStatement__PointsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__PointsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getPointsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__2__Impl"


    // $ANTLR start "rule__PointStatement__Group__3"
    // InternalRailSL.g:2070:1: rule__PointStatement__Group__3 : rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4 ;
    public final void rule__PointStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2074:1: ( rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4 )
            // InternalRailSL.g:2075:2: rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__PointStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__3"


    // $ANTLR start "rule__PointStatement__Group__3__Impl"
    // InternalRailSL.g:2082:1: rule__PointStatement__Group__3__Impl : ( ( rule__PointStatement__Group_3__0 )* ) ;
    public final void rule__PointStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2086:1: ( ( ( rule__PointStatement__Group_3__0 )* ) )
            // InternalRailSL.g:2087:1: ( ( rule__PointStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:2087:1: ( ( rule__PointStatement__Group_3__0 )* )
            // InternalRailSL.g:2088:2: ( rule__PointStatement__Group_3__0 )*
            {
             before(grammarAccess.getPointStatementAccess().getGroup_3()); 
            // InternalRailSL.g:2089:2: ( rule__PointStatement__Group_3__0 )*
            loop33:
            do {
                int alt33=2;
                int LA33_0 = input.LA(1);

                if ( ((LA33_0>=16 && LA33_0<=17)) ) {
                    alt33=1;
                }


                switch (alt33) {
            	case 1 :
            	    // InternalRailSL.g:2089:3: rule__PointStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__PointStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop33;
                }
            } while (true);

             after(grammarAccess.getPointStatementAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__3__Impl"


    // $ANTLR start "rule__PointStatement__Group__4"
    // InternalRailSL.g:2097:1: rule__PointStatement__Group__4 : rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5 ;
    public final void rule__PointStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2101:1: ( rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5 )
            // InternalRailSL.g:2102:2: rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5
            {
            pushFollow(FOLLOW_16);
            rule__PointStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__4"


    // $ANTLR start "rule__PointStatement__Group__4__Impl"
    // InternalRailSL.g:2109:1: rule__PointStatement__Group__4__Impl : ( 'to' ) ;
    public final void rule__PointStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2113:1: ( ( 'to' ) )
            // InternalRailSL.g:2114:1: ( 'to' )
            {
            // InternalRailSL.g:2114:1: ( 'to' )
            // InternalRailSL.g:2115:2: 'to'
            {
             before(grammarAccess.getPointStatementAccess().getToKeyword_4()); 
            match(input,105,FOLLOW_2); 
             after(grammarAccess.getPointStatementAccess().getToKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__4__Impl"


    // $ANTLR start "rule__PointStatement__Group__5"
    // InternalRailSL.g:2124:1: rule__PointStatement__Group__5 : rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6 ;
    public final void rule__PointStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2128:1: ( rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6 )
            // InternalRailSL.g:2129:2: rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__PointStatement__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__5"


    // $ANTLR start "rule__PointStatement__Group__5__Impl"
    // InternalRailSL.g:2136:1: rule__PointStatement__Group__5__Impl : ( ( rule__PointStatement__OrientationAssignment_5 ) ) ;
    public final void rule__PointStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2140:1: ( ( ( rule__PointStatement__OrientationAssignment_5 ) ) )
            // InternalRailSL.g:2141:1: ( ( rule__PointStatement__OrientationAssignment_5 ) )
            {
            // InternalRailSL.g:2141:1: ( ( rule__PointStatement__OrientationAssignment_5 ) )
            // InternalRailSL.g:2142:2: ( rule__PointStatement__OrientationAssignment_5 )
            {
             before(grammarAccess.getPointStatementAccess().getOrientationAssignment_5()); 
            // InternalRailSL.g:2143:2: ( rule__PointStatement__OrientationAssignment_5 )
            // InternalRailSL.g:2143:3: rule__PointStatement__OrientationAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__OrientationAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getOrientationAssignment_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__5__Impl"


    // $ANTLR start "rule__PointStatement__Group__6"
    // InternalRailSL.g:2151:1: rule__PointStatement__Group__6 : rule__PointStatement__Group__6__Impl ;
    public final void rule__PointStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2155:1: ( rule__PointStatement__Group__6__Impl )
            // InternalRailSL.g:2156:2: rule__PointStatement__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__Group__6__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__6"


    // $ANTLR start "rule__PointStatement__Group__6__Impl"
    // InternalRailSL.g:2162:1: rule__PointStatement__Group__6__Impl : ( '.' ) ;
    public final void rule__PointStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2166:1: ( ( '.' ) )
            // InternalRailSL.g:2167:1: ( '.' )
            {
            // InternalRailSL.g:2167:1: ( '.' )
            // InternalRailSL.g:2168:2: '.'
            {
             before(grammarAccess.getPointStatementAccess().getFullStopKeyword_6()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getPointStatementAccess().getFullStopKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group__6__Impl"


    // $ANTLR start "rule__PointStatement__Group_3__0"
    // InternalRailSL.g:2178:1: rule__PointStatement__Group_3__0 : rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1 ;
    public final void rule__PointStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2182:1: ( rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1 )
            // InternalRailSL.g:2183:2: rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1
            {
            pushFollow(FOLLOW_15);
            rule__PointStatement__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__PointStatement__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group_3__0"


    // $ANTLR start "rule__PointStatement__Group_3__0__Impl"
    // InternalRailSL.g:2190:1: rule__PointStatement__Group_3__0__Impl : ( ( rule__PointStatement__Alternatives_3_0 ) ) ;
    public final void rule__PointStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2194:1: ( ( ( rule__PointStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:2195:1: ( ( rule__PointStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:2195:1: ( ( rule__PointStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:2196:2: ( rule__PointStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getPointStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:2197:2: ( rule__PointStatement__Alternatives_3_0 )
            // InternalRailSL.g:2197:3: rule__PointStatement__Alternatives_3_0
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__Alternatives_3_0();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getAlternatives_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group_3__0__Impl"


    // $ANTLR start "rule__PointStatement__Group_3__1"
    // InternalRailSL.g:2205:1: rule__PointStatement__Group_3__1 : rule__PointStatement__Group_3__1__Impl ;
    public final void rule__PointStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2209:1: ( rule__PointStatement__Group_3__1__Impl )
            // InternalRailSL.g:2210:2: rule__PointStatement__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group_3__1"


    // $ANTLR start "rule__PointStatement__Group_3__1__Impl"
    // InternalRailSL.g:2216:1: rule__PointStatement__Group_3__1__Impl : ( ( rule__PointStatement__PointsAssignment_3_1 ) ) ;
    public final void rule__PointStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2220:1: ( ( ( rule__PointStatement__PointsAssignment_3_1 ) ) )
            // InternalRailSL.g:2221:1: ( ( rule__PointStatement__PointsAssignment_3_1 ) )
            {
            // InternalRailSL.g:2221:1: ( ( rule__PointStatement__PointsAssignment_3_1 ) )
            // InternalRailSL.g:2222:2: ( rule__PointStatement__PointsAssignment_3_1 )
            {
             before(grammarAccess.getPointStatementAccess().getPointsAssignment_3_1()); 
            // InternalRailSL.g:2223:2: ( rule__PointStatement__PointsAssignment_3_1 )
            // InternalRailSL.g:2223:3: rule__PointStatement__PointsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__PointStatement__PointsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getPointStatementAccess().getPointsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__Group_3__1__Impl"


    // $ANTLR start "rule__TimeWaitStatement__Group__0"
    // InternalRailSL.g:2232:1: rule__TimeWaitStatement__Group__0 : rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1 ;
    public final void rule__TimeWaitStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2236:1: ( rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1 )
            // InternalRailSL.g:2237:2: rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1
            {
            pushFollow(FOLLOW_17);
            rule__TimeWaitStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__0"


    // $ANTLR start "rule__TimeWaitStatement__Group__0__Impl"
    // InternalRailSL.g:2244:1: rule__TimeWaitStatement__Group__0__Impl : ( ( rule__TimeWaitStatement__Alternatives_0 ) ) ;
    public final void rule__TimeWaitStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2248:1: ( ( ( rule__TimeWaitStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2249:1: ( ( rule__TimeWaitStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2249:1: ( ( rule__TimeWaitStatement__Alternatives_0 ) )
            // InternalRailSL.g:2250:2: ( rule__TimeWaitStatement__Alternatives_0 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2251:2: ( rule__TimeWaitStatement__Alternatives_0 )
            // InternalRailSL.g:2251:3: rule__TimeWaitStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getTimeWaitStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__0__Impl"


    // $ANTLR start "rule__TimeWaitStatement__Group__1"
    // InternalRailSL.g:2259:1: rule__TimeWaitStatement__Group__1 : rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2 ;
    public final void rule__TimeWaitStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2263:1: ( rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2 )
            // InternalRailSL.g:2264:2: rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2
            {
            pushFollow(FOLLOW_17);
            rule__TimeWaitStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__1"


    // $ANTLR start "rule__TimeWaitStatement__Group__1__Impl"
    // InternalRailSL.g:2271:1: rule__TimeWaitStatement__Group__1__Impl : ( ( 'for' )? ) ;
    public final void rule__TimeWaitStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2275:1: ( ( ( 'for' )? ) )
            // InternalRailSL.g:2276:1: ( ( 'for' )? )
            {
            // InternalRailSL.g:2276:1: ( ( 'for' )? )
            // InternalRailSL.g:2277:2: ( 'for' )?
            {
             before(grammarAccess.getTimeWaitStatementAccess().getForKeyword_1()); 
            // InternalRailSL.g:2278:2: ( 'for' )?
            int alt34=2;
            int LA34_0 = input.LA(1);

            if ( (LA34_0==107) ) {
                alt34=1;
            }
            switch (alt34) {
                case 1 :
                    // InternalRailSL.g:2278:3: 'for'
                    {
                    match(input,107,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getTimeWaitStatementAccess().getForKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__1__Impl"


    // $ANTLR start "rule__TimeWaitStatement__Group__2"
    // InternalRailSL.g:2286:1: rule__TimeWaitStatement__Group__2 : rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3 ;
    public final void rule__TimeWaitStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2290:1: ( rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3 )
            // InternalRailSL.g:2291:2: rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3
            {
            pushFollow(FOLLOW_18);
            rule__TimeWaitStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__2"


    // $ANTLR start "rule__TimeWaitStatement__Group__2__Impl"
    // InternalRailSL.g:2298:1: rule__TimeWaitStatement__Group__2__Impl : ( ( rule__TimeWaitStatement__TimeAssignment_2 ) ) ;
    public final void rule__TimeWaitStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2302:1: ( ( ( rule__TimeWaitStatement__TimeAssignment_2 ) ) )
            // InternalRailSL.g:2303:1: ( ( rule__TimeWaitStatement__TimeAssignment_2 ) )
            {
            // InternalRailSL.g:2303:1: ( ( rule__TimeWaitStatement__TimeAssignment_2 ) )
            // InternalRailSL.g:2304:2: ( rule__TimeWaitStatement__TimeAssignment_2 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getTimeAssignment_2()); 
            // InternalRailSL.g:2305:2: ( rule__TimeWaitStatement__TimeAssignment_2 )
            // InternalRailSL.g:2305:3: rule__TimeWaitStatement__TimeAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__TimeAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getTimeWaitStatementAccess().getTimeAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__2__Impl"


    // $ANTLR start "rule__TimeWaitStatement__Group__3"
    // InternalRailSL.g:2313:1: rule__TimeWaitStatement__Group__3 : rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4 ;
    public final void rule__TimeWaitStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2317:1: ( rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4 )
            // InternalRailSL.g:2318:2: rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4
            {
            pushFollow(FOLLOW_7);
            rule__TimeWaitStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__3"


    // $ANTLR start "rule__TimeWaitStatement__Group__3__Impl"
    // InternalRailSL.g:2325:1: rule__TimeWaitStatement__Group__3__Impl : ( ( rule__TimeWaitStatement__Alternatives_3 ) ) ;
    public final void rule__TimeWaitStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2329:1: ( ( ( rule__TimeWaitStatement__Alternatives_3 ) ) )
            // InternalRailSL.g:2330:1: ( ( rule__TimeWaitStatement__Alternatives_3 ) )
            {
            // InternalRailSL.g:2330:1: ( ( rule__TimeWaitStatement__Alternatives_3 ) )
            // InternalRailSL.g:2331:2: ( rule__TimeWaitStatement__Alternatives_3 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getAlternatives_3()); 
            // InternalRailSL.g:2332:2: ( rule__TimeWaitStatement__Alternatives_3 )
            // InternalRailSL.g:2332:3: rule__TimeWaitStatement__Alternatives_3
            {
            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Alternatives_3();

            state._fsp--;


            }

             after(grammarAccess.getTimeWaitStatementAccess().getAlternatives_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__3__Impl"


    // $ANTLR start "rule__TimeWaitStatement__Group__4"
    // InternalRailSL.g:2340:1: rule__TimeWaitStatement__Group__4 : rule__TimeWaitStatement__Group__4__Impl ;
    public final void rule__TimeWaitStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2344:1: ( rule__TimeWaitStatement__Group__4__Impl )
            // InternalRailSL.g:2345:2: rule__TimeWaitStatement__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TimeWaitStatement__Group__4__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__4"


    // $ANTLR start "rule__TimeWaitStatement__Group__4__Impl"
    // InternalRailSL.g:2351:1: rule__TimeWaitStatement__Group__4__Impl : ( '.' ) ;
    public final void rule__TimeWaitStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2355:1: ( ( '.' ) )
            // InternalRailSL.g:2356:1: ( '.' )
            {
            // InternalRailSL.g:2356:1: ( '.' )
            // InternalRailSL.g:2357:2: '.'
            {
             before(grammarAccess.getTimeWaitStatementAccess().getFullStopKeyword_4()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getTimeWaitStatementAccess().getFullStopKeyword_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__Group__4__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__0"
    // InternalRailSL.g:2367:1: rule__ContactWaitStatement__Group__0 : rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1 ;
    public final void rule__ContactWaitStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2371:1: ( rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1 )
            // InternalRailSL.g:2372:2: rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1
            {
            pushFollow(FOLLOW_19);
            rule__ContactWaitStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__0"


    // $ANTLR start "rule__ContactWaitStatement__Group__0__Impl"
    // InternalRailSL.g:2379:1: rule__ContactWaitStatement__Group__0__Impl : ( ( rule__ContactWaitStatement__EventAssignment_0 ) ) ;
    public final void rule__ContactWaitStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2383:1: ( ( ( rule__ContactWaitStatement__EventAssignment_0 ) ) )
            // InternalRailSL.g:2384:1: ( ( rule__ContactWaitStatement__EventAssignment_0 ) )
            {
            // InternalRailSL.g:2384:1: ( ( rule__ContactWaitStatement__EventAssignment_0 ) )
            // InternalRailSL.g:2385:2: ( rule__ContactWaitStatement__EventAssignment_0 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getEventAssignment_0()); 
            // InternalRailSL.g:2386:2: ( rule__ContactWaitStatement__EventAssignment_0 )
            // InternalRailSL.g:2386:3: rule__ContactWaitStatement__EventAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__EventAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getEventAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__0__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__1"
    // InternalRailSL.g:2394:1: rule__ContactWaitStatement__Group__1 : rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2 ;
    public final void rule__ContactWaitStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2398:1: ( rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2 )
            // InternalRailSL.g:2399:2: rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2
            {
            pushFollow(FOLLOW_20);
            rule__ContactWaitStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__1"


    // $ANTLR start "rule__ContactWaitStatement__Group__1__Impl"
    // InternalRailSL.g:2406:1: rule__ContactWaitStatement__Group__1__Impl : ( ( rule__ContactWaitStatement__ContactAssignment_1 ) ) ;
    public final void rule__ContactWaitStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2410:1: ( ( ( rule__ContactWaitStatement__ContactAssignment_1 ) ) )
            // InternalRailSL.g:2411:1: ( ( rule__ContactWaitStatement__ContactAssignment_1 ) )
            {
            // InternalRailSL.g:2411:1: ( ( rule__ContactWaitStatement__ContactAssignment_1 ) )
            // InternalRailSL.g:2412:2: ( rule__ContactWaitStatement__ContactAssignment_1 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactAssignment_1()); 
            // InternalRailSL.g:2413:2: ( rule__ContactWaitStatement__ContactAssignment_1 )
            // InternalRailSL.g:2413:3: rule__ContactWaitStatement__ContactAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__ContactAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getContactAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__1__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__2"
    // InternalRailSL.g:2421:1: rule__ContactWaitStatement__Group__2 : rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3 ;
    public final void rule__ContactWaitStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2425:1: ( rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3 )
            // InternalRailSL.g:2426:2: rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3
            {
            pushFollow(FOLLOW_21);
            rule__ContactWaitStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__2"


    // $ANTLR start "rule__ContactWaitStatement__Group__2__Impl"
    // InternalRailSL.g:2433:1: rule__ContactWaitStatement__Group__2__Impl : ( 'contact' ) ;
    public final void rule__ContactWaitStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2437:1: ( ( 'contact' ) )
            // InternalRailSL.g:2438:1: ( 'contact' )
            {
            // InternalRailSL.g:2438:1: ( 'contact' )
            // InternalRailSL.g:2439:2: 'contact'
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactKeyword_2()); 
            match(input,108,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getContactKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__2__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__3"
    // InternalRailSL.g:2448:1: rule__ContactWaitStatement__Group__3 : rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4 ;
    public final void rule__ContactWaitStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2452:1: ( rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4 )
            // InternalRailSL.g:2453:2: rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4
            {
            pushFollow(FOLLOW_21);
            rule__ContactWaitStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__3"


    // $ANTLR start "rule__ContactWaitStatement__Group__3__Impl"
    // InternalRailSL.g:2460:1: rule__ContactWaitStatement__Group__3__Impl : ( ( 'of' )? ) ;
    public final void rule__ContactWaitStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2464:1: ( ( ( 'of' )? ) )
            // InternalRailSL.g:2465:1: ( ( 'of' )? )
            {
            // InternalRailSL.g:2465:1: ( ( 'of' )? )
            // InternalRailSL.g:2466:2: ( 'of' )?
            {
             before(grammarAccess.getContactWaitStatementAccess().getOfKeyword_3()); 
            // InternalRailSL.g:2467:2: ( 'of' )?
            int alt35=2;
            int LA35_0 = input.LA(1);

            if ( (LA35_0==109) ) {
                alt35=1;
            }
            switch (alt35) {
                case 1 :
                    // InternalRailSL.g:2467:3: 'of'
                    {
                    match(input,109,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getContactWaitStatementAccess().getOfKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__3__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__4"
    // InternalRailSL.g:2475:1: rule__ContactWaitStatement__Group__4 : rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5 ;
    public final void rule__ContactWaitStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2479:1: ( rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5 )
            // InternalRailSL.g:2480:2: rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__ContactWaitStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__4"


    // $ANTLR start "rule__ContactWaitStatement__Group__4__Impl"
    // InternalRailSL.g:2487:1: rule__ContactWaitStatement__Group__4__Impl : ( ( rule__ContactWaitStatement__SegmentAssignment_4 ) ) ;
    public final void rule__ContactWaitStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2491:1: ( ( ( rule__ContactWaitStatement__SegmentAssignment_4 ) ) )
            // InternalRailSL.g:2492:1: ( ( rule__ContactWaitStatement__SegmentAssignment_4 ) )
            {
            // InternalRailSL.g:2492:1: ( ( rule__ContactWaitStatement__SegmentAssignment_4 ) )
            // InternalRailSL.g:2493:2: ( rule__ContactWaitStatement__SegmentAssignment_4 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getSegmentAssignment_4()); 
            // InternalRailSL.g:2494:2: ( rule__ContactWaitStatement__SegmentAssignment_4 )
            // InternalRailSL.g:2494:3: rule__ContactWaitStatement__SegmentAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__SegmentAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getSegmentAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__4__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__5"
    // InternalRailSL.g:2502:1: rule__ContactWaitStatement__Group__5 : rule__ContactWaitStatement__Group__5__Impl ;
    public final void rule__ContactWaitStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2506:1: ( rule__ContactWaitStatement__Group__5__Impl )
            // InternalRailSL.g:2507:2: rule__ContactWaitStatement__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__5"


    // $ANTLR start "rule__ContactWaitStatement__Group__5__Impl"
    // InternalRailSL.g:2513:1: rule__ContactWaitStatement__Group__5__Impl : ( '.' ) ;
    public final void rule__ContactWaitStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2517:1: ( ( '.' ) )
            // InternalRailSL.g:2518:1: ( '.' )
            {
            // InternalRailSL.g:2518:1: ( '.' )
            // InternalRailSL.g:2519:2: '.'
            {
             before(grammarAccess.getContactWaitStatementAccess().getFullStopKeyword_5()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getFullStopKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__Group__5__Impl"


    // $ANTLR start "rule__CrossingStatement__Group__0"
    // InternalRailSL.g:2529:1: rule__CrossingStatement__Group__0 : rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1 ;
    public final void rule__CrossingStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2533:1: ( rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1 )
            // InternalRailSL.g:2534:2: rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1
            {
            pushFollow(FOLLOW_22);
            rule__CrossingStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CrossingStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__0"


    // $ANTLR start "rule__CrossingStatement__Group__0__Impl"
    // InternalRailSL.g:2541:1: rule__CrossingStatement__Group__0__Impl : ( ( rule__CrossingStatement__ModeAssignment_0 ) ) ;
    public final void rule__CrossingStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2545:1: ( ( ( rule__CrossingStatement__ModeAssignment_0 ) ) )
            // InternalRailSL.g:2546:1: ( ( rule__CrossingStatement__ModeAssignment_0 ) )
            {
            // InternalRailSL.g:2546:1: ( ( rule__CrossingStatement__ModeAssignment_0 ) )
            // InternalRailSL.g:2547:2: ( rule__CrossingStatement__ModeAssignment_0 )
            {
             before(grammarAccess.getCrossingStatementAccess().getModeAssignment_0()); 
            // InternalRailSL.g:2548:2: ( rule__CrossingStatement__ModeAssignment_0 )
            // InternalRailSL.g:2548:3: rule__CrossingStatement__ModeAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__CrossingStatement__ModeAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getCrossingStatementAccess().getModeAssignment_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__0__Impl"


    // $ANTLR start "rule__CrossingStatement__Group__1"
    // InternalRailSL.g:2556:1: rule__CrossingStatement__Group__1 : rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2 ;
    public final void rule__CrossingStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2560:1: ( rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2 )
            // InternalRailSL.g:2561:2: rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__CrossingStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__CrossingStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__1"


    // $ANTLR start "rule__CrossingStatement__Group__1__Impl"
    // InternalRailSL.g:2568:1: rule__CrossingStatement__Group__1__Impl : ( 'crossing' ) ;
    public final void rule__CrossingStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2572:1: ( ( 'crossing' ) )
            // InternalRailSL.g:2573:1: ( 'crossing' )
            {
            // InternalRailSL.g:2573:1: ( 'crossing' )
            // InternalRailSL.g:2574:2: 'crossing'
            {
             before(grammarAccess.getCrossingStatementAccess().getCrossingKeyword_1()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getCrossingStatementAccess().getCrossingKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__1__Impl"


    // $ANTLR start "rule__CrossingStatement__Group__2"
    // InternalRailSL.g:2583:1: rule__CrossingStatement__Group__2 : rule__CrossingStatement__Group__2__Impl ;
    public final void rule__CrossingStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2587:1: ( rule__CrossingStatement__Group__2__Impl )
            // InternalRailSL.g:2588:2: rule__CrossingStatement__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__CrossingStatement__Group__2__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__2"


    // $ANTLR start "rule__CrossingStatement__Group__2__Impl"
    // InternalRailSL.g:2594:1: rule__CrossingStatement__Group__2__Impl : ( '.' ) ;
    public final void rule__CrossingStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2598:1: ( ( '.' ) )
            // InternalRailSL.g:2599:1: ( '.' )
            {
            // InternalRailSL.g:2599:1: ( '.' )
            // InternalRailSL.g:2600:2: '.'
            {
             before(grammarAccess.getCrossingStatementAccess().getFullStopKeyword_2()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getCrossingStatementAccess().getFullStopKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__Group__2__Impl"


    // $ANTLR start "rule__LightStatement__Group__0"
    // InternalRailSL.g:2610:1: rule__LightStatement__Group__0 : rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1 ;
    public final void rule__LightStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2614:1: ( rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1 )
            // InternalRailSL.g:2615:2: rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1
            {
            pushFollow(FOLLOW_23);
            rule__LightStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__0"


    // $ANTLR start "rule__LightStatement__Group__0__Impl"
    // InternalRailSL.g:2622:1: rule__LightStatement__Group__0__Impl : ( ( rule__LightStatement__Alternatives_0 ) ) ;
    public final void rule__LightStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2626:1: ( ( ( rule__LightStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2627:1: ( ( rule__LightStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2627:1: ( ( rule__LightStatement__Alternatives_0 ) )
            // InternalRailSL.g:2628:2: ( rule__LightStatement__Alternatives_0 )
            {
             before(grammarAccess.getLightStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2629:2: ( rule__LightStatement__Alternatives_0 )
            // InternalRailSL.g:2629:3: rule__LightStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__0__Impl"


    // $ANTLR start "rule__LightStatement__Group__1"
    // InternalRailSL.g:2637:1: rule__LightStatement__Group__1 : rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2 ;
    public final void rule__LightStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2641:1: ( rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2 )
            // InternalRailSL.g:2642:2: rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2
            {
            pushFollow(FOLLOW_15);
            rule__LightStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__1"


    // $ANTLR start "rule__LightStatement__Group__1__Impl"
    // InternalRailSL.g:2649:1: rule__LightStatement__Group__1__Impl : ( 'light' ) ;
    public final void rule__LightStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2653:1: ( ( 'light' ) )
            // InternalRailSL.g:2654:1: ( 'light' )
            {
            // InternalRailSL.g:2654:1: ( 'light' )
            // InternalRailSL.g:2655:2: 'light'
            {
             before(grammarAccess.getLightStatementAccess().getLightKeyword_1()); 
            match(input,111,FOLLOW_2); 
             after(grammarAccess.getLightStatementAccess().getLightKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__1__Impl"


    // $ANTLR start "rule__LightStatement__Group__2"
    // InternalRailSL.g:2664:1: rule__LightStatement__Group__2 : rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3 ;
    public final void rule__LightStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2668:1: ( rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3 )
            // InternalRailSL.g:2669:2: rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3
            {
            pushFollow(FOLLOW_24);
            rule__LightStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__2"


    // $ANTLR start "rule__LightStatement__Group__2__Impl"
    // InternalRailSL.g:2676:1: rule__LightStatement__Group__2__Impl : ( ( rule__LightStatement__LightsAssignment_2 ) ) ;
    public final void rule__LightStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2680:1: ( ( ( rule__LightStatement__LightsAssignment_2 ) ) )
            // InternalRailSL.g:2681:1: ( ( rule__LightStatement__LightsAssignment_2 ) )
            {
            // InternalRailSL.g:2681:1: ( ( rule__LightStatement__LightsAssignment_2 ) )
            // InternalRailSL.g:2682:2: ( rule__LightStatement__LightsAssignment_2 )
            {
             before(grammarAccess.getLightStatementAccess().getLightsAssignment_2()); 
            // InternalRailSL.g:2683:2: ( rule__LightStatement__LightsAssignment_2 )
            // InternalRailSL.g:2683:3: rule__LightStatement__LightsAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__LightsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getLightsAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__2__Impl"


    // $ANTLR start "rule__LightStatement__Group__3"
    // InternalRailSL.g:2691:1: rule__LightStatement__Group__3 : rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4 ;
    public final void rule__LightStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2695:1: ( rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4 )
            // InternalRailSL.g:2696:2: rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4
            {
            pushFollow(FOLLOW_24);
            rule__LightStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__3"


    // $ANTLR start "rule__LightStatement__Group__3__Impl"
    // InternalRailSL.g:2703:1: rule__LightStatement__Group__3__Impl : ( ( rule__LightStatement__Group_3__0 )* ) ;
    public final void rule__LightStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2707:1: ( ( ( rule__LightStatement__Group_3__0 )* ) )
            // InternalRailSL.g:2708:1: ( ( rule__LightStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:2708:1: ( ( rule__LightStatement__Group_3__0 )* )
            // InternalRailSL.g:2709:2: ( rule__LightStatement__Group_3__0 )*
            {
             before(grammarAccess.getLightStatementAccess().getGroup_3()); 
            // InternalRailSL.g:2710:2: ( rule__LightStatement__Group_3__0 )*
            loop36:
            do {
                int alt36=2;
                int LA36_0 = input.LA(1);

                if ( ((LA36_0>=16 && LA36_0<=17)) ) {
                    alt36=1;
                }


                switch (alt36) {
            	case 1 :
            	    // InternalRailSL.g:2710:3: rule__LightStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__LightStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop36;
                }
            } while (true);

             after(grammarAccess.getLightStatementAccess().getGroup_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__3__Impl"


    // $ANTLR start "rule__LightStatement__Group__4"
    // InternalRailSL.g:2718:1: rule__LightStatement__Group__4 : rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5 ;
    public final void rule__LightStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2722:1: ( rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5 )
            // InternalRailSL.g:2723:2: rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__LightStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__4"


    // $ANTLR start "rule__LightStatement__Group__4__Impl"
    // InternalRailSL.g:2730:1: rule__LightStatement__Group__4__Impl : ( ( rule__LightStatement__StateAssignment_4 ) ) ;
    public final void rule__LightStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2734:1: ( ( ( rule__LightStatement__StateAssignment_4 ) ) )
            // InternalRailSL.g:2735:1: ( ( rule__LightStatement__StateAssignment_4 ) )
            {
            // InternalRailSL.g:2735:1: ( ( rule__LightStatement__StateAssignment_4 ) )
            // InternalRailSL.g:2736:2: ( rule__LightStatement__StateAssignment_4 )
            {
             before(grammarAccess.getLightStatementAccess().getStateAssignment_4()); 
            // InternalRailSL.g:2737:2: ( rule__LightStatement__StateAssignment_4 )
            // InternalRailSL.g:2737:3: rule__LightStatement__StateAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__StateAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getStateAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__4__Impl"


    // $ANTLR start "rule__LightStatement__Group__5"
    // InternalRailSL.g:2745:1: rule__LightStatement__Group__5 : rule__LightStatement__Group__5__Impl ;
    public final void rule__LightStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2749:1: ( rule__LightStatement__Group__5__Impl )
            // InternalRailSL.g:2750:2: rule__LightStatement__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__5"


    // $ANTLR start "rule__LightStatement__Group__5__Impl"
    // InternalRailSL.g:2756:1: rule__LightStatement__Group__5__Impl : ( '.' ) ;
    public final void rule__LightStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2760:1: ( ( '.' ) )
            // InternalRailSL.g:2761:1: ( '.' )
            {
            // InternalRailSL.g:2761:1: ( '.' )
            // InternalRailSL.g:2762:2: '.'
            {
             before(grammarAccess.getLightStatementAccess().getFullStopKeyword_5()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getLightStatementAccess().getFullStopKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group__5__Impl"


    // $ANTLR start "rule__LightStatement__Group_3__0"
    // InternalRailSL.g:2772:1: rule__LightStatement__Group_3__0 : rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1 ;
    public final void rule__LightStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2776:1: ( rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1 )
            // InternalRailSL.g:2777:2: rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1
            {
            pushFollow(FOLLOW_15);
            rule__LightStatement__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LightStatement__Group_3__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group_3__0"


    // $ANTLR start "rule__LightStatement__Group_3__0__Impl"
    // InternalRailSL.g:2784:1: rule__LightStatement__Group_3__0__Impl : ( ( rule__LightStatement__Alternatives_3_0 ) ) ;
    public final void rule__LightStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2788:1: ( ( ( rule__LightStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:2789:1: ( ( rule__LightStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:2789:1: ( ( rule__LightStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:2790:2: ( rule__LightStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getLightStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:2791:2: ( rule__LightStatement__Alternatives_3_0 )
            // InternalRailSL.g:2791:3: rule__LightStatement__Alternatives_3_0
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__Alternatives_3_0();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getAlternatives_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group_3__0__Impl"


    // $ANTLR start "rule__LightStatement__Group_3__1"
    // InternalRailSL.g:2799:1: rule__LightStatement__Group_3__1 : rule__LightStatement__Group_3__1__Impl ;
    public final void rule__LightStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2803:1: ( rule__LightStatement__Group_3__1__Impl )
            // InternalRailSL.g:2804:2: rule__LightStatement__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__Group_3__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group_3__1"


    // $ANTLR start "rule__LightStatement__Group_3__1__Impl"
    // InternalRailSL.g:2810:1: rule__LightStatement__Group_3__1__Impl : ( ( rule__LightStatement__LightsAssignment_3_1 ) ) ;
    public final void rule__LightStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2814:1: ( ( ( rule__LightStatement__LightsAssignment_3_1 ) ) )
            // InternalRailSL.g:2815:1: ( ( rule__LightStatement__LightsAssignment_3_1 ) )
            {
            // InternalRailSL.g:2815:1: ( ( rule__LightStatement__LightsAssignment_3_1 ) )
            // InternalRailSL.g:2816:2: ( rule__LightStatement__LightsAssignment_3_1 )
            {
             before(grammarAccess.getLightStatementAccess().getLightsAssignment_3_1()); 
            // InternalRailSL.g:2817:2: ( rule__LightStatement__LightsAssignment_3_1 )
            // InternalRailSL.g:2817:3: rule__LightStatement__LightsAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__LightStatement__LightsAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getLightStatementAccess().getLightsAssignment_3_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__Group_3__1__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__0"
    // InternalRailSL.g:2826:1: rule__ConditionalStatement__Group__0 : rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1 ;
    public final void rule__ConditionalStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2830:1: ( rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1 )
            // InternalRailSL.g:2831:2: rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__ConditionalStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__0"


    // $ANTLR start "rule__ConditionalStatement__Group__0__Impl"
    // InternalRailSL.g:2838:1: rule__ConditionalStatement__Group__0__Impl : ( ( rule__ConditionalStatement__Alternatives_0 ) ) ;
    public final void rule__ConditionalStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2842:1: ( ( ( rule__ConditionalStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2843:1: ( ( rule__ConditionalStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2843:1: ( ( rule__ConditionalStatement__Alternatives_0 ) )
            // InternalRailSL.g:2844:2: ( rule__ConditionalStatement__Alternatives_0 )
            {
             before(grammarAccess.getConditionalStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2845:2: ( rule__ConditionalStatement__Alternatives_0 )
            // InternalRailSL.g:2845:3: rule__ConditionalStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__0__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__1"
    // InternalRailSL.g:2853:1: rule__ConditionalStatement__Group__1 : rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2 ;
    public final void rule__ConditionalStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2857:1: ( rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2 )
            // InternalRailSL.g:2858:2: rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2
            {
            pushFollow(FOLLOW_25);
            rule__ConditionalStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__1"


    // $ANTLR start "rule__ConditionalStatement__Group__1__Impl"
    // InternalRailSL.g:2865:1: rule__ConditionalStatement__Group__1__Impl : ( ':' ) ;
    public final void rule__ConditionalStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2869:1: ( ( ':' ) )
            // InternalRailSL.g:2870:1: ( ':' )
            {
            // InternalRailSL.g:2870:1: ( ':' )
            // InternalRailSL.g:2871:2: ':'
            {
             before(grammarAccess.getConditionalStatementAccess().getColonKeyword_1()); 
            match(input,102,FOLLOW_2); 
             after(grammarAccess.getConditionalStatementAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__1__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__2"
    // InternalRailSL.g:2880:1: rule__ConditionalStatement__Group__2 : rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3 ;
    public final void rule__ConditionalStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2884:1: ( rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3 )
            // InternalRailSL.g:2885:2: rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3
            {
            pushFollow(FOLLOW_25);
            rule__ConditionalStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__2"


    // $ANTLR start "rule__ConditionalStatement__Group__2__Impl"
    // InternalRailSL.g:2892:1: rule__ConditionalStatement__Group__2__Impl : ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ;
    public final void rule__ConditionalStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2896:1: ( ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) )
            // InternalRailSL.g:2897:1: ( ( rule__ConditionalStatement__LinesAssignment_2 ) )
            {
            // InternalRailSL.g:2897:1: ( ( rule__ConditionalStatement__LinesAssignment_2 ) )
            // InternalRailSL.g:2898:2: ( rule__ConditionalStatement__LinesAssignment_2 )
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 
            // InternalRailSL.g:2899:2: ( rule__ConditionalStatement__LinesAssignment_2 )
            // InternalRailSL.g:2899:3: rule__ConditionalStatement__LinesAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__LinesAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__2__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__3"
    // InternalRailSL.g:2907:1: rule__ConditionalStatement__Group__3 : rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4 ;
    public final void rule__ConditionalStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2911:1: ( rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4 )
            // InternalRailSL.g:2912:2: rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4
            {
            pushFollow(FOLLOW_26);
            rule__ConditionalStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__3"


    // $ANTLR start "rule__ConditionalStatement__Group__3__Impl"
    // InternalRailSL.g:2919:1: rule__ConditionalStatement__Group__3__Impl : ( ( ( rule__ConditionalStatement__LinesAssignment_3 ) ) ( ( rule__ConditionalStatement__LinesAssignment_3 )* ) ) ;
    public final void rule__ConditionalStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2923:1: ( ( ( ( rule__ConditionalStatement__LinesAssignment_3 ) ) ( ( rule__ConditionalStatement__LinesAssignment_3 )* ) ) )
            // InternalRailSL.g:2924:1: ( ( ( rule__ConditionalStatement__LinesAssignment_3 ) ) ( ( rule__ConditionalStatement__LinesAssignment_3 )* ) )
            {
            // InternalRailSL.g:2924:1: ( ( ( rule__ConditionalStatement__LinesAssignment_3 ) ) ( ( rule__ConditionalStatement__LinesAssignment_3 )* ) )
            // InternalRailSL.g:2925:2: ( ( rule__ConditionalStatement__LinesAssignment_3 ) ) ( ( rule__ConditionalStatement__LinesAssignment_3 )* )
            {
            // InternalRailSL.g:2925:2: ( ( rule__ConditionalStatement__LinesAssignment_3 ) )
            // InternalRailSL.g:2926:3: ( rule__ConditionalStatement__LinesAssignment_3 )
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesAssignment_3()); 
            // InternalRailSL.g:2927:3: ( rule__ConditionalStatement__LinesAssignment_3 )
            // InternalRailSL.g:2927:4: rule__ConditionalStatement__LinesAssignment_3
            {
            pushFollow(FOLLOW_27);
            rule__ConditionalStatement__LinesAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getLinesAssignment_3()); 

            }

            // InternalRailSL.g:2930:2: ( ( rule__ConditionalStatement__LinesAssignment_3 )* )
            // InternalRailSL.g:2931:3: ( rule__ConditionalStatement__LinesAssignment_3 )*
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesAssignment_3()); 
            // InternalRailSL.g:2932:3: ( rule__ConditionalStatement__LinesAssignment_3 )*
            loop37:
            do {
                int alt37=2;
                int LA37_0 = input.LA(1);

                if ( ((LA37_0>=28 && LA37_0<=29)) ) {
                    alt37=1;
                }


                switch (alt37) {
            	case 1 :
            	    // InternalRailSL.g:2932:4: rule__ConditionalStatement__LinesAssignment_3
            	    {
            	    pushFollow(FOLLOW_27);
            	    rule__ConditionalStatement__LinesAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop37;
                }
            } while (true);

             after(grammarAccess.getConditionalStatementAccess().getLinesAssignment_3()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__3__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__4"
    // InternalRailSL.g:2941:1: rule__ConditionalStatement__Group__4 : rule__ConditionalStatement__Group__4__Impl rule__ConditionalStatement__Group__5 ;
    public final void rule__ConditionalStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2945:1: ( rule__ConditionalStatement__Group__4__Impl rule__ConditionalStatement__Group__5 )
            // InternalRailSL.g:2946:2: rule__ConditionalStatement__Group__4__Impl rule__ConditionalStatement__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__ConditionalStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__4"


    // $ANTLR start "rule__ConditionalStatement__Group__4__Impl"
    // InternalRailSL.g:2953:1: rule__ConditionalStatement__Group__4__Impl : ( ( rule__ConditionalStatement__Alternatives_4 ) ) ;
    public final void rule__ConditionalStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2957:1: ( ( ( rule__ConditionalStatement__Alternatives_4 ) ) )
            // InternalRailSL.g:2958:1: ( ( rule__ConditionalStatement__Alternatives_4 ) )
            {
            // InternalRailSL.g:2958:1: ( ( rule__ConditionalStatement__Alternatives_4 ) )
            // InternalRailSL.g:2959:2: ( rule__ConditionalStatement__Alternatives_4 )
            {
             before(grammarAccess.getConditionalStatementAccess().getAlternatives_4()); 
            // InternalRailSL.g:2960:2: ( rule__ConditionalStatement__Alternatives_4 )
            // InternalRailSL.g:2960:3: rule__ConditionalStatement__Alternatives_4
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Alternatives_4();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getAlternatives_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__4__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__5"
    // InternalRailSL.g:2968:1: rule__ConditionalStatement__Group__5 : rule__ConditionalStatement__Group__5__Impl ;
    public final void rule__ConditionalStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2972:1: ( rule__ConditionalStatement__Group__5__Impl )
            // InternalRailSL.g:2973:2: rule__ConditionalStatement__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__5"


    // $ANTLR start "rule__ConditionalStatement__Group__5__Impl"
    // InternalRailSL.g:2979:1: rule__ConditionalStatement__Group__5__Impl : ( '.' ) ;
    public final void rule__ConditionalStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2983:1: ( ( '.' ) )
            // InternalRailSL.g:2984:1: ( '.' )
            {
            // InternalRailSL.g:2984:1: ( '.' )
            // InternalRailSL.g:2985:2: '.'
            {
             before(grammarAccess.getConditionalStatementAccess().getFullStopKeyword_5()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getConditionalStatementAccess().getFullStopKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group__5__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group_0_2__0"
    // InternalRailSL.g:2995:1: rule__ConditionalStatement__Group_0_2__0 : rule__ConditionalStatement__Group_0_2__0__Impl rule__ConditionalStatement__Group_0_2__1 ;
    public final void rule__ConditionalStatement__Group_0_2__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2999:1: ( rule__ConditionalStatement__Group_0_2__0__Impl rule__ConditionalStatement__Group_0_2__1 )
            // InternalRailSL.g:3000:2: rule__ConditionalStatement__Group_0_2__0__Impl rule__ConditionalStatement__Group_0_2__1
            {
            pushFollow(FOLLOW_28);
            rule__ConditionalStatement__Group_0_2__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group_0_2__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group_0_2__0"


    // $ANTLR start "rule__ConditionalStatement__Group_0_2__0__Impl"
    // InternalRailSL.g:3007:1: rule__ConditionalStatement__Group_0_2__0__Impl : ( ( rule__ConditionalStatement__Alternatives_0_2_0 ) ) ;
    public final void rule__ConditionalStatement__Group_0_2__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3011:1: ( ( ( rule__ConditionalStatement__Alternatives_0_2_0 ) ) )
            // InternalRailSL.g:3012:1: ( ( rule__ConditionalStatement__Alternatives_0_2_0 ) )
            {
            // InternalRailSL.g:3012:1: ( ( rule__ConditionalStatement__Alternatives_0_2_0 ) )
            // InternalRailSL.g:3013:2: ( rule__ConditionalStatement__Alternatives_0_2_0 )
            {
             before(grammarAccess.getConditionalStatementAccess().getAlternatives_0_2_0()); 
            // InternalRailSL.g:3014:2: ( rule__ConditionalStatement__Alternatives_0_2_0 )
            // InternalRailSL.g:3014:3: rule__ConditionalStatement__Alternatives_0_2_0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Alternatives_0_2_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getAlternatives_0_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group_0_2__0__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group_0_2__1"
    // InternalRailSL.g:3022:1: rule__ConditionalStatement__Group_0_2__1 : rule__ConditionalStatement__Group_0_2__1__Impl ;
    public final void rule__ConditionalStatement__Group_0_2__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3026:1: ( rule__ConditionalStatement__Group_0_2__1__Impl )
            // InternalRailSL.g:3027:2: rule__ConditionalStatement__Group_0_2__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group_0_2__1__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group_0_2__1"


    // $ANTLR start "rule__ConditionalStatement__Group_0_2__1__Impl"
    // InternalRailSL.g:3033:1: rule__ConditionalStatement__Group_0_2__1__Impl : ( 'any' ) ;
    public final void rule__ConditionalStatement__Group_0_2__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3037:1: ( ( 'any' ) )
            // InternalRailSL.g:3038:1: ( 'any' )
            {
            // InternalRailSL.g:3038:1: ( 'any' )
            // InternalRailSL.g:3039:2: 'any'
            {
             before(grammarAccess.getConditionalStatementAccess().getAnyKeyword_0_2_1()); 
            match(input,112,FOLLOW_2); 
             after(grammarAccess.getConditionalStatementAccess().getAnyKeyword_0_2_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__Group_0_2__1__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__0"
    // InternalRailSL.g:3049:1: rule__ConditionalLine__Group__0 : rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1 ;
    public final void rule__ConditionalLine__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3053:1: ( rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1 )
            // InternalRailSL.g:3054:2: rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1
            {
            pushFollow(FOLLOW_19);
            rule__ConditionalLine__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__0"


    // $ANTLR start "rule__ConditionalLine__Group__0__Impl"
    // InternalRailSL.g:3061:1: rule__ConditionalLine__Group__0__Impl : ( ( rule__ConditionalLine__Alternatives_0 ) ) ;
    public final void rule__ConditionalLine__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3065:1: ( ( ( rule__ConditionalLine__Alternatives_0 ) ) )
            // InternalRailSL.g:3066:1: ( ( rule__ConditionalLine__Alternatives_0 ) )
            {
            // InternalRailSL.g:3066:1: ( ( rule__ConditionalLine__Alternatives_0 ) )
            // InternalRailSL.g:3067:2: ( rule__ConditionalLine__Alternatives_0 )
            {
             before(grammarAccess.getConditionalLineAccess().getAlternatives_0()); 
            // InternalRailSL.g:3068:2: ( rule__ConditionalLine__Alternatives_0 )
            // InternalRailSL.g:3068:3: rule__ConditionalLine__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__0__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__1"
    // InternalRailSL.g:3076:1: rule__ConditionalLine__Group__1 : rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2 ;
    public final void rule__ConditionalLine__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3080:1: ( rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2 )
            // InternalRailSL.g:3081:2: rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2
            {
            pushFollow(FOLLOW_20);
            rule__ConditionalLine__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__1"


    // $ANTLR start "rule__ConditionalLine__Group__1__Impl"
    // InternalRailSL.g:3088:1: rule__ConditionalLine__Group__1__Impl : ( ( rule__ConditionalLine__ContactAssignment_1 ) ) ;
    public final void rule__ConditionalLine__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3092:1: ( ( ( rule__ConditionalLine__ContactAssignment_1 ) ) )
            // InternalRailSL.g:3093:1: ( ( rule__ConditionalLine__ContactAssignment_1 ) )
            {
            // InternalRailSL.g:3093:1: ( ( rule__ConditionalLine__ContactAssignment_1 ) )
            // InternalRailSL.g:3094:2: ( rule__ConditionalLine__ContactAssignment_1 )
            {
             before(grammarAccess.getConditionalLineAccess().getContactAssignment_1()); 
            // InternalRailSL.g:3095:2: ( rule__ConditionalLine__ContactAssignment_1 )
            // InternalRailSL.g:3095:3: rule__ConditionalLine__ContactAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__ContactAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getContactAssignment_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__1__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__2"
    // InternalRailSL.g:3103:1: rule__ConditionalLine__Group__2 : rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3 ;
    public final void rule__ConditionalLine__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3107:1: ( rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3 )
            // InternalRailSL.g:3108:2: rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3
            {
            pushFollow(FOLLOW_21);
            rule__ConditionalLine__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__2"


    // $ANTLR start "rule__ConditionalLine__Group__2__Impl"
    // InternalRailSL.g:3115:1: rule__ConditionalLine__Group__2__Impl : ( 'contact' ) ;
    public final void rule__ConditionalLine__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3119:1: ( ( 'contact' ) )
            // InternalRailSL.g:3120:1: ( 'contact' )
            {
            // InternalRailSL.g:3120:1: ( 'contact' )
            // InternalRailSL.g:3121:2: 'contact'
            {
             before(grammarAccess.getConditionalLineAccess().getContactKeyword_2()); 
            match(input,108,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getContactKeyword_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__2__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__3"
    // InternalRailSL.g:3130:1: rule__ConditionalLine__Group__3 : rule__ConditionalLine__Group__3__Impl rule__ConditionalLine__Group__4 ;
    public final void rule__ConditionalLine__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3134:1: ( rule__ConditionalLine__Group__3__Impl rule__ConditionalLine__Group__4 )
            // InternalRailSL.g:3135:2: rule__ConditionalLine__Group__3__Impl rule__ConditionalLine__Group__4
            {
            pushFollow(FOLLOW_21);
            rule__ConditionalLine__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__3"


    // $ANTLR start "rule__ConditionalLine__Group__3__Impl"
    // InternalRailSL.g:3142:1: rule__ConditionalLine__Group__3__Impl : ( ( 'of' )? ) ;
    public final void rule__ConditionalLine__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3146:1: ( ( ( 'of' )? ) )
            // InternalRailSL.g:3147:1: ( ( 'of' )? )
            {
            // InternalRailSL.g:3147:1: ( ( 'of' )? )
            // InternalRailSL.g:3148:2: ( 'of' )?
            {
             before(grammarAccess.getConditionalLineAccess().getOfKeyword_3()); 
            // InternalRailSL.g:3149:2: ( 'of' )?
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==109) ) {
                alt38=1;
            }
            switch (alt38) {
                case 1 :
                    // InternalRailSL.g:3149:3: 'of'
                    {
                    match(input,109,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getConditionalLineAccess().getOfKeyword_3()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__3__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__4"
    // InternalRailSL.g:3157:1: rule__ConditionalLine__Group__4 : rule__ConditionalLine__Group__4__Impl rule__ConditionalLine__Group__5 ;
    public final void rule__ConditionalLine__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3161:1: ( rule__ConditionalLine__Group__4__Impl rule__ConditionalLine__Group__5 )
            // InternalRailSL.g:3162:2: rule__ConditionalLine__Group__4__Impl rule__ConditionalLine__Group__5
            {
            pushFollow(FOLLOW_29);
            rule__ConditionalLine__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__4"


    // $ANTLR start "rule__ConditionalLine__Group__4__Impl"
    // InternalRailSL.g:3169:1: rule__ConditionalLine__Group__4__Impl : ( ( rule__ConditionalLine__SegmentAssignment_4 ) ) ;
    public final void rule__ConditionalLine__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3173:1: ( ( ( rule__ConditionalLine__SegmentAssignment_4 ) ) )
            // InternalRailSL.g:3174:1: ( ( rule__ConditionalLine__SegmentAssignment_4 ) )
            {
            // InternalRailSL.g:3174:1: ( ( rule__ConditionalLine__SegmentAssignment_4 ) )
            // InternalRailSL.g:3175:2: ( rule__ConditionalLine__SegmentAssignment_4 )
            {
             before(grammarAccess.getConditionalLineAccess().getSegmentAssignment_4()); 
            // InternalRailSL.g:3176:2: ( rule__ConditionalLine__SegmentAssignment_4 )
            // InternalRailSL.g:3176:3: rule__ConditionalLine__SegmentAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__SegmentAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getSegmentAssignment_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__4__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__5"
    // InternalRailSL.g:3184:1: rule__ConditionalLine__Group__5 : rule__ConditionalLine__Group__5__Impl rule__ConditionalLine__Group__6 ;
    public final void rule__ConditionalLine__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3188:1: ( rule__ConditionalLine__Group__5__Impl rule__ConditionalLine__Group__6 )
            // InternalRailSL.g:3189:2: rule__ConditionalLine__Group__5__Impl rule__ConditionalLine__Group__6
            {
            pushFollow(FOLLOW_30);
            rule__ConditionalLine__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__6();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__5"


    // $ANTLR start "rule__ConditionalLine__Group__5__Impl"
    // InternalRailSL.g:3196:1: rule__ConditionalLine__Group__5__Impl : ( 'is' ) ;
    public final void rule__ConditionalLine__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3200:1: ( ( 'is' ) )
            // InternalRailSL.g:3201:1: ( 'is' )
            {
            // InternalRailSL.g:3201:1: ( 'is' )
            // InternalRailSL.g:3202:2: 'is'
            {
             before(grammarAccess.getConditionalLineAccess().getIsKeyword_5()); 
            match(input,113,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getIsKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__5__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__6"
    // InternalRailSL.g:3211:1: rule__ConditionalLine__Group__6 : rule__ConditionalLine__Group__6__Impl rule__ConditionalLine__Group__7 ;
    public final void rule__ConditionalLine__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3215:1: ( rule__ConditionalLine__Group__6__Impl rule__ConditionalLine__Group__7 )
            // InternalRailSL.g:3216:2: rule__ConditionalLine__Group__6__Impl rule__ConditionalLine__Group__7
            {
            pushFollow(FOLLOW_31);
            rule__ConditionalLine__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__7();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__6"


    // $ANTLR start "rule__ConditionalLine__Group__6__Impl"
    // InternalRailSL.g:3223:1: rule__ConditionalLine__Group__6__Impl : ( 'reached' ) ;
    public final void rule__ConditionalLine__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3227:1: ( ( 'reached' ) )
            // InternalRailSL.g:3228:1: ( 'reached' )
            {
            // InternalRailSL.g:3228:1: ( 'reached' )
            // InternalRailSL.g:3229:2: 'reached'
            {
             before(grammarAccess.getConditionalLineAccess().getReachedKeyword_6()); 
            match(input,114,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getReachedKeyword_6()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__6__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__7"
    // InternalRailSL.g:3238:1: rule__ConditionalLine__Group__7 : rule__ConditionalLine__Group__7__Impl rule__ConditionalLine__Group__8 ;
    public final void rule__ConditionalLine__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3242:1: ( rule__ConditionalLine__Group__7__Impl rule__ConditionalLine__Group__8 )
            // InternalRailSL.g:3243:2: rule__ConditionalLine__Group__7__Impl rule__ConditionalLine__Group__8
            {
            pushFollow(FOLLOW_32);
            rule__ConditionalLine__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__8();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__7"


    // $ANTLR start "rule__ConditionalLine__Group__7__Impl"
    // InternalRailSL.g:3250:1: rule__ConditionalLine__Group__7__Impl : ( 'first' ) ;
    public final void rule__ConditionalLine__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3254:1: ( ( 'first' ) )
            // InternalRailSL.g:3255:1: ( 'first' )
            {
            // InternalRailSL.g:3255:1: ( 'first' )
            // InternalRailSL.g:3256:2: 'first'
            {
             before(grammarAccess.getConditionalLineAccess().getFirstKeyword_7()); 
            match(input,43,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getFirstKeyword_7()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__7__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__8"
    // InternalRailSL.g:3265:1: rule__ConditionalLine__Group__8 : rule__ConditionalLine__Group__8__Impl rule__ConditionalLine__Group__9 ;
    public final void rule__ConditionalLine__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3269:1: ( rule__ConditionalLine__Group__8__Impl rule__ConditionalLine__Group__9 )
            // InternalRailSL.g:3270:2: rule__ConditionalLine__Group__8__Impl rule__ConditionalLine__Group__9
            {
            pushFollow(FOLLOW_32);
            rule__ConditionalLine__Group__8__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__9();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__8"


    // $ANTLR start "rule__ConditionalLine__Group__8__Impl"
    // InternalRailSL.g:3277:1: rule__ConditionalLine__Group__8__Impl : ( ( ',' )? ) ;
    public final void rule__ConditionalLine__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3281:1: ( ( ( ',' )? ) )
            // InternalRailSL.g:3282:1: ( ( ',' )? )
            {
            // InternalRailSL.g:3282:1: ( ( ',' )? )
            // InternalRailSL.g:3283:2: ( ',' )?
            {
             before(grammarAccess.getConditionalLineAccess().getCommaKeyword_8()); 
            // InternalRailSL.g:3284:2: ( ',' )?
            int alt39=2;
            int LA39_0 = input.LA(1);

            if ( (LA39_0==16) ) {
                alt39=1;
            }
            switch (alt39) {
                case 1 :
                    // InternalRailSL.g:3284:3: ','
                    {
                    match(input,16,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getConditionalLineAccess().getCommaKeyword_8()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__8__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__9"
    // InternalRailSL.g:3292:1: rule__ConditionalLine__Group__9 : rule__ConditionalLine__Group__9__Impl rule__ConditionalLine__Group__10 ;
    public final void rule__ConditionalLine__Group__9() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3296:1: ( rule__ConditionalLine__Group__9__Impl rule__ConditionalLine__Group__10 )
            // InternalRailSL.g:3297:2: rule__ConditionalLine__Group__9__Impl rule__ConditionalLine__Group__10
            {
            pushFollow(FOLLOW_4);
            rule__ConditionalLine__Group__9__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__10();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__9"


    // $ANTLR start "rule__ConditionalLine__Group__9__Impl"
    // InternalRailSL.g:3304:1: rule__ConditionalLine__Group__9__Impl : ( 'do' ) ;
    public final void rule__ConditionalLine__Group__9__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3308:1: ( ( 'do' ) )
            // InternalRailSL.g:3309:1: ( 'do' )
            {
            // InternalRailSL.g:3309:1: ( 'do' )
            // InternalRailSL.g:3310:2: 'do'
            {
             before(grammarAccess.getConditionalLineAccess().getDoKeyword_9()); 
            match(input,115,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getDoKeyword_9()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__9__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__10"
    // InternalRailSL.g:3319:1: rule__ConditionalLine__Group__10 : rule__ConditionalLine__Group__10__Impl rule__ConditionalLine__Group__11 ;
    public final void rule__ConditionalLine__Group__10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3323:1: ( rule__ConditionalLine__Group__10__Impl rule__ConditionalLine__Group__11 )
            // InternalRailSL.g:3324:2: rule__ConditionalLine__Group__10__Impl rule__ConditionalLine__Group__11
            {
            pushFollow(FOLLOW_33);
            rule__ConditionalLine__Group__10__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__11();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__10"


    // $ANTLR start "rule__ConditionalLine__Group__10__Impl"
    // InternalRailSL.g:3331:1: rule__ConditionalLine__Group__10__Impl : ( ( ( rule__ConditionalLine__StatementsAssignment_10 ) ) ( ( rule__ConditionalLine__StatementsAssignment_10 )* ) ) ;
    public final void rule__ConditionalLine__Group__10__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3335:1: ( ( ( ( rule__ConditionalLine__StatementsAssignment_10 ) ) ( ( rule__ConditionalLine__StatementsAssignment_10 )* ) ) )
            // InternalRailSL.g:3336:1: ( ( ( rule__ConditionalLine__StatementsAssignment_10 ) ) ( ( rule__ConditionalLine__StatementsAssignment_10 )* ) )
            {
            // InternalRailSL.g:3336:1: ( ( ( rule__ConditionalLine__StatementsAssignment_10 ) ) ( ( rule__ConditionalLine__StatementsAssignment_10 )* ) )
            // InternalRailSL.g:3337:2: ( ( rule__ConditionalLine__StatementsAssignment_10 ) ) ( ( rule__ConditionalLine__StatementsAssignment_10 )* )
            {
            // InternalRailSL.g:3337:2: ( ( rule__ConditionalLine__StatementsAssignment_10 ) )
            // InternalRailSL.g:3338:3: ( rule__ConditionalLine__StatementsAssignment_10 )
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsAssignment_10()); 
            // InternalRailSL.g:3339:3: ( rule__ConditionalLine__StatementsAssignment_10 )
            // InternalRailSL.g:3339:4: rule__ConditionalLine__StatementsAssignment_10
            {
            pushFollow(FOLLOW_6);
            rule__ConditionalLine__StatementsAssignment_10();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getStatementsAssignment_10()); 

            }

            // InternalRailSL.g:3342:2: ( ( rule__ConditionalLine__StatementsAssignment_10 )* )
            // InternalRailSL.g:3343:3: ( rule__ConditionalLine__StatementsAssignment_10 )*
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsAssignment_10()); 
            // InternalRailSL.g:3344:3: ( rule__ConditionalLine__StatementsAssignment_10 )*
            loop40:
            do {
                int alt40=2;
                int LA40_0 = input.LA(1);

                if ( ((LA40_0>=12 && LA40_0<=15)||(LA40_0>=18 && LA40_0<=19)||(LA40_0>=22 && LA40_0<=25)||(LA40_0>=30 && LA40_0<=31)||(LA40_0>=39 && LA40_0<=42)||(LA40_0>=44 && LA40_0<=47)) ) {
                    alt40=1;
                }


                switch (alt40) {
            	case 1 :
            	    // InternalRailSL.g:3344:4: rule__ConditionalLine__StatementsAssignment_10
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__ConditionalLine__StatementsAssignment_10();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop40;
                }
            } while (true);

             after(grammarAccess.getConditionalLineAccess().getStatementsAssignment_10()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__10__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__11"
    // InternalRailSL.g:3353:1: rule__ConditionalLine__Group__11 : rule__ConditionalLine__Group__11__Impl rule__ConditionalLine__Group__12 ;
    public final void rule__ConditionalLine__Group__11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3357:1: ( rule__ConditionalLine__Group__11__Impl rule__ConditionalLine__Group__12 )
            // InternalRailSL.g:3358:2: rule__ConditionalLine__Group__11__Impl rule__ConditionalLine__Group__12
            {
            pushFollow(FOLLOW_7);
            rule__ConditionalLine__Group__11__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__12();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__11"


    // $ANTLR start "rule__ConditionalLine__Group__11__Impl"
    // InternalRailSL.g:3365:1: rule__ConditionalLine__Group__11__Impl : ( ( rule__ConditionalLine__EndAssignment_11 ) ) ;
    public final void rule__ConditionalLine__Group__11__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3369:1: ( ( ( rule__ConditionalLine__EndAssignment_11 ) ) )
            // InternalRailSL.g:3370:1: ( ( rule__ConditionalLine__EndAssignment_11 ) )
            {
            // InternalRailSL.g:3370:1: ( ( rule__ConditionalLine__EndAssignment_11 ) )
            // InternalRailSL.g:3371:2: ( rule__ConditionalLine__EndAssignment_11 )
            {
             before(grammarAccess.getConditionalLineAccess().getEndAssignment_11()); 
            // InternalRailSL.g:3372:2: ( rule__ConditionalLine__EndAssignment_11 )
            // InternalRailSL.g:3372:3: rule__ConditionalLine__EndAssignment_11
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__EndAssignment_11();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getEndAssignment_11()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__11__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__12"
    // InternalRailSL.g:3380:1: rule__ConditionalLine__Group__12 : rule__ConditionalLine__Group__12__Impl ;
    public final void rule__ConditionalLine__Group__12() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3384:1: ( rule__ConditionalLine__Group__12__Impl )
            // InternalRailSL.g:3385:2: rule__ConditionalLine__Group__12__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__12__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__12"


    // $ANTLR start "rule__ConditionalLine__Group__12__Impl"
    // InternalRailSL.g:3391:1: rule__ConditionalLine__Group__12__Impl : ( '.' ) ;
    public final void rule__ConditionalLine__Group__12__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3395:1: ( ( '.' ) )
            // InternalRailSL.g:3396:1: ( '.' )
            {
            // InternalRailSL.g:3396:1: ( '.' )
            // InternalRailSL.g:3397:2: '.'
            {
             before(grammarAccess.getConditionalLineAccess().getFullStopKeyword_12()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getFullStopKeyword_12()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__Group__12__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__0"
    // InternalRailSL.g:3407:1: rule__ParallelStatement__Group__0 : rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1 ;
    public final void rule__ParallelStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3411:1: ( rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1 )
            // InternalRailSL.g:3412:2: rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1
            {
            pushFollow(FOLLOW_3);
            rule__ParallelStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__1();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__0"


    // $ANTLR start "rule__ParallelStatement__Group__0__Impl"
    // InternalRailSL.g:3419:1: rule__ParallelStatement__Group__0__Impl : ( ( rule__ParallelStatement__Alternatives_0 ) ) ;
    public final void rule__ParallelStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3423:1: ( ( ( rule__ParallelStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:3424:1: ( ( rule__ParallelStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:3424:1: ( ( rule__ParallelStatement__Alternatives_0 ) )
            // InternalRailSL.g:3425:2: ( rule__ParallelStatement__Alternatives_0 )
            {
             before(grammarAccess.getParallelStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:3426:2: ( rule__ParallelStatement__Alternatives_0 )
            // InternalRailSL.g:3426:3: rule__ParallelStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getAlternatives_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__0__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__1"
    // InternalRailSL.g:3434:1: rule__ParallelStatement__Group__1 : rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2 ;
    public final void rule__ParallelStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3438:1: ( rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2 )
            // InternalRailSL.g:3439:2: rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2
            {
            pushFollow(FOLLOW_4);
            rule__ParallelStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__2();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__1"


    // $ANTLR start "rule__ParallelStatement__Group__1__Impl"
    // InternalRailSL.g:3446:1: rule__ParallelStatement__Group__1__Impl : ( ':' ) ;
    public final void rule__ParallelStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3450:1: ( ( ':' ) )
            // InternalRailSL.g:3451:1: ( ':' )
            {
            // InternalRailSL.g:3451:1: ( ':' )
            // InternalRailSL.g:3452:2: ':'
            {
             before(grammarAccess.getParallelStatementAccess().getColonKeyword_1()); 
            match(input,102,FOLLOW_2); 
             after(grammarAccess.getParallelStatementAccess().getColonKeyword_1()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__1__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__2"
    // InternalRailSL.g:3461:1: rule__ParallelStatement__Group__2 : rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3 ;
    public final void rule__ParallelStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3465:1: ( rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3 )
            // InternalRailSL.g:3466:2: rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3
            {
            pushFollow(FOLLOW_4);
            rule__ParallelStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__3();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__2"


    // $ANTLR start "rule__ParallelStatement__Group__2__Impl"
    // InternalRailSL.g:3473:1: rule__ParallelStatement__Group__2__Impl : ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ;
    public final void rule__ParallelStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3477:1: ( ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) )
            // InternalRailSL.g:3478:1: ( ( rule__ParallelStatement__BlocksAssignment_2 ) )
            {
            // InternalRailSL.g:3478:1: ( ( rule__ParallelStatement__BlocksAssignment_2 ) )
            // InternalRailSL.g:3479:2: ( rule__ParallelStatement__BlocksAssignment_2 )
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 
            // InternalRailSL.g:3480:2: ( rule__ParallelStatement__BlocksAssignment_2 )
            // InternalRailSL.g:3480:3: rule__ParallelStatement__BlocksAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__BlocksAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__2__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__3"
    // InternalRailSL.g:3488:1: rule__ParallelStatement__Group__3 : rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4 ;
    public final void rule__ParallelStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3492:1: ( rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4 )
            // InternalRailSL.g:3493:2: rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4
            {
            pushFollow(FOLLOW_34);
            rule__ParallelStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__4();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__3"


    // $ANTLR start "rule__ParallelStatement__Group__3__Impl"
    // InternalRailSL.g:3500:1: rule__ParallelStatement__Group__3__Impl : ( ( ( rule__ParallelStatement__BlocksAssignment_3 ) ) ( ( rule__ParallelStatement__BlocksAssignment_3 )* ) ) ;
    public final void rule__ParallelStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3504:1: ( ( ( ( rule__ParallelStatement__BlocksAssignment_3 ) ) ( ( rule__ParallelStatement__BlocksAssignment_3 )* ) ) )
            // InternalRailSL.g:3505:1: ( ( ( rule__ParallelStatement__BlocksAssignment_3 ) ) ( ( rule__ParallelStatement__BlocksAssignment_3 )* ) )
            {
            // InternalRailSL.g:3505:1: ( ( ( rule__ParallelStatement__BlocksAssignment_3 ) ) ( ( rule__ParallelStatement__BlocksAssignment_3 )* ) )
            // InternalRailSL.g:3506:2: ( ( rule__ParallelStatement__BlocksAssignment_3 ) ) ( ( rule__ParallelStatement__BlocksAssignment_3 )* )
            {
            // InternalRailSL.g:3506:2: ( ( rule__ParallelStatement__BlocksAssignment_3 ) )
            // InternalRailSL.g:3507:3: ( rule__ParallelStatement__BlocksAssignment_3 )
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksAssignment_3()); 
            // InternalRailSL.g:3508:3: ( rule__ParallelStatement__BlocksAssignment_3 )
            // InternalRailSL.g:3508:4: rule__ParallelStatement__BlocksAssignment_3
            {
            pushFollow(FOLLOW_6);
            rule__ParallelStatement__BlocksAssignment_3();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getBlocksAssignment_3()); 

            }

            // InternalRailSL.g:3511:2: ( ( rule__ParallelStatement__BlocksAssignment_3 )* )
            // InternalRailSL.g:3512:3: ( rule__ParallelStatement__BlocksAssignment_3 )*
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksAssignment_3()); 
            // InternalRailSL.g:3513:3: ( rule__ParallelStatement__BlocksAssignment_3 )*
            loop41:
            do {
                int alt41=2;
                int LA41_0 = input.LA(1);

                if ( ((LA41_0>=12 && LA41_0<=13)) ) {
                    alt41=1;
                }


                switch (alt41) {
            	case 1 :
            	    // InternalRailSL.g:3513:4: rule__ParallelStatement__BlocksAssignment_3
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__ParallelStatement__BlocksAssignment_3();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop41;
                }
            } while (true);

             after(grammarAccess.getParallelStatementAccess().getBlocksAssignment_3()); 

            }


            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__3__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__4"
    // InternalRailSL.g:3522:1: rule__ParallelStatement__Group__4 : rule__ParallelStatement__Group__4__Impl rule__ParallelStatement__Group__5 ;
    public final void rule__ParallelStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3526:1: ( rule__ParallelStatement__Group__4__Impl rule__ParallelStatement__Group__5 )
            // InternalRailSL.g:3527:2: rule__ParallelStatement__Group__4__Impl rule__ParallelStatement__Group__5
            {
            pushFollow(FOLLOW_7);
            rule__ParallelStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__5();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__4"


    // $ANTLR start "rule__ParallelStatement__Group__4__Impl"
    // InternalRailSL.g:3534:1: rule__ParallelStatement__Group__4__Impl : ( ( rule__ParallelStatement__Alternatives_4 ) ) ;
    public final void rule__ParallelStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3538:1: ( ( ( rule__ParallelStatement__Alternatives_4 ) ) )
            // InternalRailSL.g:3539:1: ( ( rule__ParallelStatement__Alternatives_4 ) )
            {
            // InternalRailSL.g:3539:1: ( ( rule__ParallelStatement__Alternatives_4 ) )
            // InternalRailSL.g:3540:2: ( rule__ParallelStatement__Alternatives_4 )
            {
             before(grammarAccess.getParallelStatementAccess().getAlternatives_4()); 
            // InternalRailSL.g:3541:2: ( rule__ParallelStatement__Alternatives_4 )
            // InternalRailSL.g:3541:3: rule__ParallelStatement__Alternatives_4
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Alternatives_4();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getAlternatives_4()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__4__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__5"
    // InternalRailSL.g:3549:1: rule__ParallelStatement__Group__5 : rule__ParallelStatement__Group__5__Impl ;
    public final void rule__ParallelStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3553:1: ( rule__ParallelStatement__Group__5__Impl )
            // InternalRailSL.g:3554:2: rule__ParallelStatement__Group__5__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__5__Impl();

            state._fsp--;


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__5"


    // $ANTLR start "rule__ParallelStatement__Group__5__Impl"
    // InternalRailSL.g:3560:1: rule__ParallelStatement__Group__5__Impl : ( '.' ) ;
    public final void rule__ParallelStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3564:1: ( ( '.' ) )
            // InternalRailSL.g:3565:1: ( '.' )
            {
            // InternalRailSL.g:3565:1: ( '.' )
            // InternalRailSL.g:3566:2: '.'
            {
             before(grammarAccess.getParallelStatementAccess().getFullStopKeyword_5()); 
            match(input,103,FOLLOW_2); 
             after(grammarAccess.getParallelStatementAccess().getFullStopKeyword_5()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__Group__5__Impl"


    // $ANTLR start "rule__RailProgram__BlockAssignment"
    // InternalRailSL.g:3576:1: rule__RailProgram__BlockAssignment : ( ruleBlock ) ;
    public final void rule__RailProgram__BlockAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3580:1: ( ( ruleBlock ) )
            // InternalRailSL.g:3581:2: ( ruleBlock )
            {
            // InternalRailSL.g:3581:2: ( ruleBlock )
            // InternalRailSL.g:3582:3: ruleBlock
            {
             before(grammarAccess.getRailProgramAccess().getBlockBlockParserRuleCall_0()); 
            pushFollow(FOLLOW_2);
            ruleBlock();

            state._fsp--;

             after(grammarAccess.getRailProgramAccess().getBlockBlockParserRuleCall_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__RailProgram__BlockAssignment"


    // $ANTLR start "rule__Block__StatementsAssignment_2"
    // InternalRailSL.g:3591:1: rule__Block__StatementsAssignment_2 : ( ruleStatement ) ;
    public final void rule__Block__StatementsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3595:1: ( ( ruleStatement ) )
            // InternalRailSL.g:3596:2: ( ruleStatement )
            {
            // InternalRailSL.g:3596:2: ( ruleStatement )
            // InternalRailSL.g:3597:3: ruleStatement
            {
             before(grammarAccess.getBlockAccess().getStatementsStatementParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getBlockAccess().getStatementsStatementParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__StatementsAssignment_2"


    // $ANTLR start "rule__Block__EndAssignment_3"
    // InternalRailSL.g:3606:1: rule__Block__EndAssignment_3 : ( ruleBlockEnd ) ;
    public final void rule__Block__EndAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3610:1: ( ( ruleBlockEnd ) )
            // InternalRailSL.g:3611:2: ( ruleBlockEnd )
            {
            // InternalRailSL.g:3611:2: ( ruleBlockEnd )
            // InternalRailSL.g:3612:3: ruleBlockEnd
            {
             before(grammarAccess.getBlockAccess().getEndBlockEndEnumRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleBlockEnd();

            state._fsp--;

             after(grammarAccess.getBlockAccess().getEndBlockEndEnumRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__Block__EndAssignment_3"


    // $ANTLR start "rule__TrackStatement__SegmentsAssignment_2"
    // InternalRailSL.g:3621:1: rule__TrackStatement__SegmentsAssignment_2 : ( ruleRailSegment ) ;
    public final void rule__TrackStatement__SegmentsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3625:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:3626:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:3626:2: ( ruleRailSegment )
            // InternalRailSL.g:3627:3: ruleRailSegment
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__SegmentsAssignment_2"


    // $ANTLR start "rule__TrackStatement__SegmentsAssignment_3_1"
    // InternalRailSL.g:3636:1: rule__TrackStatement__SegmentsAssignment_3_1 : ( ruleRailSegment ) ;
    public final void rule__TrackStatement__SegmentsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3640:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:3641:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:3641:2: ( ruleRailSegment )
            // InternalRailSL.g:3642:3: ruleRailSegment
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getTrackStatementAccess().getSegmentsRailSegmentEnumRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__SegmentsAssignment_3_1"


    // $ANTLR start "rule__TrackStatement__SpeedAssignment_5_0"
    // InternalRailSL.g:3651:1: rule__TrackStatement__SpeedAssignment_5_0 : ( ruleTrackSpeedStop ) ;
    public final void rule__TrackStatement__SpeedAssignment_5_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3655:1: ( ( ruleTrackSpeedStop ) )
            // InternalRailSL.g:3656:2: ( ruleTrackSpeedStop )
            {
            // InternalRailSL.g:3656:2: ( ruleTrackSpeedStop )
            // InternalRailSL.g:3657:3: ruleTrackSpeedStop
            {
             before(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0()); 
            pushFollow(FOLLOW_2);
            ruleTrackSpeedStop();

            state._fsp--;

             after(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__SpeedAssignment_5_0"


    // $ANTLR start "rule__TrackStatement__SpeedAssignment_5_1_0"
    // InternalRailSL.g:3666:1: rule__TrackStatement__SpeedAssignment_5_1_0 : ( ruleTrackSpeedDrive ) ;
    public final void rule__TrackStatement__SpeedAssignment_5_1_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3670:1: ( ( ruleTrackSpeedDrive ) )
            // InternalRailSL.g:3671:2: ( ruleTrackSpeedDrive )
            {
            // InternalRailSL.g:3671:2: ( ruleTrackSpeedDrive )
            // InternalRailSL.g:3672:3: ruleTrackSpeedDrive
            {
             before(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0()); 
            pushFollow(FOLLOW_2);
            ruleTrackSpeedDrive();

            state._fsp--;

             after(grammarAccess.getTrackStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__SpeedAssignment_5_1_0"


    // $ANTLR start "rule__TrackStatement__ReverseAssignment_5_1_1"
    // InternalRailSL.g:3681:1: rule__TrackStatement__ReverseAssignment_5_1_1 : ( ( 'reverse' ) ) ;
    public final void rule__TrackStatement__ReverseAssignment_5_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3685:1: ( ( ( 'reverse' ) ) )
            // InternalRailSL.g:3686:2: ( ( 'reverse' ) )
            {
            // InternalRailSL.g:3686:2: ( ( 'reverse' ) )
            // InternalRailSL.g:3687:3: ( 'reverse' )
            {
             before(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            // InternalRailSL.g:3688:3: ( 'reverse' )
            // InternalRailSL.g:3689:4: 'reverse'
            {
             before(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            match(input,116,FOLLOW_2); 
             after(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 

            }

             after(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TrackStatement__ReverseAssignment_5_1_1"


    // $ANTLR start "rule__PointStatement__PointsAssignment_2"
    // InternalRailSL.g:3700:1: rule__PointStatement__PointsAssignment_2 : ( RULE_INT ) ;
    public final void rule__PointStatement__PointsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3704:1: ( ( RULE_INT ) )
            // InternalRailSL.g:3705:2: ( RULE_INT )
            {
            // InternalRailSL.g:3705:2: ( RULE_INT )
            // InternalRailSL.g:3706:3: RULE_INT
            {
             before(grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__PointsAssignment_2"


    // $ANTLR start "rule__PointStatement__PointsAssignment_3_1"
    // InternalRailSL.g:3715:1: rule__PointStatement__PointsAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__PointStatement__PointsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3719:1: ( ( RULE_INT ) )
            // InternalRailSL.g:3720:2: ( RULE_INT )
            {
            // InternalRailSL.g:3720:2: ( RULE_INT )
            // InternalRailSL.g:3721:3: RULE_INT
            {
             before(grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_3_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getPointStatementAccess().getPointsINTTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__PointsAssignment_3_1"


    // $ANTLR start "rule__PointStatement__OrientationAssignment_5"
    // InternalRailSL.g:3730:1: rule__PointStatement__OrientationAssignment_5 : ( rulePointOrientation ) ;
    public final void rule__PointStatement__OrientationAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3734:1: ( ( rulePointOrientation ) )
            // InternalRailSL.g:3735:2: ( rulePointOrientation )
            {
            // InternalRailSL.g:3735:2: ( rulePointOrientation )
            // InternalRailSL.g:3736:3: rulePointOrientation
            {
             before(grammarAccess.getPointStatementAccess().getOrientationPointOrientationEnumRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            rulePointOrientation();

            state._fsp--;

             after(grammarAccess.getPointStatementAccess().getOrientationPointOrientationEnumRuleCall_5_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__PointStatement__OrientationAssignment_5"


    // $ANTLR start "rule__TimeWaitStatement__TimeAssignment_2"
    // InternalRailSL.g:3745:1: rule__TimeWaitStatement__TimeAssignment_2 : ( RULE_INT ) ;
    public final void rule__TimeWaitStatement__TimeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3749:1: ( ( RULE_INT ) )
            // InternalRailSL.g:3750:2: ( RULE_INT )
            {
            // InternalRailSL.g:3750:2: ( RULE_INT )
            // InternalRailSL.g:3751:3: RULE_INT
            {
             before(grammarAccess.getTimeWaitStatementAccess().getTimeINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getTimeWaitStatementAccess().getTimeINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__TimeWaitStatement__TimeAssignment_2"


    // $ANTLR start "rule__ContactWaitStatement__EventAssignment_0"
    // InternalRailSL.g:3760:1: rule__ContactWaitStatement__EventAssignment_0 : ( ruleContactEvent ) ;
    public final void rule__ContactWaitStatement__EventAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3764:1: ( ( ruleContactEvent ) )
            // InternalRailSL.g:3765:2: ( ruleContactEvent )
            {
            // InternalRailSL.g:3765:2: ( ruleContactEvent )
            // InternalRailSL.g:3766:3: ruleContactEvent
            {
             before(grammarAccess.getContactWaitStatementAccess().getEventContactEventEnumRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleContactEvent();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getEventContactEventEnumRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__EventAssignment_0"


    // $ANTLR start "rule__ContactWaitStatement__ContactAssignment_1"
    // InternalRailSL.g:3775:1: rule__ContactWaitStatement__ContactAssignment_1 : ( ruleContactPosition ) ;
    public final void rule__ContactWaitStatement__ContactAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3779:1: ( ( ruleContactPosition ) )
            // InternalRailSL.g:3780:2: ( ruleContactPosition )
            {
            // InternalRailSL.g:3780:2: ( ruleContactPosition )
            // InternalRailSL.g:3781:3: ruleContactPosition
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactContactPositionEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleContactPosition();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getContactContactPositionEnumRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__ContactAssignment_1"


    // $ANTLR start "rule__ContactWaitStatement__SegmentAssignment_4"
    // InternalRailSL.g:3790:1: rule__ContactWaitStatement__SegmentAssignment_4 : ( ruleRailSegment ) ;
    public final void rule__ContactWaitStatement__SegmentAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3794:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:3795:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:3795:2: ( ruleRailSegment )
            // InternalRailSL.g:3796:3: ruleRailSegment
            {
             before(grammarAccess.getContactWaitStatementAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ContactWaitStatement__SegmentAssignment_4"


    // $ANTLR start "rule__CrossingStatement__ModeAssignment_0"
    // InternalRailSL.g:3805:1: rule__CrossingStatement__ModeAssignment_0 : ( ruleCrossingMode ) ;
    public final void rule__CrossingStatement__ModeAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3809:1: ( ( ruleCrossingMode ) )
            // InternalRailSL.g:3810:2: ( ruleCrossingMode )
            {
            // InternalRailSL.g:3810:2: ( ruleCrossingMode )
            // InternalRailSL.g:3811:3: ruleCrossingMode
            {
             before(grammarAccess.getCrossingStatementAccess().getModeCrossingModeEnumRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleCrossingMode();

            state._fsp--;

             after(grammarAccess.getCrossingStatementAccess().getModeCrossingModeEnumRuleCall_0_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__CrossingStatement__ModeAssignment_0"


    // $ANTLR start "rule__LightStatement__LightsAssignment_2"
    // InternalRailSL.g:3820:1: rule__LightStatement__LightsAssignment_2 : ( RULE_INT ) ;
    public final void rule__LightStatement__LightsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3824:1: ( ( RULE_INT ) )
            // InternalRailSL.g:3825:2: ( RULE_INT )
            {
            // InternalRailSL.g:3825:2: ( RULE_INT )
            // InternalRailSL.g:3826:3: RULE_INT
            {
             before(grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_2_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__LightsAssignment_2"


    // $ANTLR start "rule__LightStatement__LightsAssignment_3_1"
    // InternalRailSL.g:3835:1: rule__LightStatement__LightsAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__LightStatement__LightsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3839:1: ( ( RULE_INT ) )
            // InternalRailSL.g:3840:2: ( RULE_INT )
            {
            // InternalRailSL.g:3840:2: ( RULE_INT )
            // InternalRailSL.g:3841:3: RULE_INT
            {
             before(grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_3_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getLightStatementAccess().getLightsINTTerminalRuleCall_3_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__LightsAssignment_3_1"


    // $ANTLR start "rule__LightStatement__StateAssignment_4"
    // InternalRailSL.g:3850:1: rule__LightStatement__StateAssignment_4 : ( ruleLightMode ) ;
    public final void rule__LightStatement__StateAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3854:1: ( ( ruleLightMode ) )
            // InternalRailSL.g:3855:2: ( ruleLightMode )
            {
            // InternalRailSL.g:3855:2: ( ruleLightMode )
            // InternalRailSL.g:3856:3: ruleLightMode
            {
             before(grammarAccess.getLightStatementAccess().getStateLightModeEnumRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleLightMode();

            state._fsp--;

             after(grammarAccess.getLightStatementAccess().getStateLightModeEnumRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__LightStatement__StateAssignment_4"


    // $ANTLR start "rule__ConditionalStatement__LinesAssignment_2"
    // InternalRailSL.g:3865:1: rule__ConditionalStatement__LinesAssignment_2 : ( ruleConditionalLine ) ;
    public final void rule__ConditionalStatement__LinesAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3869:1: ( ( ruleConditionalLine ) )
            // InternalRailSL.g:3870:2: ( ruleConditionalLine )
            {
            // InternalRailSL.g:3870:2: ( ruleConditionalLine )
            // InternalRailSL.g:3871:3: ruleConditionalLine
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesConditionalLineParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleConditionalLine();

            state._fsp--;

             after(grammarAccess.getConditionalStatementAccess().getLinesConditionalLineParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__LinesAssignment_2"


    // $ANTLR start "rule__ConditionalStatement__LinesAssignment_3"
    // InternalRailSL.g:3880:1: rule__ConditionalStatement__LinesAssignment_3 : ( ruleConditionalLine ) ;
    public final void rule__ConditionalStatement__LinesAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3884:1: ( ( ruleConditionalLine ) )
            // InternalRailSL.g:3885:2: ( ruleConditionalLine )
            {
            // InternalRailSL.g:3885:2: ( ruleConditionalLine )
            // InternalRailSL.g:3886:3: ruleConditionalLine
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesConditionalLineParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleConditionalLine();

            state._fsp--;

             after(grammarAccess.getConditionalStatementAccess().getLinesConditionalLineParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalStatement__LinesAssignment_3"


    // $ANTLR start "rule__ConditionalLine__ContactAssignment_1"
    // InternalRailSL.g:3895:1: rule__ConditionalLine__ContactAssignment_1 : ( ruleContactPosition ) ;
    public final void rule__ConditionalLine__ContactAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3899:1: ( ( ruleContactPosition ) )
            // InternalRailSL.g:3900:2: ( ruleContactPosition )
            {
            // InternalRailSL.g:3900:2: ( ruleContactPosition )
            // InternalRailSL.g:3901:3: ruleContactPosition
            {
             before(grammarAccess.getConditionalLineAccess().getContactContactPositionEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleContactPosition();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getContactContactPositionEnumRuleCall_1_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__ContactAssignment_1"


    // $ANTLR start "rule__ConditionalLine__SegmentAssignment_4"
    // InternalRailSL.g:3910:1: rule__ConditionalLine__SegmentAssignment_4 : ( ruleRailSegment ) ;
    public final void rule__ConditionalLine__SegmentAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3914:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:3915:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:3915:2: ( ruleRailSegment )
            // InternalRailSL.g:3916:3: ruleRailSegment
            {
             before(grammarAccess.getConditionalLineAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__SegmentAssignment_4"


    // $ANTLR start "rule__ConditionalLine__StatementsAssignment_10"
    // InternalRailSL.g:3925:1: rule__ConditionalLine__StatementsAssignment_10 : ( ruleStatement ) ;
    public final void rule__ConditionalLine__StatementsAssignment_10() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3929:1: ( ( ruleStatement ) )
            // InternalRailSL.g:3930:2: ( ruleStatement )
            {
            // InternalRailSL.g:3930:2: ( ruleStatement )
            // InternalRailSL.g:3931:3: ruleStatement
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsStatementParserRuleCall_10_0()); 
            pushFollow(FOLLOW_2);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getStatementsStatementParserRuleCall_10_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__StatementsAssignment_10"


    // $ANTLR start "rule__ConditionalLine__EndAssignment_11"
    // InternalRailSL.g:3940:1: rule__ConditionalLine__EndAssignment_11 : ( ruleConditionalEnd ) ;
    public final void rule__ConditionalLine__EndAssignment_11() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3944:1: ( ( ruleConditionalEnd ) )
            // InternalRailSL.g:3945:2: ( ruleConditionalEnd )
            {
            // InternalRailSL.g:3945:2: ( ruleConditionalEnd )
            // InternalRailSL.g:3946:3: ruleConditionalEnd
            {
             before(grammarAccess.getConditionalLineAccess().getEndConditionalEndEnumRuleCall_11_0()); 
            pushFollow(FOLLOW_2);
            ruleConditionalEnd();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getEndConditionalEndEnumRuleCall_11_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ConditionalLine__EndAssignment_11"


    // $ANTLR start "rule__ParallelStatement__BlocksAssignment_2"
    // InternalRailSL.g:3955:1: rule__ParallelStatement__BlocksAssignment_2 : ( ruleBlock ) ;
    public final void rule__ParallelStatement__BlocksAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3959:1: ( ( ruleBlock ) )
            // InternalRailSL.g:3960:2: ( ruleBlock )
            {
            // InternalRailSL.g:3960:2: ( ruleBlock )
            // InternalRailSL.g:3961:3: ruleBlock
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksBlockParserRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleBlock();

            state._fsp--;

             after(grammarAccess.getParallelStatementAccess().getBlocksBlockParserRuleCall_2_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__BlocksAssignment_2"


    // $ANTLR start "rule__ParallelStatement__BlocksAssignment_3"
    // InternalRailSL.g:3970:1: rule__ParallelStatement__BlocksAssignment_3 : ( ruleBlock ) ;
    public final void rule__ParallelStatement__BlocksAssignment_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3974:1: ( ( ruleBlock ) )
            // InternalRailSL.g:3975:2: ( ruleBlock )
            {
            // InternalRailSL.g:3975:2: ( ruleBlock )
            // InternalRailSL.g:3976:3: ruleBlock
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksBlockParserRuleCall_3_0()); 
            pushFollow(FOLLOW_2);
            ruleBlock();

            state._fsp--;

             after(grammarAccess.getParallelStatementAccess().getBlocksBlockParserRuleCall_3_0()); 

            }


            }

        }
        catch (RecognitionException re) {
            reportError(re);
            recover(input,re);
        }
        finally {

            	restoreStackSize(stackSize);

        }
        return ;
    }
    // $ANTLR end "rule__ParallelStatement__BlocksAssignment_3"

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000000L,0x0000004000000000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x0000F780C3CCF000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x0000000C0C000000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x0000F780C3CCF002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000000L,0x0000008000000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000000L,0x0000010000000000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0xFFC0000000000000L,0x0000003FFFFFFFFFL});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x0000000000030000L,0x0000020000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x0000000000030002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000003000000800L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000000000L,0x0010000000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000000000L,0x0000040000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000004002000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000000010L,0x0000080000000000L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000000300000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000080000200000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000000000L,0x0000100000000000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0xFFC0000000000000L,0x0000203FFFFFFFFFL});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000000000000000L,0x0000400000000000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000000000L,0x0000800000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0x0003000000030000L});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000030000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x000000000C000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000030000002L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000000000000L,0x0001000000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x0000000000000000L,0x0002000000000000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000000000000L,0x0004000000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x0000080000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x0000000000010000L,0x0008000000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x003C000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x0000000300000000L});

}