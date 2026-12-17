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
        "<invalid>", "<EOR>", "<DOWN>", "<UP>", "RULE_INT", "RULE_ID", "RULE_STRING", "RULE_ML_COMMENT", "RULE_SL_COMMENT", "RULE_WS", "RULE_ANY_OTHER", "'stop'", "'Start'", "'start'", "'End'", "'end'", "'Set'", "'set'", "','", "'and'", "'Wait'", "'wait'", "'seconds'", "'second'", "'Turn'", "'turn'", "'Until'", "'until'", "'Parallel'", "'parallel'", "'Join'", "'join'", "'fast'", "'slow'", "'straight'", "'branch'", "'reached'", "'passed'", "'first'", "'Open'", "'open'", "'Close'", "'close'", "'mute'", "'Mute'", "'unmute'", "'Unmute'", "'on'", "'off'", "'Done'", "'done'", "'Continue'", "'continue'", "'KH'", "'KH_LN'", "'OC'", "'OC_LN'", "'IC'", "'IC_LN'", "'OI'", "'IO'", "'KH_ST_0'", "'KH_ST_1'", "'KH_ST_2'", "'KH_ST_3'", "'KH_ST_4'", "'KH_ST_5'", "'KH_ST_6'", "'KH_LN_0'", "'KH_LN_1'", "'KH_LN_2'", "'KH_LN_3'", "'KH_LN_4'", "'KH_LN_5'", "'KH_LN_6'", "'KH_LN_7'", "'KH_LN_8'", "'KIO_LN_0'", "'KIO_LN_1'", "'OC_ST_0'", "'OC_ST_1'", "'OC_ST_2'", "'OC_ST_3'", "'OC_ST_4'", "'OC_LN_0'", "'OC_LN_1'", "'OC_LN_2'", "'OC_LN_3'", "'OC_LN_4'", "'OC_LN_5'", "'OC_JCT_0'", "'IC_JCT_0'", "'IC_LN_0'", "'IC_LN_1'", "'IC_LN_2'", "'IC_LN_3'", "'IC_LN_4'", "'IC_LN_5'", "'IC_ST_0'", "'IC_ST_1'", "'IC_ST_2'", "'IC_ST_3'", "'IC_ST_4'", "'IO_LN_0'", "'IO_LN_1'", "'IO_LN_2'", "'OI_LN_0'", "'OI_LN_1'", "'OI_LN_2'", "':'", "'.'", "'line'", "'to'", "'track'", "'point'", "'for'", "'contact'", "'of'", "'is'", "'crossing'", "'light'", "'bell'", "'reverse'"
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


    // $ANTLR start "entryRuleBlockEnd"
    // InternalRailSL.g:103:1: entryRuleBlockEnd : ruleBlockEnd EOF ;
    public final void entryRuleBlockEnd() throws RecognitionException {
        try {
            // InternalRailSL.g:104:1: ( ruleBlockEnd EOF )
            // InternalRailSL.g:105:1: ruleBlockEnd EOF
            {
             before(grammarAccess.getBlockEndRule()); 
            pushFollow(FOLLOW_1);
            ruleBlockEnd();

            state._fsp--;

             after(grammarAccess.getBlockEndRule()); 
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
    // $ANTLR end "entryRuleBlockEnd"


    // $ANTLR start "ruleBlockEnd"
    // InternalRailSL.g:112:1: ruleBlockEnd : ( ( rule__BlockEnd__Alternatives ) ) ;
    public final void ruleBlockEnd() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:116:2: ( ( ( rule__BlockEnd__Alternatives ) ) )
            // InternalRailSL.g:117:2: ( ( rule__BlockEnd__Alternatives ) )
            {
            // InternalRailSL.g:117:2: ( ( rule__BlockEnd__Alternatives ) )
            // InternalRailSL.g:118:3: ( rule__BlockEnd__Alternatives )
            {
             before(grammarAccess.getBlockEndAccess().getAlternatives()); 
            // InternalRailSL.g:119:3: ( rule__BlockEnd__Alternatives )
            // InternalRailSL.g:119:4: rule__BlockEnd__Alternatives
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


    // $ANTLR start "entryRuleStatement"
    // InternalRailSL.g:128:1: entryRuleStatement : ruleStatement EOF ;
    public final void entryRuleStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:129:1: ( ruleStatement EOF )
            // InternalRailSL.g:130:1: ruleStatement EOF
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
    // InternalRailSL.g:137:1: ruleStatement : ( ( rule__Statement__Alternatives ) ) ;
    public final void ruleStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:141:2: ( ( ( rule__Statement__Alternatives ) ) )
            // InternalRailSL.g:142:2: ( ( rule__Statement__Alternatives ) )
            {
            // InternalRailSL.g:142:2: ( ( rule__Statement__Alternatives ) )
            // InternalRailSL.g:143:3: ( rule__Statement__Alternatives )
            {
             before(grammarAccess.getStatementAccess().getAlternatives()); 
            // InternalRailSL.g:144:3: ( rule__Statement__Alternatives )
            // InternalRailSL.g:144:4: rule__Statement__Alternatives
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
    // InternalRailSL.g:153:1: entryRuleSetStatement : ruleSetStatement EOF ;
    public final void entryRuleSetStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:154:1: ( ruleSetStatement EOF )
            // InternalRailSL.g:155:1: ruleSetStatement EOF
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
    // InternalRailSL.g:162:1: ruleSetStatement : ( ( rule__SetStatement__Alternatives ) ) ;
    public final void ruleSetStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:166:2: ( ( ( rule__SetStatement__Alternatives ) ) )
            // InternalRailSL.g:167:2: ( ( rule__SetStatement__Alternatives ) )
            {
            // InternalRailSL.g:167:2: ( ( rule__SetStatement__Alternatives ) )
            // InternalRailSL.g:168:3: ( rule__SetStatement__Alternatives )
            {
             before(grammarAccess.getSetStatementAccess().getAlternatives()); 
            // InternalRailSL.g:169:3: ( rule__SetStatement__Alternatives )
            // InternalRailSL.g:169:4: rule__SetStatement__Alternatives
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


    // $ANTLR start "entryRuleLineStatement"
    // InternalRailSL.g:178:1: entryRuleLineStatement : ruleLineStatement EOF ;
    public final void entryRuleLineStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:179:1: ( ruleLineStatement EOF )
            // InternalRailSL.g:180:1: ruleLineStatement EOF
            {
             before(grammarAccess.getLineStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleLineStatement();

            state._fsp--;

             after(grammarAccess.getLineStatementRule()); 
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
    // $ANTLR end "entryRuleLineStatement"


    // $ANTLR start "ruleLineStatement"
    // InternalRailSL.g:187:1: ruleLineStatement : ( ( rule__LineStatement__Group__0 ) ) ;
    public final void ruleLineStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:191:2: ( ( ( rule__LineStatement__Group__0 ) ) )
            // InternalRailSL.g:192:2: ( ( rule__LineStatement__Group__0 ) )
            {
            // InternalRailSL.g:192:2: ( ( rule__LineStatement__Group__0 ) )
            // InternalRailSL.g:193:3: ( rule__LineStatement__Group__0 )
            {
             before(grammarAccess.getLineStatementAccess().getGroup()); 
            // InternalRailSL.g:194:3: ( rule__LineStatement__Group__0 )
            // InternalRailSL.g:194:4: rule__LineStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getGroup()); 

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
    // $ANTLR end "ruleLineStatement"


    // $ANTLR start "entryRuleTrackStatement"
    // InternalRailSL.g:203:1: entryRuleTrackStatement : ruleTrackStatement EOF ;
    public final void entryRuleTrackStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:204:1: ( ruleTrackStatement EOF )
            // InternalRailSL.g:205:1: ruleTrackStatement EOF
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
    // InternalRailSL.g:212:1: ruleTrackStatement : ( ( rule__TrackStatement__Group__0 ) ) ;
    public final void ruleTrackStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:216:2: ( ( ( rule__TrackStatement__Group__0 ) ) )
            // InternalRailSL.g:217:2: ( ( rule__TrackStatement__Group__0 ) )
            {
            // InternalRailSL.g:217:2: ( ( rule__TrackStatement__Group__0 ) )
            // InternalRailSL.g:218:3: ( rule__TrackStatement__Group__0 )
            {
             before(grammarAccess.getTrackStatementAccess().getGroup()); 
            // InternalRailSL.g:219:3: ( rule__TrackStatement__Group__0 )
            // InternalRailSL.g:219:4: rule__TrackStatement__Group__0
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
    // InternalRailSL.g:228:1: entryRulePointStatement : rulePointStatement EOF ;
    public final void entryRulePointStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:229:1: ( rulePointStatement EOF )
            // InternalRailSL.g:230:1: rulePointStatement EOF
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
    // InternalRailSL.g:237:1: rulePointStatement : ( ( rule__PointStatement__Group__0 ) ) ;
    public final void rulePointStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:241:2: ( ( ( rule__PointStatement__Group__0 ) ) )
            // InternalRailSL.g:242:2: ( ( rule__PointStatement__Group__0 ) )
            {
            // InternalRailSL.g:242:2: ( ( rule__PointStatement__Group__0 ) )
            // InternalRailSL.g:243:3: ( rule__PointStatement__Group__0 )
            {
             before(grammarAccess.getPointStatementAccess().getGroup()); 
            // InternalRailSL.g:244:3: ( rule__PointStatement__Group__0 )
            // InternalRailSL.g:244:4: rule__PointStatement__Group__0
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
    // InternalRailSL.g:253:1: entryRuleWaitStatement : ruleWaitStatement EOF ;
    public final void entryRuleWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:254:1: ( ruleWaitStatement EOF )
            // InternalRailSL.g:255:1: ruleWaitStatement EOF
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
    // InternalRailSL.g:262:1: ruleWaitStatement : ( ( rule__WaitStatement__Alternatives ) ) ;
    public final void ruleWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:266:2: ( ( ( rule__WaitStatement__Alternatives ) ) )
            // InternalRailSL.g:267:2: ( ( rule__WaitStatement__Alternatives ) )
            {
            // InternalRailSL.g:267:2: ( ( rule__WaitStatement__Alternatives ) )
            // InternalRailSL.g:268:3: ( rule__WaitStatement__Alternatives )
            {
             before(grammarAccess.getWaitStatementAccess().getAlternatives()); 
            // InternalRailSL.g:269:3: ( rule__WaitStatement__Alternatives )
            // InternalRailSL.g:269:4: rule__WaitStatement__Alternatives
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
    // InternalRailSL.g:278:1: entryRuleTimeWaitStatement : ruleTimeWaitStatement EOF ;
    public final void entryRuleTimeWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:279:1: ( ruleTimeWaitStatement EOF )
            // InternalRailSL.g:280:1: ruleTimeWaitStatement EOF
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
    // InternalRailSL.g:287:1: ruleTimeWaitStatement : ( ( rule__TimeWaitStatement__Group__0 ) ) ;
    public final void ruleTimeWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:291:2: ( ( ( rule__TimeWaitStatement__Group__0 ) ) )
            // InternalRailSL.g:292:2: ( ( rule__TimeWaitStatement__Group__0 ) )
            {
            // InternalRailSL.g:292:2: ( ( rule__TimeWaitStatement__Group__0 ) )
            // InternalRailSL.g:293:3: ( rule__TimeWaitStatement__Group__0 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getGroup()); 
            // InternalRailSL.g:294:3: ( rule__TimeWaitStatement__Group__0 )
            // InternalRailSL.g:294:4: rule__TimeWaitStatement__Group__0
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
    // InternalRailSL.g:303:1: entryRuleContactWaitStatement : ruleContactWaitStatement EOF ;
    public final void entryRuleContactWaitStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:304:1: ( ruleContactWaitStatement EOF )
            // InternalRailSL.g:305:1: ruleContactWaitStatement EOF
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
    // InternalRailSL.g:312:1: ruleContactWaitStatement : ( ( rule__ContactWaitStatement__Group__0 ) ) ;
    public final void ruleContactWaitStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:316:2: ( ( ( rule__ContactWaitStatement__Group__0 ) ) )
            // InternalRailSL.g:317:2: ( ( rule__ContactWaitStatement__Group__0 ) )
            {
            // InternalRailSL.g:317:2: ( ( rule__ContactWaitStatement__Group__0 ) )
            // InternalRailSL.g:318:3: ( rule__ContactWaitStatement__Group__0 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getGroup()); 
            // InternalRailSL.g:319:3: ( rule__ContactWaitStatement__Group__0 )
            // InternalRailSL.g:319:4: rule__ContactWaitStatement__Group__0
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
    // InternalRailSL.g:328:1: entryRuleOpStatement : ruleOpStatement EOF ;
    public final void entryRuleOpStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:329:1: ( ruleOpStatement EOF )
            // InternalRailSL.g:330:1: ruleOpStatement EOF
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
    // InternalRailSL.g:337:1: ruleOpStatement : ( ( rule__OpStatement__Alternatives ) ) ;
    public final void ruleOpStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:341:2: ( ( ( rule__OpStatement__Alternatives ) ) )
            // InternalRailSL.g:342:2: ( ( rule__OpStatement__Alternatives ) )
            {
            // InternalRailSL.g:342:2: ( ( rule__OpStatement__Alternatives ) )
            // InternalRailSL.g:343:3: ( rule__OpStatement__Alternatives )
            {
             before(grammarAccess.getOpStatementAccess().getAlternatives()); 
            // InternalRailSL.g:344:3: ( rule__OpStatement__Alternatives )
            // InternalRailSL.g:344:4: rule__OpStatement__Alternatives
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
    // InternalRailSL.g:353:1: entryRuleCrossingStatement : ruleCrossingStatement EOF ;
    public final void entryRuleCrossingStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:354:1: ( ruleCrossingStatement EOF )
            // InternalRailSL.g:355:1: ruleCrossingStatement EOF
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
    // InternalRailSL.g:362:1: ruleCrossingStatement : ( ( rule__CrossingStatement__Group__0 ) ) ;
    public final void ruleCrossingStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:366:2: ( ( ( rule__CrossingStatement__Group__0 ) ) )
            // InternalRailSL.g:367:2: ( ( rule__CrossingStatement__Group__0 ) )
            {
            // InternalRailSL.g:367:2: ( ( rule__CrossingStatement__Group__0 ) )
            // InternalRailSL.g:368:3: ( rule__CrossingStatement__Group__0 )
            {
             before(grammarAccess.getCrossingStatementAccess().getGroup()); 
            // InternalRailSL.g:369:3: ( rule__CrossingStatement__Group__0 )
            // InternalRailSL.g:369:4: rule__CrossingStatement__Group__0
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
    // InternalRailSL.g:378:1: entryRuleLightStatement : ruleLightStatement EOF ;
    public final void entryRuleLightStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:379:1: ( ruleLightStatement EOF )
            // InternalRailSL.g:380:1: ruleLightStatement EOF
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
    // InternalRailSL.g:387:1: ruleLightStatement : ( ( rule__LightStatement__Group__0 ) ) ;
    public final void ruleLightStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:391:2: ( ( ( rule__LightStatement__Group__0 ) ) )
            // InternalRailSL.g:392:2: ( ( rule__LightStatement__Group__0 ) )
            {
            // InternalRailSL.g:392:2: ( ( rule__LightStatement__Group__0 ) )
            // InternalRailSL.g:393:3: ( rule__LightStatement__Group__0 )
            {
             before(grammarAccess.getLightStatementAccess().getGroup()); 
            // InternalRailSL.g:394:3: ( rule__LightStatement__Group__0 )
            // InternalRailSL.g:394:4: rule__LightStatement__Group__0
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


    // $ANTLR start "entryRuleBellStatement"
    // InternalRailSL.g:403:1: entryRuleBellStatement : ruleBellStatement EOF ;
    public final void entryRuleBellStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:404:1: ( ruleBellStatement EOF )
            // InternalRailSL.g:405:1: ruleBellStatement EOF
            {
             before(grammarAccess.getBellStatementRule()); 
            pushFollow(FOLLOW_1);
            ruleBellStatement();

            state._fsp--;

             after(grammarAccess.getBellStatementRule()); 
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
    // $ANTLR end "entryRuleBellStatement"


    // $ANTLR start "ruleBellStatement"
    // InternalRailSL.g:412:1: ruleBellStatement : ( ( rule__BellStatement__Group__0 ) ) ;
    public final void ruleBellStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:416:2: ( ( ( rule__BellStatement__Group__0 ) ) )
            // InternalRailSL.g:417:2: ( ( rule__BellStatement__Group__0 ) )
            {
            // InternalRailSL.g:417:2: ( ( rule__BellStatement__Group__0 ) )
            // InternalRailSL.g:418:3: ( rule__BellStatement__Group__0 )
            {
             before(grammarAccess.getBellStatementAccess().getGroup()); 
            // InternalRailSL.g:419:3: ( rule__BellStatement__Group__0 )
            // InternalRailSL.g:419:4: rule__BellStatement__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__BellStatement__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getBellStatementAccess().getGroup()); 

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
    // $ANTLR end "ruleBellStatement"


    // $ANTLR start "entryRuleConditionalStatement"
    // InternalRailSL.g:428:1: entryRuleConditionalStatement : ruleConditionalStatement EOF ;
    public final void entryRuleConditionalStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:429:1: ( ruleConditionalStatement EOF )
            // InternalRailSL.g:430:1: ruleConditionalStatement EOF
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
    // InternalRailSL.g:437:1: ruleConditionalStatement : ( ( rule__ConditionalStatement__Group__0 ) ) ;
    public final void ruleConditionalStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:441:2: ( ( ( rule__ConditionalStatement__Group__0 ) ) )
            // InternalRailSL.g:442:2: ( ( rule__ConditionalStatement__Group__0 ) )
            {
            // InternalRailSL.g:442:2: ( ( rule__ConditionalStatement__Group__0 ) )
            // InternalRailSL.g:443:3: ( rule__ConditionalStatement__Group__0 )
            {
             before(grammarAccess.getConditionalStatementAccess().getGroup()); 
            // InternalRailSL.g:444:3: ( rule__ConditionalStatement__Group__0 )
            // InternalRailSL.g:444:4: rule__ConditionalStatement__Group__0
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


    // $ANTLR start "entryRuleContactConditionalLine"
    // InternalRailSL.g:453:1: entryRuleContactConditionalLine : ruleContactConditionalLine EOF ;
    public final void entryRuleContactConditionalLine() throws RecognitionException {
        try {
            // InternalRailSL.g:454:1: ( ruleContactConditionalLine EOF )
            // InternalRailSL.g:455:1: ruleContactConditionalLine EOF
            {
             before(grammarAccess.getContactConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            ruleContactConditionalLine();

            state._fsp--;

             after(grammarAccess.getContactConditionalLineRule()); 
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
    // $ANTLR end "entryRuleContactConditionalLine"


    // $ANTLR start "ruleContactConditionalLine"
    // InternalRailSL.g:462:1: ruleContactConditionalLine : ( ( rule__ContactConditionalLine__Group__0 ) ) ;
    public final void ruleContactConditionalLine() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:466:2: ( ( ( rule__ContactConditionalLine__Group__0 ) ) )
            // InternalRailSL.g:467:2: ( ( rule__ContactConditionalLine__Group__0 ) )
            {
            // InternalRailSL.g:467:2: ( ( rule__ContactConditionalLine__Group__0 ) )
            // InternalRailSL.g:468:3: ( rule__ContactConditionalLine__Group__0 )
            {
             before(grammarAccess.getContactConditionalLineAccess().getGroup()); 
            // InternalRailSL.g:469:3: ( rule__ContactConditionalLine__Group__0 )
            // InternalRailSL.g:469:4: rule__ContactConditionalLine__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getContactConditionalLineAccess().getGroup()); 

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
    // $ANTLR end "ruleContactConditionalLine"


    // $ANTLR start "entryRuleTimeConditionalLine"
    // InternalRailSL.g:478:1: entryRuleTimeConditionalLine : ruleTimeConditionalLine EOF ;
    public final void entryRuleTimeConditionalLine() throws RecognitionException {
        try {
            // InternalRailSL.g:479:1: ( ruleTimeConditionalLine EOF )
            // InternalRailSL.g:480:1: ruleTimeConditionalLine EOF
            {
             before(grammarAccess.getTimeConditionalLineRule()); 
            pushFollow(FOLLOW_1);
            ruleTimeConditionalLine();

            state._fsp--;

             after(grammarAccess.getTimeConditionalLineRule()); 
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
    // $ANTLR end "entryRuleTimeConditionalLine"


    // $ANTLR start "ruleTimeConditionalLine"
    // InternalRailSL.g:487:1: ruleTimeConditionalLine : ( ( rule__TimeConditionalLine__Group__0 ) ) ;
    public final void ruleTimeConditionalLine() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:491:2: ( ( ( rule__TimeConditionalLine__Group__0 ) ) )
            // InternalRailSL.g:492:2: ( ( rule__TimeConditionalLine__Group__0 ) )
            {
            // InternalRailSL.g:492:2: ( ( rule__TimeConditionalLine__Group__0 ) )
            // InternalRailSL.g:493:3: ( rule__TimeConditionalLine__Group__0 )
            {
             before(grammarAccess.getTimeConditionalLineAccess().getGroup()); 
            // InternalRailSL.g:494:3: ( rule__TimeConditionalLine__Group__0 )
            // InternalRailSL.g:494:4: rule__TimeConditionalLine__Group__0
            {
            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Group__0();

            state._fsp--;


            }

             after(grammarAccess.getTimeConditionalLineAccess().getGroup()); 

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
    // $ANTLR end "ruleTimeConditionalLine"


    // $ANTLR start "entryRuleConditionalLine"
    // InternalRailSL.g:503:1: entryRuleConditionalLine : ruleConditionalLine EOF ;
    public final void entryRuleConditionalLine() throws RecognitionException {
        try {
            // InternalRailSL.g:504:1: ( ruleConditionalLine EOF )
            // InternalRailSL.g:505:1: ruleConditionalLine EOF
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
    // InternalRailSL.g:512:1: ruleConditionalLine : ( ( rule__ConditionalLine__Group__0 ) ) ;
    public final void ruleConditionalLine() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:516:2: ( ( ( rule__ConditionalLine__Group__0 ) ) )
            // InternalRailSL.g:517:2: ( ( rule__ConditionalLine__Group__0 ) )
            {
            // InternalRailSL.g:517:2: ( ( rule__ConditionalLine__Group__0 ) )
            // InternalRailSL.g:518:3: ( rule__ConditionalLine__Group__0 )
            {
             before(grammarAccess.getConditionalLineAccess().getGroup()); 
            // InternalRailSL.g:519:3: ( rule__ConditionalLine__Group__0 )
            // InternalRailSL.g:519:4: rule__ConditionalLine__Group__0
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
    // InternalRailSL.g:528:1: entryRuleParallelStatement : ruleParallelStatement EOF ;
    public final void entryRuleParallelStatement() throws RecognitionException {
        try {
            // InternalRailSL.g:529:1: ( ruleParallelStatement EOF )
            // InternalRailSL.g:530:1: ruleParallelStatement EOF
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
    // InternalRailSL.g:537:1: ruleParallelStatement : ( ( rule__ParallelStatement__Group__0 ) ) ;
    public final void ruleParallelStatement() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:541:2: ( ( ( rule__ParallelStatement__Group__0 ) ) )
            // InternalRailSL.g:542:2: ( ( rule__ParallelStatement__Group__0 ) )
            {
            // InternalRailSL.g:542:2: ( ( rule__ParallelStatement__Group__0 ) )
            // InternalRailSL.g:543:3: ( rule__ParallelStatement__Group__0 )
            {
             before(grammarAccess.getParallelStatementAccess().getGroup()); 
            // InternalRailSL.g:544:3: ( rule__ParallelStatement__Group__0 )
            // InternalRailSL.g:544:4: rule__ParallelStatement__Group__0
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


    // $ANTLR start "ruleTrackSpeedStop"
    // InternalRailSL.g:553:1: ruleTrackSpeedStop : ( ( 'stop' ) ) ;
    public final void ruleTrackSpeedStop() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:557:1: ( ( ( 'stop' ) ) )
            // InternalRailSL.g:558:2: ( ( 'stop' ) )
            {
            // InternalRailSL.g:558:2: ( ( 'stop' ) )
            // InternalRailSL.g:559:3: ( 'stop' )
            {
             before(grammarAccess.getTrackSpeedStopAccess().getSTOPEnumLiteralDeclaration()); 
            // InternalRailSL.g:560:3: ( 'stop' )
            // InternalRailSL.g:560:4: 'stop'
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
    // InternalRailSL.g:569:1: ruleTrackSpeedDrive : ( ( rule__TrackSpeedDrive__Alternatives ) ) ;
    public final void ruleTrackSpeedDrive() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:573:1: ( ( ( rule__TrackSpeedDrive__Alternatives ) ) )
            // InternalRailSL.g:574:2: ( ( rule__TrackSpeedDrive__Alternatives ) )
            {
            // InternalRailSL.g:574:2: ( ( rule__TrackSpeedDrive__Alternatives ) )
            // InternalRailSL.g:575:3: ( rule__TrackSpeedDrive__Alternatives )
            {
             before(grammarAccess.getTrackSpeedDriveAccess().getAlternatives()); 
            // InternalRailSL.g:576:3: ( rule__TrackSpeedDrive__Alternatives )
            // InternalRailSL.g:576:4: rule__TrackSpeedDrive__Alternatives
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
    // InternalRailSL.g:585:1: rulePointOrientation : ( ( rule__PointOrientation__Alternatives ) ) ;
    public final void rulePointOrientation() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:589:1: ( ( ( rule__PointOrientation__Alternatives ) ) )
            // InternalRailSL.g:590:2: ( ( rule__PointOrientation__Alternatives ) )
            {
            // InternalRailSL.g:590:2: ( ( rule__PointOrientation__Alternatives ) )
            // InternalRailSL.g:591:3: ( rule__PointOrientation__Alternatives )
            {
             before(grammarAccess.getPointOrientationAccess().getAlternatives()); 
            // InternalRailSL.g:592:3: ( rule__PointOrientation__Alternatives )
            // InternalRailSL.g:592:4: rule__PointOrientation__Alternatives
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
    // InternalRailSL.g:601:1: ruleContactEvent : ( ( rule__ContactEvent__Alternatives ) ) ;
    public final void ruleContactEvent() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:605:1: ( ( ( rule__ContactEvent__Alternatives ) ) )
            // InternalRailSL.g:606:2: ( ( rule__ContactEvent__Alternatives ) )
            {
            // InternalRailSL.g:606:2: ( ( rule__ContactEvent__Alternatives ) )
            // InternalRailSL.g:607:3: ( rule__ContactEvent__Alternatives )
            {
             before(grammarAccess.getContactEventAccess().getAlternatives()); 
            // InternalRailSL.g:608:3: ( rule__ContactEvent__Alternatives )
            // InternalRailSL.g:608:4: rule__ContactEvent__Alternatives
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
    // InternalRailSL.g:617:1: ruleContactPosition : ( ( rule__ContactPosition__Alternatives ) ) ;
    public final void ruleContactPosition() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:621:1: ( ( ( rule__ContactPosition__Alternatives ) ) )
            // InternalRailSL.g:622:2: ( ( rule__ContactPosition__Alternatives ) )
            {
            // InternalRailSL.g:622:2: ( ( rule__ContactPosition__Alternatives ) )
            // InternalRailSL.g:623:3: ( rule__ContactPosition__Alternatives )
            {
             before(grammarAccess.getContactPositionAccess().getAlternatives()); 
            // InternalRailSL.g:624:3: ( rule__ContactPosition__Alternatives )
            // InternalRailSL.g:624:4: rule__ContactPosition__Alternatives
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
    // InternalRailSL.g:633:1: ruleCrossingMode : ( ( rule__CrossingMode__Alternatives ) ) ;
    public final void ruleCrossingMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:637:1: ( ( ( rule__CrossingMode__Alternatives ) ) )
            // InternalRailSL.g:638:2: ( ( rule__CrossingMode__Alternatives ) )
            {
            // InternalRailSL.g:638:2: ( ( rule__CrossingMode__Alternatives ) )
            // InternalRailSL.g:639:3: ( rule__CrossingMode__Alternatives )
            {
             before(grammarAccess.getCrossingModeAccess().getAlternatives()); 
            // InternalRailSL.g:640:3: ( rule__CrossingMode__Alternatives )
            // InternalRailSL.g:640:4: rule__CrossingMode__Alternatives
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


    // $ANTLR start "ruleMuteOP"
    // InternalRailSL.g:649:1: ruleMuteOP : ( ( rule__MuteOP__Alternatives ) ) ;
    public final void ruleMuteOP() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:653:1: ( ( ( rule__MuteOP__Alternatives ) ) )
            // InternalRailSL.g:654:2: ( ( rule__MuteOP__Alternatives ) )
            {
            // InternalRailSL.g:654:2: ( ( rule__MuteOP__Alternatives ) )
            // InternalRailSL.g:655:3: ( rule__MuteOP__Alternatives )
            {
             before(grammarAccess.getMuteOPAccess().getAlternatives()); 
            // InternalRailSL.g:656:3: ( rule__MuteOP__Alternatives )
            // InternalRailSL.g:656:4: rule__MuteOP__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__MuteOP__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getMuteOPAccess().getAlternatives()); 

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
    // $ANTLR end "ruleMuteOP"


    // $ANTLR start "ruleLightMode"
    // InternalRailSL.g:665:1: ruleLightMode : ( ( rule__LightMode__Alternatives ) ) ;
    public final void ruleLightMode() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:669:1: ( ( ( rule__LightMode__Alternatives ) ) )
            // InternalRailSL.g:670:2: ( ( rule__LightMode__Alternatives ) )
            {
            // InternalRailSL.g:670:2: ( ( rule__LightMode__Alternatives ) )
            // InternalRailSL.g:671:3: ( rule__LightMode__Alternatives )
            {
             before(grammarAccess.getLightModeAccess().getAlternatives()); 
            // InternalRailSL.g:672:3: ( rule__LightMode__Alternatives )
            // InternalRailSL.g:672:4: rule__LightMode__Alternatives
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
    // InternalRailSL.g:681:1: ruleConditionalEnd : ( ( rule__ConditionalEnd__Alternatives ) ) ;
    public final void ruleConditionalEnd() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:685:1: ( ( ( rule__ConditionalEnd__Alternatives ) ) )
            // InternalRailSL.g:686:2: ( ( rule__ConditionalEnd__Alternatives ) )
            {
            // InternalRailSL.g:686:2: ( ( rule__ConditionalEnd__Alternatives ) )
            // InternalRailSL.g:687:3: ( rule__ConditionalEnd__Alternatives )
            {
             before(grammarAccess.getConditionalEndAccess().getAlternatives()); 
            // InternalRailSL.g:688:3: ( rule__ConditionalEnd__Alternatives )
            // InternalRailSL.g:688:4: rule__ConditionalEnd__Alternatives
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


    // $ANTLR start "ruleRailLine"
    // InternalRailSL.g:697:1: ruleRailLine : ( ( rule__RailLine__Alternatives ) ) ;
    public final void ruleRailLine() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:701:1: ( ( ( rule__RailLine__Alternatives ) ) )
            // InternalRailSL.g:702:2: ( ( rule__RailLine__Alternatives ) )
            {
            // InternalRailSL.g:702:2: ( ( rule__RailLine__Alternatives ) )
            // InternalRailSL.g:703:3: ( rule__RailLine__Alternatives )
            {
             before(grammarAccess.getRailLineAccess().getAlternatives()); 
            // InternalRailSL.g:704:3: ( rule__RailLine__Alternatives )
            // InternalRailSL.g:704:4: rule__RailLine__Alternatives
            {
            pushFollow(FOLLOW_2);
            rule__RailLine__Alternatives();

            state._fsp--;


            }

             after(grammarAccess.getRailLineAccess().getAlternatives()); 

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
    // $ANTLR end "ruleRailLine"


    // $ANTLR start "ruleRailSegment"
    // InternalRailSL.g:713:1: ruleRailSegment : ( ( rule__RailSegment__Alternatives ) ) ;
    public final void ruleRailSegment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:717:1: ( ( ( rule__RailSegment__Alternatives ) ) )
            // InternalRailSL.g:718:2: ( ( rule__RailSegment__Alternatives ) )
            {
            // InternalRailSL.g:718:2: ( ( rule__RailSegment__Alternatives ) )
            // InternalRailSL.g:719:3: ( rule__RailSegment__Alternatives )
            {
             before(grammarAccess.getRailSegmentAccess().getAlternatives()); 
            // InternalRailSL.g:720:3: ( rule__RailSegment__Alternatives )
            // InternalRailSL.g:720:4: rule__RailSegment__Alternatives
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
    // InternalRailSL.g:728:1: rule__Block__Alternatives_0 : ( ( 'Start' ) | ( 'start' ) );
    public final void rule__Block__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:732:1: ( ( 'Start' ) | ( 'start' ) )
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
                    // InternalRailSL.g:733:2: ( 'Start' )
                    {
                    // InternalRailSL.g:733:2: ( 'Start' )
                    // InternalRailSL.g:734:3: 'Start'
                    {
                     before(grammarAccess.getBlockAccess().getStartKeyword_0_0()); 
                    match(input,12,FOLLOW_2); 
                     after(grammarAccess.getBlockAccess().getStartKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:739:2: ( 'start' )
                    {
                    // InternalRailSL.g:739:2: ( 'start' )
                    // InternalRailSL.g:740:3: 'start'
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


    // $ANTLR start "rule__BlockEnd__Alternatives"
    // InternalRailSL.g:749:1: rule__BlockEnd__Alternatives : ( ( 'End' ) | ( 'end' ) );
    public final void rule__BlockEnd__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:753:1: ( ( 'End' ) | ( 'end' ) )
            int alt2=2;
            int LA2_0 = input.LA(1);

            if ( (LA2_0==14) ) {
                alt2=1;
            }
            else if ( (LA2_0==15) ) {
                alt2=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 2, 0, input);

                throw nvae;
            }
            switch (alt2) {
                case 1 :
                    // InternalRailSL.g:754:2: ( 'End' )
                    {
                    // InternalRailSL.g:754:2: ( 'End' )
                    // InternalRailSL.g:755:3: 'End'
                    {
                     before(grammarAccess.getBlockEndAccess().getEndKeyword_0()); 
                    match(input,14,FOLLOW_2); 
                     after(grammarAccess.getBlockEndAccess().getEndKeyword_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:760:2: ( 'end' )
                    {
                    // InternalRailSL.g:760:2: ( 'end' )
                    // InternalRailSL.g:761:3: 'end'
                    {
                     before(grammarAccess.getBlockEndAccess().getEndKeyword_1()); 
                    match(input,15,FOLLOW_2); 
                     after(grammarAccess.getBlockEndAccess().getEndKeyword_1()); 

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


    // $ANTLR start "rule__Statement__Alternatives"
    // InternalRailSL.g:770:1: rule__Statement__Alternatives : ( ( ruleSetStatement ) | ( ruleWaitStatement ) | ( ruleOpStatement ) | ( ruleConditionalStatement ) | ( ruleParallelStatement ) | ( ruleBlock ) );
    public final void rule__Statement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:774:1: ( ( ruleSetStatement ) | ( ruleWaitStatement ) | ( ruleOpStatement ) | ( ruleConditionalStatement ) | ( ruleParallelStatement ) | ( ruleBlock ) )
            int alt3=6;
            switch ( input.LA(1) ) {
            case 16:
            case 17:
            case 43:
            case 44:
            case 45:
            case 46:
                {
                alt3=1;
                }
                break;
            case 20:
                {
                int LA3_2 = input.LA(2);

                if ( (LA3_2==109) ) {
                    alt3=4;
                }
                else if ( (LA3_2==RULE_INT||LA3_2==27||LA3_2==115) ) {
                    alt3=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 2, input);

                    throw nvae;
                }
                }
                break;
            case 21:
                {
                int LA3_3 = input.LA(2);

                if ( (LA3_3==RULE_INT||LA3_3==27||LA3_3==115) ) {
                    alt3=2;
                }
                else if ( (LA3_3==109) ) {
                    alt3=4;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 3, 3, input);

                    throw nvae;
                }
                }
                break;
            case 24:
            case 25:
            case 39:
            case 40:
            case 41:
            case 42:
                {
                alt3=3;
                }
                break;
            case 28:
            case 29:
                {
                alt3=5;
                }
                break;
            case 12:
            case 13:
                {
                alt3=6;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 3, 0, input);

                throw nvae;
            }

            switch (alt3) {
                case 1 :
                    // InternalRailSL.g:775:2: ( ruleSetStatement )
                    {
                    // InternalRailSL.g:775:2: ( ruleSetStatement )
                    // InternalRailSL.g:776:3: ruleSetStatement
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
                    // InternalRailSL.g:781:2: ( ruleWaitStatement )
                    {
                    // InternalRailSL.g:781:2: ( ruleWaitStatement )
                    // InternalRailSL.g:782:3: ruleWaitStatement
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
                    // InternalRailSL.g:787:2: ( ruleOpStatement )
                    {
                    // InternalRailSL.g:787:2: ( ruleOpStatement )
                    // InternalRailSL.g:788:3: ruleOpStatement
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
                    // InternalRailSL.g:793:2: ( ruleConditionalStatement )
                    {
                    // InternalRailSL.g:793:2: ( ruleConditionalStatement )
                    // InternalRailSL.g:794:3: ruleConditionalStatement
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
                    // InternalRailSL.g:799:2: ( ruleParallelStatement )
                    {
                    // InternalRailSL.g:799:2: ( ruleParallelStatement )
                    // InternalRailSL.g:800:3: ruleParallelStatement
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
                    // InternalRailSL.g:805:2: ( ruleBlock )
                    {
                    // InternalRailSL.g:805:2: ( ruleBlock )
                    // InternalRailSL.g:806:3: ruleBlock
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
    // InternalRailSL.g:815:1: rule__SetStatement__Alternatives : ( ( ruleTrackStatement ) | ( rulePointStatement ) | ( ruleLineStatement ) | ( ruleBellStatement ) );
    public final void rule__SetStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:819:1: ( ( ruleTrackStatement ) | ( rulePointStatement ) | ( ruleLineStatement ) | ( ruleBellStatement ) )
            int alt4=4;
            switch ( input.LA(1) ) {
            case 16:
                {
                switch ( input.LA(2) ) {
                case 114:
                    {
                    alt4=2;
                    }
                    break;
                case 111:
                    {
                    alt4=3;
                    }
                    break;
                case 113:
                    {
                    alt4=1;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 1, input);

                    throw nvae;
                }

                }
                break;
            case 17:
                {
                switch ( input.LA(2) ) {
                case 111:
                    {
                    alt4=3;
                    }
                    break;
                case 113:
                    {
                    alt4=1;
                    }
                    break;
                case 114:
                    {
                    alt4=2;
                    }
                    break;
                default:
                    NoViableAltException nvae =
                        new NoViableAltException("", 4, 2, input);

                    throw nvae;
                }

                }
                break;
            case 43:
            case 44:
            case 45:
            case 46:
                {
                alt4=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 4, 0, input);

                throw nvae;
            }

            switch (alt4) {
                case 1 :
                    // InternalRailSL.g:820:2: ( ruleTrackStatement )
                    {
                    // InternalRailSL.g:820:2: ( ruleTrackStatement )
                    // InternalRailSL.g:821:3: ruleTrackStatement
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
                    // InternalRailSL.g:826:2: ( rulePointStatement )
                    {
                    // InternalRailSL.g:826:2: ( rulePointStatement )
                    // InternalRailSL.g:827:3: rulePointStatement
                    {
                     before(grammarAccess.getSetStatementAccess().getPointStatementParserRuleCall_1()); 
                    pushFollow(FOLLOW_2);
                    rulePointStatement();

                    state._fsp--;

                     after(grammarAccess.getSetStatementAccess().getPointStatementParserRuleCall_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:832:2: ( ruleLineStatement )
                    {
                    // InternalRailSL.g:832:2: ( ruleLineStatement )
                    // InternalRailSL.g:833:3: ruleLineStatement
                    {
                     before(grammarAccess.getSetStatementAccess().getLineStatementParserRuleCall_2()); 
                    pushFollow(FOLLOW_2);
                    ruleLineStatement();

                    state._fsp--;

                     after(grammarAccess.getSetStatementAccess().getLineStatementParserRuleCall_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:838:2: ( ruleBellStatement )
                    {
                    // InternalRailSL.g:838:2: ( ruleBellStatement )
                    // InternalRailSL.g:839:3: ruleBellStatement
                    {
                     before(grammarAccess.getSetStatementAccess().getBellStatementParserRuleCall_3()); 
                    pushFollow(FOLLOW_2);
                    ruleBellStatement();

                    state._fsp--;

                     after(grammarAccess.getSetStatementAccess().getBellStatementParserRuleCall_3()); 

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


    // $ANTLR start "rule__LineStatement__Alternatives_0"
    // InternalRailSL.g:848:1: rule__LineStatement__Alternatives_0 : ( ( 'Set' ) | ( 'set' ) );
    public final void rule__LineStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:852:1: ( ( 'Set' ) | ( 'set' ) )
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
                    // InternalRailSL.g:853:2: ( 'Set' )
                    {
                    // InternalRailSL.g:853:2: ( 'Set' )
                    // InternalRailSL.g:854:3: 'Set'
                    {
                     before(grammarAccess.getLineStatementAccess().getSetKeyword_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getLineStatementAccess().getSetKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:859:2: ( 'set' )
                    {
                    // InternalRailSL.g:859:2: ( 'set' )
                    // InternalRailSL.g:860:3: 'set'
                    {
                     before(grammarAccess.getLineStatementAccess().getSetKeyword_0_1()); 
                    match(input,17,FOLLOW_2); 
                     after(grammarAccess.getLineStatementAccess().getSetKeyword_0_1()); 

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
    // $ANTLR end "rule__LineStatement__Alternatives_0"


    // $ANTLR start "rule__LineStatement__Alternatives_3_0"
    // InternalRailSL.g:869:1: rule__LineStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__LineStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:873:1: ( ( ',' ) | ( 'and' ) )
            int alt6=2;
            int LA6_0 = input.LA(1);

            if ( (LA6_0==18) ) {
                alt6=1;
            }
            else if ( (LA6_0==19) ) {
                alt6=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 6, 0, input);

                throw nvae;
            }
            switch (alt6) {
                case 1 :
                    // InternalRailSL.g:874:2: ( ',' )
                    {
                    // InternalRailSL.g:874:2: ( ',' )
                    // InternalRailSL.g:875:3: ','
                    {
                     before(grammarAccess.getLineStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getLineStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:880:2: ( 'and' )
                    {
                    // InternalRailSL.g:880:2: ( 'and' )
                    // InternalRailSL.g:881:3: 'and'
                    {
                     before(grammarAccess.getLineStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,19,FOLLOW_2); 
                     after(grammarAccess.getLineStatementAccess().getAndKeyword_3_0_1()); 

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
    // $ANTLR end "rule__LineStatement__Alternatives_3_0"


    // $ANTLR start "rule__LineStatement__Alternatives_5"
    // InternalRailSL.g:890:1: rule__LineStatement__Alternatives_5 : ( ( ( rule__LineStatement__SpeedAssignment_5_0 ) ) | ( ( rule__LineStatement__Group_5_1__0 ) ) );
    public final void rule__LineStatement__Alternatives_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:894:1: ( ( ( rule__LineStatement__SpeedAssignment_5_0 ) ) | ( ( rule__LineStatement__Group_5_1__0 ) ) )
            int alt7=2;
            int LA7_0 = input.LA(1);

            if ( (LA7_0==11) ) {
                alt7=1;
            }
            else if ( ((LA7_0>=32 && LA7_0<=33)) ) {
                alt7=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 7, 0, input);

                throw nvae;
            }
            switch (alt7) {
                case 1 :
                    // InternalRailSL.g:895:2: ( ( rule__LineStatement__SpeedAssignment_5_0 ) )
                    {
                    // InternalRailSL.g:895:2: ( ( rule__LineStatement__SpeedAssignment_5_0 ) )
                    // InternalRailSL.g:896:3: ( rule__LineStatement__SpeedAssignment_5_0 )
                    {
                     before(grammarAccess.getLineStatementAccess().getSpeedAssignment_5_0()); 
                    // InternalRailSL.g:897:3: ( rule__LineStatement__SpeedAssignment_5_0 )
                    // InternalRailSL.g:897:4: rule__LineStatement__SpeedAssignment_5_0
                    {
                    pushFollow(FOLLOW_2);
                    rule__LineStatement__SpeedAssignment_5_0();

                    state._fsp--;


                    }

                     after(grammarAccess.getLineStatementAccess().getSpeedAssignment_5_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:901:2: ( ( rule__LineStatement__Group_5_1__0 ) )
                    {
                    // InternalRailSL.g:901:2: ( ( rule__LineStatement__Group_5_1__0 ) )
                    // InternalRailSL.g:902:3: ( rule__LineStatement__Group_5_1__0 )
                    {
                     before(grammarAccess.getLineStatementAccess().getGroup_5_1()); 
                    // InternalRailSL.g:903:3: ( rule__LineStatement__Group_5_1__0 )
                    // InternalRailSL.g:903:4: rule__LineStatement__Group_5_1__0
                    {
                    pushFollow(FOLLOW_2);
                    rule__LineStatement__Group_5_1__0();

                    state._fsp--;


                    }

                     after(grammarAccess.getLineStatementAccess().getGroup_5_1()); 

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
    // $ANTLR end "rule__LineStatement__Alternatives_5"


    // $ANTLR start "rule__TrackStatement__Alternatives_0"
    // InternalRailSL.g:911:1: rule__TrackStatement__Alternatives_0 : ( ( 'Set' ) | ( 'set' ) );
    public final void rule__TrackStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:915:1: ( ( 'Set' ) | ( 'set' ) )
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
                    // InternalRailSL.g:916:2: ( 'Set' )
                    {
                    // InternalRailSL.g:916:2: ( 'Set' )
                    // InternalRailSL.g:917:3: 'Set'
                    {
                     before(grammarAccess.getTrackStatementAccess().getSetKeyword_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getSetKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:922:2: ( 'set' )
                    {
                    // InternalRailSL.g:922:2: ( 'set' )
                    // InternalRailSL.g:923:3: 'set'
                    {
                     before(grammarAccess.getTrackStatementAccess().getSetKeyword_0_1()); 
                    match(input,17,FOLLOW_2); 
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
    // InternalRailSL.g:932:1: rule__TrackStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__TrackStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:936:1: ( ( ',' ) | ( 'and' ) )
            int alt9=2;
            int LA9_0 = input.LA(1);

            if ( (LA9_0==18) ) {
                alt9=1;
            }
            else if ( (LA9_0==19) ) {
                alt9=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 9, 0, input);

                throw nvae;
            }
            switch (alt9) {
                case 1 :
                    // InternalRailSL.g:937:2: ( ',' )
                    {
                    // InternalRailSL.g:937:2: ( ',' )
                    // InternalRailSL.g:938:3: ','
                    {
                     before(grammarAccess.getTrackStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getTrackStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:943:2: ( 'and' )
                    {
                    // InternalRailSL.g:943:2: ( 'and' )
                    // InternalRailSL.g:944:3: 'and'
                    {
                     before(grammarAccess.getTrackStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,19,FOLLOW_2); 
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
    // InternalRailSL.g:953:1: rule__TrackStatement__Alternatives_5 : ( ( ( rule__TrackStatement__SpeedAssignment_5_0 ) ) | ( ( rule__TrackStatement__Group_5_1__0 ) ) );
    public final void rule__TrackStatement__Alternatives_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:957:1: ( ( ( rule__TrackStatement__SpeedAssignment_5_0 ) ) | ( ( rule__TrackStatement__Group_5_1__0 ) ) )
            int alt10=2;
            int LA10_0 = input.LA(1);

            if ( (LA10_0==11) ) {
                alt10=1;
            }
            else if ( ((LA10_0>=32 && LA10_0<=33)) ) {
                alt10=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 10, 0, input);

                throw nvae;
            }
            switch (alt10) {
                case 1 :
                    // InternalRailSL.g:958:2: ( ( rule__TrackStatement__SpeedAssignment_5_0 ) )
                    {
                    // InternalRailSL.g:958:2: ( ( rule__TrackStatement__SpeedAssignment_5_0 ) )
                    // InternalRailSL.g:959:3: ( rule__TrackStatement__SpeedAssignment_5_0 )
                    {
                     before(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_0()); 
                    // InternalRailSL.g:960:3: ( rule__TrackStatement__SpeedAssignment_5_0 )
                    // InternalRailSL.g:960:4: rule__TrackStatement__SpeedAssignment_5_0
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
                    // InternalRailSL.g:964:2: ( ( rule__TrackStatement__Group_5_1__0 ) )
                    {
                    // InternalRailSL.g:964:2: ( ( rule__TrackStatement__Group_5_1__0 ) )
                    // InternalRailSL.g:965:3: ( rule__TrackStatement__Group_5_1__0 )
                    {
                     before(grammarAccess.getTrackStatementAccess().getGroup_5_1()); 
                    // InternalRailSL.g:966:3: ( rule__TrackStatement__Group_5_1__0 )
                    // InternalRailSL.g:966:4: rule__TrackStatement__Group_5_1__0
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
    // InternalRailSL.g:974:1: rule__PointStatement__Alternatives_0 : ( ( 'Set' ) | ( 'set' ) );
    public final void rule__PointStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:978:1: ( ( 'Set' ) | ( 'set' ) )
            int alt11=2;
            int LA11_0 = input.LA(1);

            if ( (LA11_0==16) ) {
                alt11=1;
            }
            else if ( (LA11_0==17) ) {
                alt11=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 11, 0, input);

                throw nvae;
            }
            switch (alt11) {
                case 1 :
                    // InternalRailSL.g:979:2: ( 'Set' )
                    {
                    // InternalRailSL.g:979:2: ( 'Set' )
                    // InternalRailSL.g:980:3: 'Set'
                    {
                     before(grammarAccess.getPointStatementAccess().getSetKeyword_0_0()); 
                    match(input,16,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getSetKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:985:2: ( 'set' )
                    {
                    // InternalRailSL.g:985:2: ( 'set' )
                    // InternalRailSL.g:986:3: 'set'
                    {
                     before(grammarAccess.getPointStatementAccess().getSetKeyword_0_1()); 
                    match(input,17,FOLLOW_2); 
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
    // InternalRailSL.g:995:1: rule__PointStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__PointStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:999:1: ( ( ',' ) | ( 'and' ) )
            int alt12=2;
            int LA12_0 = input.LA(1);

            if ( (LA12_0==18) ) {
                alt12=1;
            }
            else if ( (LA12_0==19) ) {
                alt12=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 12, 0, input);

                throw nvae;
            }
            switch (alt12) {
                case 1 :
                    // InternalRailSL.g:1000:2: ( ',' )
                    {
                    // InternalRailSL.g:1000:2: ( ',' )
                    // InternalRailSL.g:1001:3: ','
                    {
                     before(grammarAccess.getPointStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getPointStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1006:2: ( 'and' )
                    {
                    // InternalRailSL.g:1006:2: ( 'and' )
                    // InternalRailSL.g:1007:3: 'and'
                    {
                     before(grammarAccess.getPointStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,19,FOLLOW_2); 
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
    // InternalRailSL.g:1016:1: rule__WaitStatement__Alternatives : ( ( ruleTimeWaitStatement ) | ( ruleContactWaitStatement ) );
    public final void rule__WaitStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1020:1: ( ( ruleTimeWaitStatement ) | ( ruleContactWaitStatement ) )
            int alt13=2;
            int LA13_0 = input.LA(1);

            if ( (LA13_0==20) ) {
                int LA13_1 = input.LA(2);

                if ( (LA13_1==27) ) {
                    alt13=2;
                }
                else if ( (LA13_1==RULE_INT||LA13_1==115) ) {
                    alt13=1;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 13, 1, input);

                    throw nvae;
                }
            }
            else if ( (LA13_0==21) ) {
                int LA13_2 = input.LA(2);

                if ( (LA13_2==RULE_INT||LA13_2==115) ) {
                    alt13=1;
                }
                else if ( (LA13_2==27) ) {
                    alt13=2;
                }
                else {
                    NoViableAltException nvae =
                        new NoViableAltException("", 13, 2, input);

                    throw nvae;
                }
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 13, 0, input);

                throw nvae;
            }
            switch (alt13) {
                case 1 :
                    // InternalRailSL.g:1021:2: ( ruleTimeWaitStatement )
                    {
                    // InternalRailSL.g:1021:2: ( ruleTimeWaitStatement )
                    // InternalRailSL.g:1022:3: ruleTimeWaitStatement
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
                    // InternalRailSL.g:1027:2: ( ruleContactWaitStatement )
                    {
                    // InternalRailSL.g:1027:2: ( ruleContactWaitStatement )
                    // InternalRailSL.g:1028:3: ruleContactWaitStatement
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
    // InternalRailSL.g:1037:1: rule__TimeWaitStatement__Alternatives_0 : ( ( 'Wait' ) | ( 'wait' ) );
    public final void rule__TimeWaitStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1041:1: ( ( 'Wait' ) | ( 'wait' ) )
            int alt14=2;
            int LA14_0 = input.LA(1);

            if ( (LA14_0==20) ) {
                alt14=1;
            }
            else if ( (LA14_0==21) ) {
                alt14=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 14, 0, input);

                throw nvae;
            }
            switch (alt14) {
                case 1 :
                    // InternalRailSL.g:1042:2: ( 'Wait' )
                    {
                    // InternalRailSL.g:1042:2: ( 'Wait' )
                    // InternalRailSL.g:1043:3: 'Wait'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_0()); 
                    match(input,20,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1048:2: ( 'wait' )
                    {
                    // InternalRailSL.g:1048:2: ( 'wait' )
                    // InternalRailSL.g:1049:3: 'wait'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getWaitKeyword_0_1()); 
                    match(input,21,FOLLOW_2); 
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
    // InternalRailSL.g:1058:1: rule__TimeWaitStatement__Alternatives_3 : ( ( 'seconds' ) | ( 'second' ) );
    public final void rule__TimeWaitStatement__Alternatives_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1062:1: ( ( 'seconds' ) | ( 'second' ) )
            int alt15=2;
            int LA15_0 = input.LA(1);

            if ( (LA15_0==22) ) {
                alt15=1;
            }
            else if ( (LA15_0==23) ) {
                alt15=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 15, 0, input);

                throw nvae;
            }
            switch (alt15) {
                case 1 :
                    // InternalRailSL.g:1063:2: ( 'seconds' )
                    {
                    // InternalRailSL.g:1063:2: ( 'seconds' )
                    // InternalRailSL.g:1064:3: 'seconds'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getSecondsKeyword_3_0()); 
                    match(input,22,FOLLOW_2); 
                     after(grammarAccess.getTimeWaitStatementAccess().getSecondsKeyword_3_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1069:2: ( 'second' )
                    {
                    // InternalRailSL.g:1069:2: ( 'second' )
                    // InternalRailSL.g:1070:3: 'second'
                    {
                     before(grammarAccess.getTimeWaitStatementAccess().getSecondKeyword_3_1()); 
                    match(input,23,FOLLOW_2); 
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


    // $ANTLR start "rule__ContactWaitStatement__Alternatives_0"
    // InternalRailSL.g:1079:1: rule__ContactWaitStatement__Alternatives_0 : ( ( 'Wait' ) | ( 'wait' ) );
    public final void rule__ContactWaitStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1083:1: ( ( 'Wait' ) | ( 'wait' ) )
            int alt16=2;
            int LA16_0 = input.LA(1);

            if ( (LA16_0==20) ) {
                alt16=1;
            }
            else if ( (LA16_0==21) ) {
                alt16=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 16, 0, input);

                throw nvae;
            }
            switch (alt16) {
                case 1 :
                    // InternalRailSL.g:1084:2: ( 'Wait' )
                    {
                    // InternalRailSL.g:1084:2: ( 'Wait' )
                    // InternalRailSL.g:1085:3: 'Wait'
                    {
                     before(grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_0()); 
                    match(input,20,FOLLOW_2); 
                     after(grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1090:2: ( 'wait' )
                    {
                    // InternalRailSL.g:1090:2: ( 'wait' )
                    // InternalRailSL.g:1091:3: 'wait'
                    {
                     before(grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_1()); 
                    match(input,21,FOLLOW_2); 
                     after(grammarAccess.getContactWaitStatementAccess().getWaitKeyword_0_1()); 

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
    // $ANTLR end "rule__ContactWaitStatement__Alternatives_0"


    // $ANTLR start "rule__OpStatement__Alternatives"
    // InternalRailSL.g:1100:1: rule__OpStatement__Alternatives : ( ( ruleCrossingStatement ) | ( ruleLightStatement ) );
    public final void rule__OpStatement__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1104:1: ( ( ruleCrossingStatement ) | ( ruleLightStatement ) )
            int alt17=2;
            int LA17_0 = input.LA(1);

            if ( ((LA17_0>=39 && LA17_0<=42)) ) {
                alt17=1;
            }
            else if ( ((LA17_0>=24 && LA17_0<=25)) ) {
                alt17=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 17, 0, input);

                throw nvae;
            }
            switch (alt17) {
                case 1 :
                    // InternalRailSL.g:1105:2: ( ruleCrossingStatement )
                    {
                    // InternalRailSL.g:1105:2: ( ruleCrossingStatement )
                    // InternalRailSL.g:1106:3: ruleCrossingStatement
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
                    // InternalRailSL.g:1111:2: ( ruleLightStatement )
                    {
                    // InternalRailSL.g:1111:2: ( ruleLightStatement )
                    // InternalRailSL.g:1112:3: ruleLightStatement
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
    // InternalRailSL.g:1121:1: rule__LightStatement__Alternatives_0 : ( ( 'Turn' ) | ( 'turn' ) );
    public final void rule__LightStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1125:1: ( ( 'Turn' ) | ( 'turn' ) )
            int alt18=2;
            int LA18_0 = input.LA(1);

            if ( (LA18_0==24) ) {
                alt18=1;
            }
            else if ( (LA18_0==25) ) {
                alt18=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 18, 0, input);

                throw nvae;
            }
            switch (alt18) {
                case 1 :
                    // InternalRailSL.g:1126:2: ( 'Turn' )
                    {
                    // InternalRailSL.g:1126:2: ( 'Turn' )
                    // InternalRailSL.g:1127:3: 'Turn'
                    {
                     before(grammarAccess.getLightStatementAccess().getTurnKeyword_0_0()); 
                    match(input,24,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getTurnKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1132:2: ( 'turn' )
                    {
                    // InternalRailSL.g:1132:2: ( 'turn' )
                    // InternalRailSL.g:1133:3: 'turn'
                    {
                     before(grammarAccess.getLightStatementAccess().getTurnKeyword_0_1()); 
                    match(input,25,FOLLOW_2); 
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
    // InternalRailSL.g:1142:1: rule__LightStatement__Alternatives_3_0 : ( ( ',' ) | ( 'and' ) );
    public final void rule__LightStatement__Alternatives_3_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1146:1: ( ( ',' ) | ( 'and' ) )
            int alt19=2;
            int LA19_0 = input.LA(1);

            if ( (LA19_0==18) ) {
                alt19=1;
            }
            else if ( (LA19_0==19) ) {
                alt19=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 19, 0, input);

                throw nvae;
            }
            switch (alt19) {
                case 1 :
                    // InternalRailSL.g:1147:2: ( ',' )
                    {
                    // InternalRailSL.g:1147:2: ( ',' )
                    // InternalRailSL.g:1148:3: ','
                    {
                     before(grammarAccess.getLightStatementAccess().getCommaKeyword_3_0_0()); 
                    match(input,18,FOLLOW_2); 
                     after(grammarAccess.getLightStatementAccess().getCommaKeyword_3_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1153:2: ( 'and' )
                    {
                    // InternalRailSL.g:1153:2: ( 'and' )
                    // InternalRailSL.g:1154:3: 'and'
                    {
                     before(grammarAccess.getLightStatementAccess().getAndKeyword_3_0_1()); 
                    match(input,19,FOLLOW_2); 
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
    // InternalRailSL.g:1163:1: rule__ConditionalStatement__Alternatives_0 : ( ( 'Wait' ) | ( 'wait' ) );
    public final void rule__ConditionalStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1167:1: ( ( 'Wait' ) | ( 'wait' ) )
            int alt20=2;
            int LA20_0 = input.LA(1);

            if ( (LA20_0==20) ) {
                alt20=1;
            }
            else if ( (LA20_0==21) ) {
                alt20=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 20, 0, input);

                throw nvae;
            }
            switch (alt20) {
                case 1 :
                    // InternalRailSL.g:1168:2: ( 'Wait' )
                    {
                    // InternalRailSL.g:1168:2: ( 'Wait' )
                    // InternalRailSL.g:1169:3: 'Wait'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_0()); 
                    match(input,20,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1174:2: ( 'wait' )
                    {
                    // InternalRailSL.g:1174:2: ( 'wait' )
                    // InternalRailSL.g:1175:3: 'wait'
                    {
                     before(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_1()); 
                    match(input,21,FOLLOW_2); 
                     after(grammarAccess.getConditionalStatementAccess().getWaitKeyword_0_1()); 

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


    // $ANTLR start "rule__ContactConditionalLine__Alternatives_0"
    // InternalRailSL.g:1184:1: rule__ContactConditionalLine__Alternatives_0 : ( ( 'Until' ) | ( 'until' ) );
    public final void rule__ContactConditionalLine__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1188:1: ( ( 'Until' ) | ( 'until' ) )
            int alt21=2;
            int LA21_0 = input.LA(1);

            if ( (LA21_0==26) ) {
                alt21=1;
            }
            else if ( (LA21_0==27) ) {
                alt21=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 21, 0, input);

                throw nvae;
            }
            switch (alt21) {
                case 1 :
                    // InternalRailSL.g:1189:2: ( 'Until' )
                    {
                    // InternalRailSL.g:1189:2: ( 'Until' )
                    // InternalRailSL.g:1190:3: 'Until'
                    {
                     before(grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_0()); 
                    match(input,26,FOLLOW_2); 
                     after(grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1195:2: ( 'until' )
                    {
                    // InternalRailSL.g:1195:2: ( 'until' )
                    // InternalRailSL.g:1196:3: 'until'
                    {
                     before(grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_1()); 
                    match(input,27,FOLLOW_2); 
                     after(grammarAccess.getContactConditionalLineAccess().getUntilKeyword_0_1()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Alternatives_0"


    // $ANTLR start "rule__TimeConditionalLine__Alternatives_2"
    // InternalRailSL.g:1205:1: rule__TimeConditionalLine__Alternatives_2 : ( ( 'seconds' ) | ( 'second' ) );
    public final void rule__TimeConditionalLine__Alternatives_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1209:1: ( ( 'seconds' ) | ( 'second' ) )
            int alt22=2;
            int LA22_0 = input.LA(1);

            if ( (LA22_0==22) ) {
                alt22=1;
            }
            else if ( (LA22_0==23) ) {
                alt22=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 22, 0, input);

                throw nvae;
            }
            switch (alt22) {
                case 1 :
                    // InternalRailSL.g:1210:2: ( 'seconds' )
                    {
                    // InternalRailSL.g:1210:2: ( 'seconds' )
                    // InternalRailSL.g:1211:3: 'seconds'
                    {
                     before(grammarAccess.getTimeConditionalLineAccess().getSecondsKeyword_2_0()); 
                    match(input,22,FOLLOW_2); 
                     after(grammarAccess.getTimeConditionalLineAccess().getSecondsKeyword_2_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1216:2: ( 'second' )
                    {
                    // InternalRailSL.g:1216:2: ( 'second' )
                    // InternalRailSL.g:1217:3: 'second'
                    {
                     before(grammarAccess.getTimeConditionalLineAccess().getSecondKeyword_2_1()); 
                    match(input,23,FOLLOW_2); 
                     after(grammarAccess.getTimeConditionalLineAccess().getSecondKeyword_2_1()); 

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
    // $ANTLR end "rule__TimeConditionalLine__Alternatives_2"


    // $ANTLR start "rule__ConditionalLine__ConditionsAlternatives_0_0"
    // InternalRailSL.g:1226:1: rule__ConditionalLine__ConditionsAlternatives_0_0 : ( ( ruleContactConditionalLine ) | ( ruleTimeConditionalLine ) );
    public final void rule__ConditionalLine__ConditionsAlternatives_0_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1230:1: ( ( ruleContactConditionalLine ) | ( ruleTimeConditionalLine ) )
            int alt23=2;
            int LA23_0 = input.LA(1);

            if ( ((LA23_0>=26 && LA23_0<=27)) ) {
                alt23=1;
            }
            else if ( (LA23_0==RULE_INT||LA23_0==115) ) {
                alt23=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 23, 0, input);

                throw nvae;
            }
            switch (alt23) {
                case 1 :
                    // InternalRailSL.g:1231:2: ( ruleContactConditionalLine )
                    {
                    // InternalRailSL.g:1231:2: ( ruleContactConditionalLine )
                    // InternalRailSL.g:1232:3: ruleContactConditionalLine
                    {
                     before(grammarAccess.getConditionalLineAccess().getConditionsContactConditionalLineParserRuleCall_0_0_0()); 
                    pushFollow(FOLLOW_2);
                    ruleContactConditionalLine();

                    state._fsp--;

                     after(grammarAccess.getConditionalLineAccess().getConditionsContactConditionalLineParserRuleCall_0_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1237:2: ( ruleTimeConditionalLine )
                    {
                    // InternalRailSL.g:1237:2: ( ruleTimeConditionalLine )
                    // InternalRailSL.g:1238:3: ruleTimeConditionalLine
                    {
                     before(grammarAccess.getConditionalLineAccess().getConditionsTimeConditionalLineParserRuleCall_0_0_1()); 
                    pushFollow(FOLLOW_2);
                    ruleTimeConditionalLine();

                    state._fsp--;

                     after(grammarAccess.getConditionalLineAccess().getConditionsTimeConditionalLineParserRuleCall_0_0_1()); 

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
    // $ANTLR end "rule__ConditionalLine__ConditionsAlternatives_0_0"


    // $ANTLR start "rule__ParallelStatement__Alternatives_0"
    // InternalRailSL.g:1247:1: rule__ParallelStatement__Alternatives_0 : ( ( 'Parallel' ) | ( 'parallel' ) );
    public final void rule__ParallelStatement__Alternatives_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1251:1: ( ( 'Parallel' ) | ( 'parallel' ) )
            int alt24=2;
            int LA24_0 = input.LA(1);

            if ( (LA24_0==28) ) {
                alt24=1;
            }
            else if ( (LA24_0==29) ) {
                alt24=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 24, 0, input);

                throw nvae;
            }
            switch (alt24) {
                case 1 :
                    // InternalRailSL.g:1252:2: ( 'Parallel' )
                    {
                    // InternalRailSL.g:1252:2: ( 'Parallel' )
                    // InternalRailSL.g:1253:3: 'Parallel'
                    {
                     before(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_0()); 
                    match(input,28,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1258:2: ( 'parallel' )
                    {
                    // InternalRailSL.g:1258:2: ( 'parallel' )
                    // InternalRailSL.g:1259:3: 'parallel'
                    {
                     before(grammarAccess.getParallelStatementAccess().getParallelKeyword_0_1()); 
                    match(input,29,FOLLOW_2); 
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


    // $ANTLR start "rule__ParallelStatement__Alternatives_3"
    // InternalRailSL.g:1268:1: rule__ParallelStatement__Alternatives_3 : ( ( 'Join' ) | ( 'join' ) );
    public final void rule__ParallelStatement__Alternatives_3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1272:1: ( ( 'Join' ) | ( 'join' ) )
            int alt25=2;
            int LA25_0 = input.LA(1);

            if ( (LA25_0==30) ) {
                alt25=1;
            }
            else if ( (LA25_0==31) ) {
                alt25=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 25, 0, input);

                throw nvae;
            }
            switch (alt25) {
                case 1 :
                    // InternalRailSL.g:1273:2: ( 'Join' )
                    {
                    // InternalRailSL.g:1273:2: ( 'Join' )
                    // InternalRailSL.g:1274:3: 'Join'
                    {
                     before(grammarAccess.getParallelStatementAccess().getJoinKeyword_3_0()); 
                    match(input,30,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getJoinKeyword_3_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1279:2: ( 'join' )
                    {
                    // InternalRailSL.g:1279:2: ( 'join' )
                    // InternalRailSL.g:1280:3: 'join'
                    {
                     before(grammarAccess.getParallelStatementAccess().getJoinKeyword_3_1()); 
                    match(input,31,FOLLOW_2); 
                     after(grammarAccess.getParallelStatementAccess().getJoinKeyword_3_1()); 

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
    // $ANTLR end "rule__ParallelStatement__Alternatives_3"


    // $ANTLR start "rule__TrackSpeedDrive__Alternatives"
    // InternalRailSL.g:1289:1: rule__TrackSpeedDrive__Alternatives : ( ( ( 'fast' ) ) | ( ( 'slow' ) ) );
    public final void rule__TrackSpeedDrive__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1293:1: ( ( ( 'fast' ) ) | ( ( 'slow' ) ) )
            int alt26=2;
            int LA26_0 = input.LA(1);

            if ( (LA26_0==32) ) {
                alt26=1;
            }
            else if ( (LA26_0==33) ) {
                alt26=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 26, 0, input);

                throw nvae;
            }
            switch (alt26) {
                case 1 :
                    // InternalRailSL.g:1294:2: ( ( 'fast' ) )
                    {
                    // InternalRailSL.g:1294:2: ( ( 'fast' ) )
                    // InternalRailSL.g:1295:3: ( 'fast' )
                    {
                     before(grammarAccess.getTrackSpeedDriveAccess().getFASTEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1296:3: ( 'fast' )
                    // InternalRailSL.g:1296:4: 'fast'
                    {
                    match(input,32,FOLLOW_2); 

                    }

                     after(grammarAccess.getTrackSpeedDriveAccess().getFASTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1300:2: ( ( 'slow' ) )
                    {
                    // InternalRailSL.g:1300:2: ( ( 'slow' ) )
                    // InternalRailSL.g:1301:3: ( 'slow' )
                    {
                     before(grammarAccess.getTrackSpeedDriveAccess().getSLOWEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1302:3: ( 'slow' )
                    // InternalRailSL.g:1302:4: 'slow'
                    {
                    match(input,33,FOLLOW_2); 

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
    // InternalRailSL.g:1310:1: rule__PointOrientation__Alternatives : ( ( ( 'straight' ) ) | ( ( 'branch' ) ) );
    public final void rule__PointOrientation__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1314:1: ( ( ( 'straight' ) ) | ( ( 'branch' ) ) )
            int alt27=2;
            int LA27_0 = input.LA(1);

            if ( (LA27_0==34) ) {
                alt27=1;
            }
            else if ( (LA27_0==35) ) {
                alt27=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 27, 0, input);

                throw nvae;
            }
            switch (alt27) {
                case 1 :
                    // InternalRailSL.g:1315:2: ( ( 'straight' ) )
                    {
                    // InternalRailSL.g:1315:2: ( ( 'straight' ) )
                    // InternalRailSL.g:1316:3: ( 'straight' )
                    {
                     before(grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1317:3: ( 'straight' )
                    // InternalRailSL.g:1317:4: 'straight'
                    {
                    match(input,34,FOLLOW_2); 

                    }

                     after(grammarAccess.getPointOrientationAccess().getSTRAIGHTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1321:2: ( ( 'branch' ) )
                    {
                    // InternalRailSL.g:1321:2: ( ( 'branch' ) )
                    // InternalRailSL.g:1322:3: ( 'branch' )
                    {
                     before(grammarAccess.getPointOrientationAccess().getBRANCHEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1323:3: ( 'branch' )
                    // InternalRailSL.g:1323:4: 'branch'
                    {
                    match(input,35,FOLLOW_2); 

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
    // InternalRailSL.g:1331:1: rule__ContactEvent__Alternatives : ( ( ( 'reached' ) ) | ( ( 'passed' ) ) );
    public final void rule__ContactEvent__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1335:1: ( ( ( 'reached' ) ) | ( ( 'passed' ) ) )
            int alt28=2;
            int LA28_0 = input.LA(1);

            if ( (LA28_0==36) ) {
                alt28=1;
            }
            else if ( (LA28_0==37) ) {
                alt28=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 28, 0, input);

                throw nvae;
            }
            switch (alt28) {
                case 1 :
                    // InternalRailSL.g:1336:2: ( ( 'reached' ) )
                    {
                    // InternalRailSL.g:1336:2: ( ( 'reached' ) )
                    // InternalRailSL.g:1337:3: ( 'reached' )
                    {
                     before(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1338:3: ( 'reached' )
                    // InternalRailSL.g:1338:4: 'reached'
                    {
                    match(input,36,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getREACHEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1342:2: ( ( 'passed' ) )
                    {
                    // InternalRailSL.g:1342:2: ( ( 'passed' ) )
                    // InternalRailSL.g:1343:3: ( 'passed' )
                    {
                     before(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1344:3: ( 'passed' )
                    // InternalRailSL.g:1344:4: 'passed'
                    {
                    match(input,37,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactEventAccess().getPASSEnumLiteralDeclaration_1()); 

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
    // InternalRailSL.g:1352:1: rule__ContactPosition__Alternatives : ( ( ( 'first' ) ) | ( ( 'second' ) ) );
    public final void rule__ContactPosition__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1356:1: ( ( ( 'first' ) ) | ( ( 'second' ) ) )
            int alt29=2;
            int LA29_0 = input.LA(1);

            if ( (LA29_0==38) ) {
                alt29=1;
            }
            else if ( (LA29_0==23) ) {
                alt29=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 29, 0, input);

                throw nvae;
            }
            switch (alt29) {
                case 1 :
                    // InternalRailSL.g:1357:2: ( ( 'first' ) )
                    {
                    // InternalRailSL.g:1357:2: ( ( 'first' ) )
                    // InternalRailSL.g:1358:3: ( 'first' )
                    {
                     before(grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1359:3: ( 'first' )
                    // InternalRailSL.g:1359:4: 'first'
                    {
                    match(input,38,FOLLOW_2); 

                    }

                     after(grammarAccess.getContactPositionAccess().getFIRSTEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1363:2: ( ( 'second' ) )
                    {
                    // InternalRailSL.g:1363:2: ( ( 'second' ) )
                    // InternalRailSL.g:1364:3: ( 'second' )
                    {
                     before(grammarAccess.getContactPositionAccess().getSECONDEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1365:3: ( 'second' )
                    // InternalRailSL.g:1365:4: 'second'
                    {
                    match(input,23,FOLLOW_2); 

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
    // InternalRailSL.g:1373:1: rule__CrossingMode__Alternatives : ( ( ( 'Open' ) ) | ( ( 'open' ) ) | ( ( 'Close' ) ) | ( ( 'close' ) ) );
    public final void rule__CrossingMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1377:1: ( ( ( 'Open' ) ) | ( ( 'open' ) ) | ( ( 'Close' ) ) | ( ( 'close' ) ) )
            int alt30=4;
            switch ( input.LA(1) ) {
            case 39:
                {
                alt30=1;
                }
                break;
            case 40:
                {
                alt30=2;
                }
                break;
            case 41:
                {
                alt30=3;
                }
                break;
            case 42:
                {
                alt30=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 30, 0, input);

                throw nvae;
            }

            switch (alt30) {
                case 1 :
                    // InternalRailSL.g:1378:2: ( ( 'Open' ) )
                    {
                    // InternalRailSL.g:1378:2: ( ( 'Open' ) )
                    // InternalRailSL.g:1379:3: ( 'Open' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1380:3: ( 'Open' )
                    // InternalRailSL.g:1380:4: 'Open'
                    {
                    match(input,39,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1384:2: ( ( 'open' ) )
                    {
                    // InternalRailSL.g:1384:2: ( ( 'open' ) )
                    // InternalRailSL.g:1385:3: ( 'open' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1386:3: ( 'open' )
                    // InternalRailSL.g:1386:4: 'open'
                    {
                    match(input,40,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getOPENEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1390:2: ( ( 'Close' ) )
                    {
                    // InternalRailSL.g:1390:2: ( ( 'Close' ) )
                    // InternalRailSL.g:1391:3: ( 'Close' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1392:3: ( 'Close' )
                    // InternalRailSL.g:1392:4: 'Close'
                    {
                    match(input,41,FOLLOW_2); 

                    }

                     after(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1396:2: ( ( 'close' ) )
                    {
                    // InternalRailSL.g:1396:2: ( ( 'close' ) )
                    // InternalRailSL.g:1397:3: ( 'close' )
                    {
                     before(grammarAccess.getCrossingModeAccess().getCLOSEEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1398:3: ( 'close' )
                    // InternalRailSL.g:1398:4: 'close'
                    {
                    match(input,42,FOLLOW_2); 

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


    // $ANTLR start "rule__MuteOP__Alternatives"
    // InternalRailSL.g:1406:1: rule__MuteOP__Alternatives : ( ( ( 'mute' ) ) | ( ( 'Mute' ) ) | ( ( 'unmute' ) ) | ( ( 'Unmute' ) ) );
    public final void rule__MuteOP__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1410:1: ( ( ( 'mute' ) ) | ( ( 'Mute' ) ) | ( ( 'unmute' ) ) | ( ( 'Unmute' ) ) )
            int alt31=4;
            switch ( input.LA(1) ) {
            case 43:
                {
                alt31=1;
                }
                break;
            case 44:
                {
                alt31=2;
                }
                break;
            case 45:
                {
                alt31=3;
                }
                break;
            case 46:
                {
                alt31=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 31, 0, input);

                throw nvae;
            }

            switch (alt31) {
                case 1 :
                    // InternalRailSL.g:1411:2: ( ( 'mute' ) )
                    {
                    // InternalRailSL.g:1411:2: ( ( 'mute' ) )
                    // InternalRailSL.g:1412:3: ( 'mute' )
                    {
                     before(grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1413:3: ( 'mute' )
                    // InternalRailSL.g:1413:4: 'mute'
                    {
                    match(input,43,FOLLOW_2); 

                    }

                     after(grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1417:2: ( ( 'Mute' ) )
                    {
                    // InternalRailSL.g:1417:2: ( ( 'Mute' ) )
                    // InternalRailSL.g:1418:3: ( 'Mute' )
                    {
                     before(grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1419:3: ( 'Mute' )
                    // InternalRailSL.g:1419:4: 'Mute'
                    {
                    match(input,44,FOLLOW_2); 

                    }

                     after(grammarAccess.getMuteOPAccess().getMUTEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1423:2: ( ( 'unmute' ) )
                    {
                    // InternalRailSL.g:1423:2: ( ( 'unmute' ) )
                    // InternalRailSL.g:1424:3: ( 'unmute' )
                    {
                     before(grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1425:3: ( 'unmute' )
                    // InternalRailSL.g:1425:4: 'unmute'
                    {
                    match(input,45,FOLLOW_2); 

                    }

                     after(grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1429:2: ( ( 'Unmute' ) )
                    {
                    // InternalRailSL.g:1429:2: ( ( 'Unmute' ) )
                    // InternalRailSL.g:1430:3: ( 'Unmute' )
                    {
                     before(grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1431:3: ( 'Unmute' )
                    // InternalRailSL.g:1431:4: 'Unmute'
                    {
                    match(input,46,FOLLOW_2); 

                    }

                     after(grammarAccess.getMuteOPAccess().getUNMUTEEnumLiteralDeclaration_3()); 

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
    // $ANTLR end "rule__MuteOP__Alternatives"


    // $ANTLR start "rule__LightMode__Alternatives"
    // InternalRailSL.g:1439:1: rule__LightMode__Alternatives : ( ( ( 'on' ) ) | ( ( 'off' ) ) );
    public final void rule__LightMode__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1443:1: ( ( ( 'on' ) ) | ( ( 'off' ) ) )
            int alt32=2;
            int LA32_0 = input.LA(1);

            if ( (LA32_0==47) ) {
                alt32=1;
            }
            else if ( (LA32_0==48) ) {
                alt32=2;
            }
            else {
                NoViableAltException nvae =
                    new NoViableAltException("", 32, 0, input);

                throw nvae;
            }
            switch (alt32) {
                case 1 :
                    // InternalRailSL.g:1444:2: ( ( 'on' ) )
                    {
                    // InternalRailSL.g:1444:2: ( ( 'on' ) )
                    // InternalRailSL.g:1445:3: ( 'on' )
                    {
                     before(grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1446:3: ( 'on' )
                    // InternalRailSL.g:1446:4: 'on'
                    {
                    match(input,47,FOLLOW_2); 

                    }

                     after(grammarAccess.getLightModeAccess().getONEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1450:2: ( ( 'off' ) )
                    {
                    // InternalRailSL.g:1450:2: ( ( 'off' ) )
                    // InternalRailSL.g:1451:3: ( 'off' )
                    {
                     before(grammarAccess.getLightModeAccess().getOFFEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1452:3: ( 'off' )
                    // InternalRailSL.g:1452:4: 'off'
                    {
                    match(input,48,FOLLOW_2); 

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
    // InternalRailSL.g:1460:1: rule__ConditionalEnd__Alternatives : ( ( ( 'Done' ) ) | ( ( 'done' ) ) | ( ( 'Continue' ) ) | ( ( 'continue' ) ) );
    public final void rule__ConditionalEnd__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1464:1: ( ( ( 'Done' ) ) | ( ( 'done' ) ) | ( ( 'Continue' ) ) | ( ( 'continue' ) ) )
            int alt33=4;
            switch ( input.LA(1) ) {
            case 49:
                {
                alt33=1;
                }
                break;
            case 50:
                {
                alt33=2;
                }
                break;
            case 51:
                {
                alt33=3;
                }
                break;
            case 52:
                {
                alt33=4;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 33, 0, input);

                throw nvae;
            }

            switch (alt33) {
                case 1 :
                    // InternalRailSL.g:1465:2: ( ( 'Done' ) )
                    {
                    // InternalRailSL.g:1465:2: ( ( 'Done' ) )
                    // InternalRailSL.g:1466:3: ( 'Done' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1467:3: ( 'Done' )
                    // InternalRailSL.g:1467:4: 'Done'
                    {
                    match(input,49,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1471:2: ( ( 'done' ) )
                    {
                    // InternalRailSL.g:1471:2: ( ( 'done' ) )
                    // InternalRailSL.g:1472:3: ( 'done' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1473:3: ( 'done' )
                    // InternalRailSL.g:1473:4: 'done'
                    {
                    match(input,50,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getDONEEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1477:2: ( ( 'Continue' ) )
                    {
                    // InternalRailSL.g:1477:2: ( ( 'Continue' ) )
                    // InternalRailSL.g:1478:3: ( 'Continue' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1479:3: ( 'Continue' )
                    // InternalRailSL.g:1479:4: 'Continue'
                    {
                    match(input,51,FOLLOW_2); 

                    }

                     after(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1483:2: ( ( 'continue' ) )
                    {
                    // InternalRailSL.g:1483:2: ( ( 'continue' ) )
                    // InternalRailSL.g:1484:3: ( 'continue' )
                    {
                     before(grammarAccess.getConditionalEndAccess().getCONTINUEEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1485:3: ( 'continue' )
                    // InternalRailSL.g:1485:4: 'continue'
                    {
                    match(input,52,FOLLOW_2); 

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


    // $ANTLR start "rule__RailLine__Alternatives"
    // InternalRailSL.g:1493:1: rule__RailLine__Alternatives : ( ( ( 'KH' ) ) | ( ( 'KH_LN' ) ) | ( ( 'OC' ) ) | ( ( 'OC_LN' ) ) | ( ( 'IC' ) ) | ( ( 'IC_LN' ) ) | ( ( 'OI' ) ) | ( ( 'IO' ) ) );
    public final void rule__RailLine__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1497:1: ( ( ( 'KH' ) ) | ( ( 'KH_LN' ) ) | ( ( 'OC' ) ) | ( ( 'OC_LN' ) ) | ( ( 'IC' ) ) | ( ( 'IC_LN' ) ) | ( ( 'OI' ) ) | ( ( 'IO' ) ) )
            int alt34=8;
            switch ( input.LA(1) ) {
            case 53:
                {
                alt34=1;
                }
                break;
            case 54:
                {
                alt34=2;
                }
                break;
            case 55:
                {
                alt34=3;
                }
                break;
            case 56:
                {
                alt34=4;
                }
                break;
            case 57:
                {
                alt34=5;
                }
                break;
            case 58:
                {
                alt34=6;
                }
                break;
            case 59:
                {
                alt34=7;
                }
                break;
            case 60:
                {
                alt34=8;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 34, 0, input);

                throw nvae;
            }

            switch (alt34) {
                case 1 :
                    // InternalRailSL.g:1498:2: ( ( 'KH' ) )
                    {
                    // InternalRailSL.g:1498:2: ( ( 'KH' ) )
                    // InternalRailSL.g:1499:3: ( 'KH' )
                    {
                     before(grammarAccess.getRailLineAccess().getKHEnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1500:3: ( 'KH' )
                    // InternalRailSL.g:1500:4: 'KH'
                    {
                    match(input,53,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getKHEnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1504:2: ( ( 'KH_LN' ) )
                    {
                    // InternalRailSL.g:1504:2: ( ( 'KH_LN' ) )
                    // InternalRailSL.g:1505:3: ( 'KH_LN' )
                    {
                     before(grammarAccess.getRailLineAccess().getKH_LNEnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1506:3: ( 'KH_LN' )
                    // InternalRailSL.g:1506:4: 'KH_LN'
                    {
                    match(input,54,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getKH_LNEnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1510:2: ( ( 'OC' ) )
                    {
                    // InternalRailSL.g:1510:2: ( ( 'OC' ) )
                    // InternalRailSL.g:1511:3: ( 'OC' )
                    {
                     before(grammarAccess.getRailLineAccess().getOCEnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1512:3: ( 'OC' )
                    // InternalRailSL.g:1512:4: 'OC'
                    {
                    match(input,55,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getOCEnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1516:2: ( ( 'OC_LN' ) )
                    {
                    // InternalRailSL.g:1516:2: ( ( 'OC_LN' ) )
                    // InternalRailSL.g:1517:3: ( 'OC_LN' )
                    {
                     before(grammarAccess.getRailLineAccess().getOC_LNEnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1518:3: ( 'OC_LN' )
                    // InternalRailSL.g:1518:4: 'OC_LN'
                    {
                    match(input,56,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getOC_LNEnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:1522:2: ( ( 'IC' ) )
                    {
                    // InternalRailSL.g:1522:2: ( ( 'IC' ) )
                    // InternalRailSL.g:1523:3: ( 'IC' )
                    {
                     before(grammarAccess.getRailLineAccess().getICEnumLiteralDeclaration_4()); 
                    // InternalRailSL.g:1524:3: ( 'IC' )
                    // InternalRailSL.g:1524:4: 'IC'
                    {
                    match(input,57,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getICEnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:1528:2: ( ( 'IC_LN' ) )
                    {
                    // InternalRailSL.g:1528:2: ( ( 'IC_LN' ) )
                    // InternalRailSL.g:1529:3: ( 'IC_LN' )
                    {
                     before(grammarAccess.getRailLineAccess().getIC_LNEnumLiteralDeclaration_5()); 
                    // InternalRailSL.g:1530:3: ( 'IC_LN' )
                    // InternalRailSL.g:1530:4: 'IC_LN'
                    {
                    match(input,58,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getIC_LNEnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalRailSL.g:1534:2: ( ( 'OI' ) )
                    {
                    // InternalRailSL.g:1534:2: ( ( 'OI' ) )
                    // InternalRailSL.g:1535:3: ( 'OI' )
                    {
                     before(grammarAccess.getRailLineAccess().getOIEnumLiteralDeclaration_6()); 
                    // InternalRailSL.g:1536:3: ( 'OI' )
                    // InternalRailSL.g:1536:4: 'OI'
                    {
                    match(input,59,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getOIEnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalRailSL.g:1540:2: ( ( 'IO' ) )
                    {
                    // InternalRailSL.g:1540:2: ( ( 'IO' ) )
                    // InternalRailSL.g:1541:3: ( 'IO' )
                    {
                     before(grammarAccess.getRailLineAccess().getIOEnumLiteralDeclaration_7()); 
                    // InternalRailSL.g:1542:3: ( 'IO' )
                    // InternalRailSL.g:1542:4: 'IO'
                    {
                    match(input,60,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailLineAccess().getIOEnumLiteralDeclaration_7()); 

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
    // $ANTLR end "rule__RailLine__Alternatives"


    // $ANTLR start "rule__RailSegment__Alternatives"
    // InternalRailSL.g:1550:1: rule__RailSegment__Alternatives : ( ( ( 'KH_ST_0' ) ) | ( ( 'KH_ST_1' ) ) | ( ( 'KH_ST_2' ) ) | ( ( 'KH_ST_3' ) ) | ( ( 'KH_ST_4' ) ) | ( ( 'KH_ST_5' ) ) | ( ( 'KH_ST_6' ) ) | ( ( 'KH_LN_0' ) ) | ( ( 'KH_LN_1' ) ) | ( ( 'KH_LN_2' ) ) | ( ( 'KH_LN_3' ) ) | ( ( 'KH_LN_4' ) ) | ( ( 'KH_LN_5' ) ) | ( ( 'KH_LN_6' ) ) | ( ( 'KH_LN_7' ) ) | ( ( 'KH_LN_8' ) ) | ( ( 'KIO_LN_0' ) ) | ( ( 'KIO_LN_1' ) ) | ( ( 'OC_ST_0' ) ) | ( ( 'OC_ST_1' ) ) | ( ( 'OC_ST_2' ) ) | ( ( 'OC_ST_3' ) ) | ( ( 'OC_ST_4' ) ) | ( ( 'OC_LN_0' ) ) | ( ( 'OC_LN_1' ) ) | ( ( 'OC_LN_2' ) ) | ( ( 'OC_LN_3' ) ) | ( ( 'OC_LN_4' ) ) | ( ( 'OC_LN_5' ) ) | ( ( 'OC_JCT_0' ) ) | ( ( 'IC_JCT_0' ) ) | ( ( 'IC_LN_0' ) ) | ( ( 'IC_LN_1' ) ) | ( ( 'IC_LN_2' ) ) | ( ( 'IC_LN_3' ) ) | ( ( 'IC_LN_4' ) ) | ( ( 'IC_LN_5' ) ) | ( ( 'IC_ST_0' ) ) | ( ( 'IC_ST_1' ) ) | ( ( 'IC_ST_2' ) ) | ( ( 'IC_ST_3' ) ) | ( ( 'IC_ST_4' ) ) | ( ( 'IO_LN_0' ) ) | ( ( 'IO_LN_1' ) ) | ( ( 'IO_LN_2' ) ) | ( ( 'OI_LN_0' ) ) | ( ( 'OI_LN_1' ) ) | ( ( 'OI_LN_2' ) ) );
    public final void rule__RailSegment__Alternatives() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1554:1: ( ( ( 'KH_ST_0' ) ) | ( ( 'KH_ST_1' ) ) | ( ( 'KH_ST_2' ) ) | ( ( 'KH_ST_3' ) ) | ( ( 'KH_ST_4' ) ) | ( ( 'KH_ST_5' ) ) | ( ( 'KH_ST_6' ) ) | ( ( 'KH_LN_0' ) ) | ( ( 'KH_LN_1' ) ) | ( ( 'KH_LN_2' ) ) | ( ( 'KH_LN_3' ) ) | ( ( 'KH_LN_4' ) ) | ( ( 'KH_LN_5' ) ) | ( ( 'KH_LN_6' ) ) | ( ( 'KH_LN_7' ) ) | ( ( 'KH_LN_8' ) ) | ( ( 'KIO_LN_0' ) ) | ( ( 'KIO_LN_1' ) ) | ( ( 'OC_ST_0' ) ) | ( ( 'OC_ST_1' ) ) | ( ( 'OC_ST_2' ) ) | ( ( 'OC_ST_3' ) ) | ( ( 'OC_ST_4' ) ) | ( ( 'OC_LN_0' ) ) | ( ( 'OC_LN_1' ) ) | ( ( 'OC_LN_2' ) ) | ( ( 'OC_LN_3' ) ) | ( ( 'OC_LN_4' ) ) | ( ( 'OC_LN_5' ) ) | ( ( 'OC_JCT_0' ) ) | ( ( 'IC_JCT_0' ) ) | ( ( 'IC_LN_0' ) ) | ( ( 'IC_LN_1' ) ) | ( ( 'IC_LN_2' ) ) | ( ( 'IC_LN_3' ) ) | ( ( 'IC_LN_4' ) ) | ( ( 'IC_LN_5' ) ) | ( ( 'IC_ST_0' ) ) | ( ( 'IC_ST_1' ) ) | ( ( 'IC_ST_2' ) ) | ( ( 'IC_ST_3' ) ) | ( ( 'IC_ST_4' ) ) | ( ( 'IO_LN_0' ) ) | ( ( 'IO_LN_1' ) ) | ( ( 'IO_LN_2' ) ) | ( ( 'OI_LN_0' ) ) | ( ( 'OI_LN_1' ) ) | ( ( 'OI_LN_2' ) ) )
            int alt35=48;
            switch ( input.LA(1) ) {
            case 61:
                {
                alt35=1;
                }
                break;
            case 62:
                {
                alt35=2;
                }
                break;
            case 63:
                {
                alt35=3;
                }
                break;
            case 64:
                {
                alt35=4;
                }
                break;
            case 65:
                {
                alt35=5;
                }
                break;
            case 66:
                {
                alt35=6;
                }
                break;
            case 67:
                {
                alt35=7;
                }
                break;
            case 68:
                {
                alt35=8;
                }
                break;
            case 69:
                {
                alt35=9;
                }
                break;
            case 70:
                {
                alt35=10;
                }
                break;
            case 71:
                {
                alt35=11;
                }
                break;
            case 72:
                {
                alt35=12;
                }
                break;
            case 73:
                {
                alt35=13;
                }
                break;
            case 74:
                {
                alt35=14;
                }
                break;
            case 75:
                {
                alt35=15;
                }
                break;
            case 76:
                {
                alt35=16;
                }
                break;
            case 77:
                {
                alt35=17;
                }
                break;
            case 78:
                {
                alt35=18;
                }
                break;
            case 79:
                {
                alt35=19;
                }
                break;
            case 80:
                {
                alt35=20;
                }
                break;
            case 81:
                {
                alt35=21;
                }
                break;
            case 82:
                {
                alt35=22;
                }
                break;
            case 83:
                {
                alt35=23;
                }
                break;
            case 84:
                {
                alt35=24;
                }
                break;
            case 85:
                {
                alt35=25;
                }
                break;
            case 86:
                {
                alt35=26;
                }
                break;
            case 87:
                {
                alt35=27;
                }
                break;
            case 88:
                {
                alt35=28;
                }
                break;
            case 89:
                {
                alt35=29;
                }
                break;
            case 90:
                {
                alt35=30;
                }
                break;
            case 91:
                {
                alt35=31;
                }
                break;
            case 92:
                {
                alt35=32;
                }
                break;
            case 93:
                {
                alt35=33;
                }
                break;
            case 94:
                {
                alt35=34;
                }
                break;
            case 95:
                {
                alt35=35;
                }
                break;
            case 96:
                {
                alt35=36;
                }
                break;
            case 97:
                {
                alt35=37;
                }
                break;
            case 98:
                {
                alt35=38;
                }
                break;
            case 99:
                {
                alt35=39;
                }
                break;
            case 100:
                {
                alt35=40;
                }
                break;
            case 101:
                {
                alt35=41;
                }
                break;
            case 102:
                {
                alt35=42;
                }
                break;
            case 103:
                {
                alt35=43;
                }
                break;
            case 104:
                {
                alt35=44;
                }
                break;
            case 105:
                {
                alt35=45;
                }
                break;
            case 106:
                {
                alt35=46;
                }
                break;
            case 107:
                {
                alt35=47;
                }
                break;
            case 108:
                {
                alt35=48;
                }
                break;
            default:
                NoViableAltException nvae =
                    new NoViableAltException("", 35, 0, input);

                throw nvae;
            }

            switch (alt35) {
                case 1 :
                    // InternalRailSL.g:1555:2: ( ( 'KH_ST_0' ) )
                    {
                    // InternalRailSL.g:1555:2: ( ( 'KH_ST_0' ) )
                    // InternalRailSL.g:1556:3: ( 'KH_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0()); 
                    // InternalRailSL.g:1557:3: ( 'KH_ST_0' )
                    // InternalRailSL.g:1557:4: 'KH_ST_0'
                    {
                    match(input,61,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_0EnumLiteralDeclaration_0()); 

                    }


                    }
                    break;
                case 2 :
                    // InternalRailSL.g:1561:2: ( ( 'KH_ST_1' ) )
                    {
                    // InternalRailSL.g:1561:2: ( ( 'KH_ST_1' ) )
                    // InternalRailSL.g:1562:3: ( 'KH_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1()); 
                    // InternalRailSL.g:1563:3: ( 'KH_ST_1' )
                    // InternalRailSL.g:1563:4: 'KH_ST_1'
                    {
                    match(input,62,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_1EnumLiteralDeclaration_1()); 

                    }


                    }
                    break;
                case 3 :
                    // InternalRailSL.g:1567:2: ( ( 'KH_ST_2' ) )
                    {
                    // InternalRailSL.g:1567:2: ( ( 'KH_ST_2' ) )
                    // InternalRailSL.g:1568:3: ( 'KH_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2()); 
                    // InternalRailSL.g:1569:3: ( 'KH_ST_2' )
                    // InternalRailSL.g:1569:4: 'KH_ST_2'
                    {
                    match(input,63,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_2EnumLiteralDeclaration_2()); 

                    }


                    }
                    break;
                case 4 :
                    // InternalRailSL.g:1573:2: ( ( 'KH_ST_3' ) )
                    {
                    // InternalRailSL.g:1573:2: ( ( 'KH_ST_3' ) )
                    // InternalRailSL.g:1574:3: ( 'KH_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3()); 
                    // InternalRailSL.g:1575:3: ( 'KH_ST_3' )
                    // InternalRailSL.g:1575:4: 'KH_ST_3'
                    {
                    match(input,64,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_3EnumLiteralDeclaration_3()); 

                    }


                    }
                    break;
                case 5 :
                    // InternalRailSL.g:1579:2: ( ( 'KH_ST_4' ) )
                    {
                    // InternalRailSL.g:1579:2: ( ( 'KH_ST_4' ) )
                    // InternalRailSL.g:1580:3: ( 'KH_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4()); 
                    // InternalRailSL.g:1581:3: ( 'KH_ST_4' )
                    // InternalRailSL.g:1581:4: 'KH_ST_4'
                    {
                    match(input,65,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_4EnumLiteralDeclaration_4()); 

                    }


                    }
                    break;
                case 6 :
                    // InternalRailSL.g:1585:2: ( ( 'KH_ST_5' ) )
                    {
                    // InternalRailSL.g:1585:2: ( ( 'KH_ST_5' ) )
                    // InternalRailSL.g:1586:3: ( 'KH_ST_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5()); 
                    // InternalRailSL.g:1587:3: ( 'KH_ST_5' )
                    // InternalRailSL.g:1587:4: 'KH_ST_5'
                    {
                    match(input,66,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_5EnumLiteralDeclaration_5()); 

                    }


                    }
                    break;
                case 7 :
                    // InternalRailSL.g:1591:2: ( ( 'KH_ST_6' ) )
                    {
                    // InternalRailSL.g:1591:2: ( ( 'KH_ST_6' ) )
                    // InternalRailSL.g:1592:3: ( 'KH_ST_6' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6()); 
                    // InternalRailSL.g:1593:3: ( 'KH_ST_6' )
                    // InternalRailSL.g:1593:4: 'KH_ST_6'
                    {
                    match(input,67,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_ST_6EnumLiteralDeclaration_6()); 

                    }


                    }
                    break;
                case 8 :
                    // InternalRailSL.g:1597:2: ( ( 'KH_LN_0' ) )
                    {
                    // InternalRailSL.g:1597:2: ( ( 'KH_LN_0' ) )
                    // InternalRailSL.g:1598:3: ( 'KH_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7()); 
                    // InternalRailSL.g:1599:3: ( 'KH_LN_0' )
                    // InternalRailSL.g:1599:4: 'KH_LN_0'
                    {
                    match(input,68,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_0EnumLiteralDeclaration_7()); 

                    }


                    }
                    break;
                case 9 :
                    // InternalRailSL.g:1603:2: ( ( 'KH_LN_1' ) )
                    {
                    // InternalRailSL.g:1603:2: ( ( 'KH_LN_1' ) )
                    // InternalRailSL.g:1604:3: ( 'KH_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8()); 
                    // InternalRailSL.g:1605:3: ( 'KH_LN_1' )
                    // InternalRailSL.g:1605:4: 'KH_LN_1'
                    {
                    match(input,69,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_1EnumLiteralDeclaration_8()); 

                    }


                    }
                    break;
                case 10 :
                    // InternalRailSL.g:1609:2: ( ( 'KH_LN_2' ) )
                    {
                    // InternalRailSL.g:1609:2: ( ( 'KH_LN_2' ) )
                    // InternalRailSL.g:1610:3: ( 'KH_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9()); 
                    // InternalRailSL.g:1611:3: ( 'KH_LN_2' )
                    // InternalRailSL.g:1611:4: 'KH_LN_2'
                    {
                    match(input,70,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_2EnumLiteralDeclaration_9()); 

                    }


                    }
                    break;
                case 11 :
                    // InternalRailSL.g:1615:2: ( ( 'KH_LN_3' ) )
                    {
                    // InternalRailSL.g:1615:2: ( ( 'KH_LN_3' ) )
                    // InternalRailSL.g:1616:3: ( 'KH_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10()); 
                    // InternalRailSL.g:1617:3: ( 'KH_LN_3' )
                    // InternalRailSL.g:1617:4: 'KH_LN_3'
                    {
                    match(input,71,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_3EnumLiteralDeclaration_10()); 

                    }


                    }
                    break;
                case 12 :
                    // InternalRailSL.g:1621:2: ( ( 'KH_LN_4' ) )
                    {
                    // InternalRailSL.g:1621:2: ( ( 'KH_LN_4' ) )
                    // InternalRailSL.g:1622:3: ( 'KH_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11()); 
                    // InternalRailSL.g:1623:3: ( 'KH_LN_4' )
                    // InternalRailSL.g:1623:4: 'KH_LN_4'
                    {
                    match(input,72,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_4EnumLiteralDeclaration_11()); 

                    }


                    }
                    break;
                case 13 :
                    // InternalRailSL.g:1627:2: ( ( 'KH_LN_5' ) )
                    {
                    // InternalRailSL.g:1627:2: ( ( 'KH_LN_5' ) )
                    // InternalRailSL.g:1628:3: ( 'KH_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12()); 
                    // InternalRailSL.g:1629:3: ( 'KH_LN_5' )
                    // InternalRailSL.g:1629:4: 'KH_LN_5'
                    {
                    match(input,73,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_5EnumLiteralDeclaration_12()); 

                    }


                    }
                    break;
                case 14 :
                    // InternalRailSL.g:1633:2: ( ( 'KH_LN_6' ) )
                    {
                    // InternalRailSL.g:1633:2: ( ( 'KH_LN_6' ) )
                    // InternalRailSL.g:1634:3: ( 'KH_LN_6' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13()); 
                    // InternalRailSL.g:1635:3: ( 'KH_LN_6' )
                    // InternalRailSL.g:1635:4: 'KH_LN_6'
                    {
                    match(input,74,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_6EnumLiteralDeclaration_13()); 

                    }


                    }
                    break;
                case 15 :
                    // InternalRailSL.g:1639:2: ( ( 'KH_LN_7' ) )
                    {
                    // InternalRailSL.g:1639:2: ( ( 'KH_LN_7' ) )
                    // InternalRailSL.g:1640:3: ( 'KH_LN_7' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14()); 
                    // InternalRailSL.g:1641:3: ( 'KH_LN_7' )
                    // InternalRailSL.g:1641:4: 'KH_LN_7'
                    {
                    match(input,75,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_7EnumLiteralDeclaration_14()); 

                    }


                    }
                    break;
                case 16 :
                    // InternalRailSL.g:1645:2: ( ( 'KH_LN_8' ) )
                    {
                    // InternalRailSL.g:1645:2: ( ( 'KH_LN_8' ) )
                    // InternalRailSL.g:1646:3: ( 'KH_LN_8' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15()); 
                    // InternalRailSL.g:1647:3: ( 'KH_LN_8' )
                    // InternalRailSL.g:1647:4: 'KH_LN_8'
                    {
                    match(input,76,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKH_LN_8EnumLiteralDeclaration_15()); 

                    }


                    }
                    break;
                case 17 :
                    // InternalRailSL.g:1651:2: ( ( 'KIO_LN_0' ) )
                    {
                    // InternalRailSL.g:1651:2: ( ( 'KIO_LN_0' ) )
                    // InternalRailSL.g:1652:3: ( 'KIO_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16()); 
                    // InternalRailSL.g:1653:3: ( 'KIO_LN_0' )
                    // InternalRailSL.g:1653:4: 'KIO_LN_0'
                    {
                    match(input,77,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKIO_LN_0EnumLiteralDeclaration_16()); 

                    }


                    }
                    break;
                case 18 :
                    // InternalRailSL.g:1657:2: ( ( 'KIO_LN_1' ) )
                    {
                    // InternalRailSL.g:1657:2: ( ( 'KIO_LN_1' ) )
                    // InternalRailSL.g:1658:3: ( 'KIO_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17()); 
                    // InternalRailSL.g:1659:3: ( 'KIO_LN_1' )
                    // InternalRailSL.g:1659:4: 'KIO_LN_1'
                    {
                    match(input,78,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getKIO_LN_1EnumLiteralDeclaration_17()); 

                    }


                    }
                    break;
                case 19 :
                    // InternalRailSL.g:1663:2: ( ( 'OC_ST_0' ) )
                    {
                    // InternalRailSL.g:1663:2: ( ( 'OC_ST_0' ) )
                    // InternalRailSL.g:1664:3: ( 'OC_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18()); 
                    // InternalRailSL.g:1665:3: ( 'OC_ST_0' )
                    // InternalRailSL.g:1665:4: 'OC_ST_0'
                    {
                    match(input,79,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_0EnumLiteralDeclaration_18()); 

                    }


                    }
                    break;
                case 20 :
                    // InternalRailSL.g:1669:2: ( ( 'OC_ST_1' ) )
                    {
                    // InternalRailSL.g:1669:2: ( ( 'OC_ST_1' ) )
                    // InternalRailSL.g:1670:3: ( 'OC_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19()); 
                    // InternalRailSL.g:1671:3: ( 'OC_ST_1' )
                    // InternalRailSL.g:1671:4: 'OC_ST_1'
                    {
                    match(input,80,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_1EnumLiteralDeclaration_19()); 

                    }


                    }
                    break;
                case 21 :
                    // InternalRailSL.g:1675:2: ( ( 'OC_ST_2' ) )
                    {
                    // InternalRailSL.g:1675:2: ( ( 'OC_ST_2' ) )
                    // InternalRailSL.g:1676:3: ( 'OC_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20()); 
                    // InternalRailSL.g:1677:3: ( 'OC_ST_2' )
                    // InternalRailSL.g:1677:4: 'OC_ST_2'
                    {
                    match(input,81,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_2EnumLiteralDeclaration_20()); 

                    }


                    }
                    break;
                case 22 :
                    // InternalRailSL.g:1681:2: ( ( 'OC_ST_3' ) )
                    {
                    // InternalRailSL.g:1681:2: ( ( 'OC_ST_3' ) )
                    // InternalRailSL.g:1682:3: ( 'OC_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21()); 
                    // InternalRailSL.g:1683:3: ( 'OC_ST_3' )
                    // InternalRailSL.g:1683:4: 'OC_ST_3'
                    {
                    match(input,82,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_3EnumLiteralDeclaration_21()); 

                    }


                    }
                    break;
                case 23 :
                    // InternalRailSL.g:1687:2: ( ( 'OC_ST_4' ) )
                    {
                    // InternalRailSL.g:1687:2: ( ( 'OC_ST_4' ) )
                    // InternalRailSL.g:1688:3: ( 'OC_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22()); 
                    // InternalRailSL.g:1689:3: ( 'OC_ST_4' )
                    // InternalRailSL.g:1689:4: 'OC_ST_4'
                    {
                    match(input,83,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_ST_4EnumLiteralDeclaration_22()); 

                    }


                    }
                    break;
                case 24 :
                    // InternalRailSL.g:1693:2: ( ( 'OC_LN_0' ) )
                    {
                    // InternalRailSL.g:1693:2: ( ( 'OC_LN_0' ) )
                    // InternalRailSL.g:1694:3: ( 'OC_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23()); 
                    // InternalRailSL.g:1695:3: ( 'OC_LN_0' )
                    // InternalRailSL.g:1695:4: 'OC_LN_0'
                    {
                    match(input,84,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_0EnumLiteralDeclaration_23()); 

                    }


                    }
                    break;
                case 25 :
                    // InternalRailSL.g:1699:2: ( ( 'OC_LN_1' ) )
                    {
                    // InternalRailSL.g:1699:2: ( ( 'OC_LN_1' ) )
                    // InternalRailSL.g:1700:3: ( 'OC_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24()); 
                    // InternalRailSL.g:1701:3: ( 'OC_LN_1' )
                    // InternalRailSL.g:1701:4: 'OC_LN_1'
                    {
                    match(input,85,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_1EnumLiteralDeclaration_24()); 

                    }


                    }
                    break;
                case 26 :
                    // InternalRailSL.g:1705:2: ( ( 'OC_LN_2' ) )
                    {
                    // InternalRailSL.g:1705:2: ( ( 'OC_LN_2' ) )
                    // InternalRailSL.g:1706:3: ( 'OC_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25()); 
                    // InternalRailSL.g:1707:3: ( 'OC_LN_2' )
                    // InternalRailSL.g:1707:4: 'OC_LN_2'
                    {
                    match(input,86,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_2EnumLiteralDeclaration_25()); 

                    }


                    }
                    break;
                case 27 :
                    // InternalRailSL.g:1711:2: ( ( 'OC_LN_3' ) )
                    {
                    // InternalRailSL.g:1711:2: ( ( 'OC_LN_3' ) )
                    // InternalRailSL.g:1712:3: ( 'OC_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26()); 
                    // InternalRailSL.g:1713:3: ( 'OC_LN_3' )
                    // InternalRailSL.g:1713:4: 'OC_LN_3'
                    {
                    match(input,87,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_3EnumLiteralDeclaration_26()); 

                    }


                    }
                    break;
                case 28 :
                    // InternalRailSL.g:1717:2: ( ( 'OC_LN_4' ) )
                    {
                    // InternalRailSL.g:1717:2: ( ( 'OC_LN_4' ) )
                    // InternalRailSL.g:1718:3: ( 'OC_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27()); 
                    // InternalRailSL.g:1719:3: ( 'OC_LN_4' )
                    // InternalRailSL.g:1719:4: 'OC_LN_4'
                    {
                    match(input,88,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_4EnumLiteralDeclaration_27()); 

                    }


                    }
                    break;
                case 29 :
                    // InternalRailSL.g:1723:2: ( ( 'OC_LN_5' ) )
                    {
                    // InternalRailSL.g:1723:2: ( ( 'OC_LN_5' ) )
                    // InternalRailSL.g:1724:3: ( 'OC_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28()); 
                    // InternalRailSL.g:1725:3: ( 'OC_LN_5' )
                    // InternalRailSL.g:1725:4: 'OC_LN_5'
                    {
                    match(input,89,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_LN_5EnumLiteralDeclaration_28()); 

                    }


                    }
                    break;
                case 30 :
                    // InternalRailSL.g:1729:2: ( ( 'OC_JCT_0' ) )
                    {
                    // InternalRailSL.g:1729:2: ( ( 'OC_JCT_0' ) )
                    // InternalRailSL.g:1730:3: ( 'OC_JCT_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29()); 
                    // InternalRailSL.g:1731:3: ( 'OC_JCT_0' )
                    // InternalRailSL.g:1731:4: 'OC_JCT_0'
                    {
                    match(input,90,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOC_JCT_0EnumLiteralDeclaration_29()); 

                    }


                    }
                    break;
                case 31 :
                    // InternalRailSL.g:1735:2: ( ( 'IC_JCT_0' ) )
                    {
                    // InternalRailSL.g:1735:2: ( ( 'IC_JCT_0' ) )
                    // InternalRailSL.g:1736:3: ( 'IC_JCT_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30()); 
                    // InternalRailSL.g:1737:3: ( 'IC_JCT_0' )
                    // InternalRailSL.g:1737:4: 'IC_JCT_0'
                    {
                    match(input,91,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_JCT_0EnumLiteralDeclaration_30()); 

                    }


                    }
                    break;
                case 32 :
                    // InternalRailSL.g:1741:2: ( ( 'IC_LN_0' ) )
                    {
                    // InternalRailSL.g:1741:2: ( ( 'IC_LN_0' ) )
                    // InternalRailSL.g:1742:3: ( 'IC_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31()); 
                    // InternalRailSL.g:1743:3: ( 'IC_LN_0' )
                    // InternalRailSL.g:1743:4: 'IC_LN_0'
                    {
                    match(input,92,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_0EnumLiteralDeclaration_31()); 

                    }


                    }
                    break;
                case 33 :
                    // InternalRailSL.g:1747:2: ( ( 'IC_LN_1' ) )
                    {
                    // InternalRailSL.g:1747:2: ( ( 'IC_LN_1' ) )
                    // InternalRailSL.g:1748:3: ( 'IC_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32()); 
                    // InternalRailSL.g:1749:3: ( 'IC_LN_1' )
                    // InternalRailSL.g:1749:4: 'IC_LN_1'
                    {
                    match(input,93,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_1EnumLiteralDeclaration_32()); 

                    }


                    }
                    break;
                case 34 :
                    // InternalRailSL.g:1753:2: ( ( 'IC_LN_2' ) )
                    {
                    // InternalRailSL.g:1753:2: ( ( 'IC_LN_2' ) )
                    // InternalRailSL.g:1754:3: ( 'IC_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33()); 
                    // InternalRailSL.g:1755:3: ( 'IC_LN_2' )
                    // InternalRailSL.g:1755:4: 'IC_LN_2'
                    {
                    match(input,94,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_2EnumLiteralDeclaration_33()); 

                    }


                    }
                    break;
                case 35 :
                    // InternalRailSL.g:1759:2: ( ( 'IC_LN_3' ) )
                    {
                    // InternalRailSL.g:1759:2: ( ( 'IC_LN_3' ) )
                    // InternalRailSL.g:1760:3: ( 'IC_LN_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34()); 
                    // InternalRailSL.g:1761:3: ( 'IC_LN_3' )
                    // InternalRailSL.g:1761:4: 'IC_LN_3'
                    {
                    match(input,95,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_3EnumLiteralDeclaration_34()); 

                    }


                    }
                    break;
                case 36 :
                    // InternalRailSL.g:1765:2: ( ( 'IC_LN_4' ) )
                    {
                    // InternalRailSL.g:1765:2: ( ( 'IC_LN_4' ) )
                    // InternalRailSL.g:1766:3: ( 'IC_LN_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35()); 
                    // InternalRailSL.g:1767:3: ( 'IC_LN_4' )
                    // InternalRailSL.g:1767:4: 'IC_LN_4'
                    {
                    match(input,96,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_4EnumLiteralDeclaration_35()); 

                    }


                    }
                    break;
                case 37 :
                    // InternalRailSL.g:1771:2: ( ( 'IC_LN_5' ) )
                    {
                    // InternalRailSL.g:1771:2: ( ( 'IC_LN_5' ) )
                    // InternalRailSL.g:1772:3: ( 'IC_LN_5' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36()); 
                    // InternalRailSL.g:1773:3: ( 'IC_LN_5' )
                    // InternalRailSL.g:1773:4: 'IC_LN_5'
                    {
                    match(input,97,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_LN_5EnumLiteralDeclaration_36()); 

                    }


                    }
                    break;
                case 38 :
                    // InternalRailSL.g:1777:2: ( ( 'IC_ST_0' ) )
                    {
                    // InternalRailSL.g:1777:2: ( ( 'IC_ST_0' ) )
                    // InternalRailSL.g:1778:3: ( 'IC_ST_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37()); 
                    // InternalRailSL.g:1779:3: ( 'IC_ST_0' )
                    // InternalRailSL.g:1779:4: 'IC_ST_0'
                    {
                    match(input,98,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_0EnumLiteralDeclaration_37()); 

                    }


                    }
                    break;
                case 39 :
                    // InternalRailSL.g:1783:2: ( ( 'IC_ST_1' ) )
                    {
                    // InternalRailSL.g:1783:2: ( ( 'IC_ST_1' ) )
                    // InternalRailSL.g:1784:3: ( 'IC_ST_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38()); 
                    // InternalRailSL.g:1785:3: ( 'IC_ST_1' )
                    // InternalRailSL.g:1785:4: 'IC_ST_1'
                    {
                    match(input,99,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_1EnumLiteralDeclaration_38()); 

                    }


                    }
                    break;
                case 40 :
                    // InternalRailSL.g:1789:2: ( ( 'IC_ST_2' ) )
                    {
                    // InternalRailSL.g:1789:2: ( ( 'IC_ST_2' ) )
                    // InternalRailSL.g:1790:3: ( 'IC_ST_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39()); 
                    // InternalRailSL.g:1791:3: ( 'IC_ST_2' )
                    // InternalRailSL.g:1791:4: 'IC_ST_2'
                    {
                    match(input,100,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_2EnumLiteralDeclaration_39()); 

                    }


                    }
                    break;
                case 41 :
                    // InternalRailSL.g:1795:2: ( ( 'IC_ST_3' ) )
                    {
                    // InternalRailSL.g:1795:2: ( ( 'IC_ST_3' ) )
                    // InternalRailSL.g:1796:3: ( 'IC_ST_3' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40()); 
                    // InternalRailSL.g:1797:3: ( 'IC_ST_3' )
                    // InternalRailSL.g:1797:4: 'IC_ST_3'
                    {
                    match(input,101,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_3EnumLiteralDeclaration_40()); 

                    }


                    }
                    break;
                case 42 :
                    // InternalRailSL.g:1801:2: ( ( 'IC_ST_4' ) )
                    {
                    // InternalRailSL.g:1801:2: ( ( 'IC_ST_4' ) )
                    // InternalRailSL.g:1802:3: ( 'IC_ST_4' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41()); 
                    // InternalRailSL.g:1803:3: ( 'IC_ST_4' )
                    // InternalRailSL.g:1803:4: 'IC_ST_4'
                    {
                    match(input,102,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIC_ST_4EnumLiteralDeclaration_41()); 

                    }


                    }
                    break;
                case 43 :
                    // InternalRailSL.g:1807:2: ( ( 'IO_LN_0' ) )
                    {
                    // InternalRailSL.g:1807:2: ( ( 'IO_LN_0' ) )
                    // InternalRailSL.g:1808:3: ( 'IO_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42()); 
                    // InternalRailSL.g:1809:3: ( 'IO_LN_0' )
                    // InternalRailSL.g:1809:4: 'IO_LN_0'
                    {
                    match(input,103,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_0EnumLiteralDeclaration_42()); 

                    }


                    }
                    break;
                case 44 :
                    // InternalRailSL.g:1813:2: ( ( 'IO_LN_1' ) )
                    {
                    // InternalRailSL.g:1813:2: ( ( 'IO_LN_1' ) )
                    // InternalRailSL.g:1814:3: ( 'IO_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43()); 
                    // InternalRailSL.g:1815:3: ( 'IO_LN_1' )
                    // InternalRailSL.g:1815:4: 'IO_LN_1'
                    {
                    match(input,104,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_1EnumLiteralDeclaration_43()); 

                    }


                    }
                    break;
                case 45 :
                    // InternalRailSL.g:1819:2: ( ( 'IO_LN_2' ) )
                    {
                    // InternalRailSL.g:1819:2: ( ( 'IO_LN_2' ) )
                    // InternalRailSL.g:1820:3: ( 'IO_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44()); 
                    // InternalRailSL.g:1821:3: ( 'IO_LN_2' )
                    // InternalRailSL.g:1821:4: 'IO_LN_2'
                    {
                    match(input,105,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getIO_LN_2EnumLiteralDeclaration_44()); 

                    }


                    }
                    break;
                case 46 :
                    // InternalRailSL.g:1825:2: ( ( 'OI_LN_0' ) )
                    {
                    // InternalRailSL.g:1825:2: ( ( 'OI_LN_0' ) )
                    // InternalRailSL.g:1826:3: ( 'OI_LN_0' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45()); 
                    // InternalRailSL.g:1827:3: ( 'OI_LN_0' )
                    // InternalRailSL.g:1827:4: 'OI_LN_0'
                    {
                    match(input,106,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOI_LN_0EnumLiteralDeclaration_45()); 

                    }


                    }
                    break;
                case 47 :
                    // InternalRailSL.g:1831:2: ( ( 'OI_LN_1' ) )
                    {
                    // InternalRailSL.g:1831:2: ( ( 'OI_LN_1' ) )
                    // InternalRailSL.g:1832:3: ( 'OI_LN_1' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46()); 
                    // InternalRailSL.g:1833:3: ( 'OI_LN_1' )
                    // InternalRailSL.g:1833:4: 'OI_LN_1'
                    {
                    match(input,107,FOLLOW_2); 

                    }

                     after(grammarAccess.getRailSegmentAccess().getOI_LN_1EnumLiteralDeclaration_46()); 

                    }


                    }
                    break;
                case 48 :
                    // InternalRailSL.g:1837:2: ( ( 'OI_LN_2' ) )
                    {
                    // InternalRailSL.g:1837:2: ( ( 'OI_LN_2' ) )
                    // InternalRailSL.g:1838:3: ( 'OI_LN_2' )
                    {
                     before(grammarAccess.getRailSegmentAccess().getOI_LN_2EnumLiteralDeclaration_47()); 
                    // InternalRailSL.g:1839:3: ( 'OI_LN_2' )
                    // InternalRailSL.g:1839:4: 'OI_LN_2'
                    {
                    match(input,108,FOLLOW_2); 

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
    // InternalRailSL.g:1847:1: rule__Block__Group__0 : rule__Block__Group__0__Impl rule__Block__Group__1 ;
    public final void rule__Block__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1851:1: ( rule__Block__Group__0__Impl rule__Block__Group__1 )
            // InternalRailSL.g:1852:2: rule__Block__Group__0__Impl rule__Block__Group__1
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
    // InternalRailSL.g:1859:1: rule__Block__Group__0__Impl : ( ( rule__Block__Alternatives_0 ) ) ;
    public final void rule__Block__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1863:1: ( ( ( rule__Block__Alternatives_0 ) ) )
            // InternalRailSL.g:1864:1: ( ( rule__Block__Alternatives_0 ) )
            {
            // InternalRailSL.g:1864:1: ( ( rule__Block__Alternatives_0 ) )
            // InternalRailSL.g:1865:2: ( rule__Block__Alternatives_0 )
            {
             before(grammarAccess.getBlockAccess().getAlternatives_0()); 
            // InternalRailSL.g:1866:2: ( rule__Block__Alternatives_0 )
            // InternalRailSL.g:1866:3: rule__Block__Alternatives_0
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
    // InternalRailSL.g:1874:1: rule__Block__Group__1 : rule__Block__Group__1__Impl rule__Block__Group__2 ;
    public final void rule__Block__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1878:1: ( rule__Block__Group__1__Impl rule__Block__Group__2 )
            // InternalRailSL.g:1879:2: rule__Block__Group__1__Impl rule__Block__Group__2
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
    // InternalRailSL.g:1886:1: rule__Block__Group__1__Impl : ( ':' ) ;
    public final void rule__Block__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1890:1: ( ( ':' ) )
            // InternalRailSL.g:1891:1: ( ':' )
            {
            // InternalRailSL.g:1891:1: ( ':' )
            // InternalRailSL.g:1892:2: ':'
            {
             before(grammarAccess.getBlockAccess().getColonKeyword_1()); 
            match(input,109,FOLLOW_2); 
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
    // InternalRailSL.g:1901:1: rule__Block__Group__2 : rule__Block__Group__2__Impl rule__Block__Group__3 ;
    public final void rule__Block__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1905:1: ( rule__Block__Group__2__Impl rule__Block__Group__3 )
            // InternalRailSL.g:1906:2: rule__Block__Group__2__Impl rule__Block__Group__3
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
    // InternalRailSL.g:1913:1: rule__Block__Group__2__Impl : ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) ) ;
    public final void rule__Block__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1917:1: ( ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) ) )
            // InternalRailSL.g:1918:1: ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) )
            {
            // InternalRailSL.g:1918:1: ( ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* ) )
            // InternalRailSL.g:1919:2: ( ( rule__Block__StatementsAssignment_2 ) ) ( ( rule__Block__StatementsAssignment_2 )* )
            {
            // InternalRailSL.g:1919:2: ( ( rule__Block__StatementsAssignment_2 ) )
            // InternalRailSL.g:1920:3: ( rule__Block__StatementsAssignment_2 )
            {
             before(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 
            // InternalRailSL.g:1921:3: ( rule__Block__StatementsAssignment_2 )
            // InternalRailSL.g:1921:4: rule__Block__StatementsAssignment_2
            {
            pushFollow(FOLLOW_6);
            rule__Block__StatementsAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 

            }

            // InternalRailSL.g:1924:2: ( ( rule__Block__StatementsAssignment_2 )* )
            // InternalRailSL.g:1925:3: ( rule__Block__StatementsAssignment_2 )*
            {
             before(grammarAccess.getBlockAccess().getStatementsAssignment_2()); 
            // InternalRailSL.g:1926:3: ( rule__Block__StatementsAssignment_2 )*
            loop36:
            do {
                int alt36=2;
                int LA36_0 = input.LA(1);

                if ( ((LA36_0>=12 && LA36_0<=13)||(LA36_0>=16 && LA36_0<=17)||(LA36_0>=20 && LA36_0<=21)||(LA36_0>=24 && LA36_0<=25)||(LA36_0>=28 && LA36_0<=29)||(LA36_0>=39 && LA36_0<=46)) ) {
                    alt36=1;
                }


                switch (alt36) {
            	case 1 :
            	    // InternalRailSL.g:1926:4: rule__Block__StatementsAssignment_2
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__Block__StatementsAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop36;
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
    // InternalRailSL.g:1935:1: rule__Block__Group__3 : rule__Block__Group__3__Impl rule__Block__Group__4 ;
    public final void rule__Block__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1939:1: ( rule__Block__Group__3__Impl rule__Block__Group__4 )
            // InternalRailSL.g:1940:2: rule__Block__Group__3__Impl rule__Block__Group__4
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
    // InternalRailSL.g:1947:1: rule__Block__Group__3__Impl : ( ruleBlockEnd ) ;
    public final void rule__Block__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1951:1: ( ( ruleBlockEnd ) )
            // InternalRailSL.g:1952:1: ( ruleBlockEnd )
            {
            // InternalRailSL.g:1952:1: ( ruleBlockEnd )
            // InternalRailSL.g:1953:2: ruleBlockEnd
            {
             before(grammarAccess.getBlockAccess().getBlockEndParserRuleCall_3()); 
            pushFollow(FOLLOW_2);
            ruleBlockEnd();

            state._fsp--;

             after(grammarAccess.getBlockAccess().getBlockEndParserRuleCall_3()); 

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
    // InternalRailSL.g:1962:1: rule__Block__Group__4 : rule__Block__Group__4__Impl ;
    public final void rule__Block__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1966:1: ( rule__Block__Group__4__Impl )
            // InternalRailSL.g:1967:2: rule__Block__Group__4__Impl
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
    // InternalRailSL.g:1973:1: rule__Block__Group__4__Impl : ( '.' ) ;
    public final void rule__Block__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1977:1: ( ( '.' ) )
            // InternalRailSL.g:1978:1: ( '.' )
            {
            // InternalRailSL.g:1978:1: ( '.' )
            // InternalRailSL.g:1979:2: '.'
            {
             before(grammarAccess.getBlockAccess().getFullStopKeyword_4()); 
            match(input,110,FOLLOW_2); 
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


    // $ANTLR start "rule__LineStatement__Group__0"
    // InternalRailSL.g:1989:1: rule__LineStatement__Group__0 : rule__LineStatement__Group__0__Impl rule__LineStatement__Group__1 ;
    public final void rule__LineStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:1993:1: ( rule__LineStatement__Group__0__Impl rule__LineStatement__Group__1 )
            // InternalRailSL.g:1994:2: rule__LineStatement__Group__0__Impl rule__LineStatement__Group__1
            {
            pushFollow(FOLLOW_8);
            rule__LineStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__1();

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
    // $ANTLR end "rule__LineStatement__Group__0"


    // $ANTLR start "rule__LineStatement__Group__0__Impl"
    // InternalRailSL.g:2001:1: rule__LineStatement__Group__0__Impl : ( ( rule__LineStatement__Alternatives_0 ) ) ;
    public final void rule__LineStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2005:1: ( ( ( rule__LineStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2006:1: ( ( rule__LineStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2006:1: ( ( rule__LineStatement__Alternatives_0 ) )
            // InternalRailSL.g:2007:2: ( rule__LineStatement__Alternatives_0 )
            {
             before(grammarAccess.getLineStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2008:2: ( rule__LineStatement__Alternatives_0 )
            // InternalRailSL.g:2008:3: rule__LineStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getAlternatives_0()); 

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
    // $ANTLR end "rule__LineStatement__Group__0__Impl"


    // $ANTLR start "rule__LineStatement__Group__1"
    // InternalRailSL.g:2016:1: rule__LineStatement__Group__1 : rule__LineStatement__Group__1__Impl rule__LineStatement__Group__2 ;
    public final void rule__LineStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2020:1: ( rule__LineStatement__Group__1__Impl rule__LineStatement__Group__2 )
            // InternalRailSL.g:2021:2: rule__LineStatement__Group__1__Impl rule__LineStatement__Group__2
            {
            pushFollow(FOLLOW_9);
            rule__LineStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__2();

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
    // $ANTLR end "rule__LineStatement__Group__1"


    // $ANTLR start "rule__LineStatement__Group__1__Impl"
    // InternalRailSL.g:2028:1: rule__LineStatement__Group__1__Impl : ( 'line' ) ;
    public final void rule__LineStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2032:1: ( ( 'line' ) )
            // InternalRailSL.g:2033:1: ( 'line' )
            {
            // InternalRailSL.g:2033:1: ( 'line' )
            // InternalRailSL.g:2034:2: 'line'
            {
             before(grammarAccess.getLineStatementAccess().getLineKeyword_1()); 
            match(input,111,FOLLOW_2); 
             after(grammarAccess.getLineStatementAccess().getLineKeyword_1()); 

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
    // $ANTLR end "rule__LineStatement__Group__1__Impl"


    // $ANTLR start "rule__LineStatement__Group__2"
    // InternalRailSL.g:2043:1: rule__LineStatement__Group__2 : rule__LineStatement__Group__2__Impl rule__LineStatement__Group__3 ;
    public final void rule__LineStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2047:1: ( rule__LineStatement__Group__2__Impl rule__LineStatement__Group__3 )
            // InternalRailSL.g:2048:2: rule__LineStatement__Group__2__Impl rule__LineStatement__Group__3
            {
            pushFollow(FOLLOW_10);
            rule__LineStatement__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__3();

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
    // $ANTLR end "rule__LineStatement__Group__2"


    // $ANTLR start "rule__LineStatement__Group__2__Impl"
    // InternalRailSL.g:2055:1: rule__LineStatement__Group__2__Impl : ( ( rule__LineStatement__RailLinesAssignment_2 ) ) ;
    public final void rule__LineStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2059:1: ( ( ( rule__LineStatement__RailLinesAssignment_2 ) ) )
            // InternalRailSL.g:2060:1: ( ( rule__LineStatement__RailLinesAssignment_2 ) )
            {
            // InternalRailSL.g:2060:1: ( ( rule__LineStatement__RailLinesAssignment_2 ) )
            // InternalRailSL.g:2061:2: ( rule__LineStatement__RailLinesAssignment_2 )
            {
             before(grammarAccess.getLineStatementAccess().getRailLinesAssignment_2()); 
            // InternalRailSL.g:2062:2: ( rule__LineStatement__RailLinesAssignment_2 )
            // InternalRailSL.g:2062:3: rule__LineStatement__RailLinesAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__RailLinesAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getRailLinesAssignment_2()); 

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
    // $ANTLR end "rule__LineStatement__Group__2__Impl"


    // $ANTLR start "rule__LineStatement__Group__3"
    // InternalRailSL.g:2070:1: rule__LineStatement__Group__3 : rule__LineStatement__Group__3__Impl rule__LineStatement__Group__4 ;
    public final void rule__LineStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2074:1: ( rule__LineStatement__Group__3__Impl rule__LineStatement__Group__4 )
            // InternalRailSL.g:2075:2: rule__LineStatement__Group__3__Impl rule__LineStatement__Group__4
            {
            pushFollow(FOLLOW_10);
            rule__LineStatement__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__4();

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
    // $ANTLR end "rule__LineStatement__Group__3"


    // $ANTLR start "rule__LineStatement__Group__3__Impl"
    // InternalRailSL.g:2082:1: rule__LineStatement__Group__3__Impl : ( ( rule__LineStatement__Group_3__0 )* ) ;
    public final void rule__LineStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2086:1: ( ( ( rule__LineStatement__Group_3__0 )* ) )
            // InternalRailSL.g:2087:1: ( ( rule__LineStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:2087:1: ( ( rule__LineStatement__Group_3__0 )* )
            // InternalRailSL.g:2088:2: ( rule__LineStatement__Group_3__0 )*
            {
             before(grammarAccess.getLineStatementAccess().getGroup_3()); 
            // InternalRailSL.g:2089:2: ( rule__LineStatement__Group_3__0 )*
            loop37:
            do {
                int alt37=2;
                int LA37_0 = input.LA(1);

                if ( ((LA37_0>=18 && LA37_0<=19)) ) {
                    alt37=1;
                }


                switch (alt37) {
            	case 1 :
            	    // InternalRailSL.g:2089:3: rule__LineStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__LineStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop37;
                }
            } while (true);

             after(grammarAccess.getLineStatementAccess().getGroup_3()); 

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
    // $ANTLR end "rule__LineStatement__Group__3__Impl"


    // $ANTLR start "rule__LineStatement__Group__4"
    // InternalRailSL.g:2097:1: rule__LineStatement__Group__4 : rule__LineStatement__Group__4__Impl rule__LineStatement__Group__5 ;
    public final void rule__LineStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2101:1: ( rule__LineStatement__Group__4__Impl rule__LineStatement__Group__5 )
            // InternalRailSL.g:2102:2: rule__LineStatement__Group__4__Impl rule__LineStatement__Group__5
            {
            pushFollow(FOLLOW_12);
            rule__LineStatement__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__5();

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
    // $ANTLR end "rule__LineStatement__Group__4"


    // $ANTLR start "rule__LineStatement__Group__4__Impl"
    // InternalRailSL.g:2109:1: rule__LineStatement__Group__4__Impl : ( 'to' ) ;
    public final void rule__LineStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2113:1: ( ( 'to' ) )
            // InternalRailSL.g:2114:1: ( 'to' )
            {
            // InternalRailSL.g:2114:1: ( 'to' )
            // InternalRailSL.g:2115:2: 'to'
            {
             before(grammarAccess.getLineStatementAccess().getToKeyword_4()); 
            match(input,112,FOLLOW_2); 
             after(grammarAccess.getLineStatementAccess().getToKeyword_4()); 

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
    // $ANTLR end "rule__LineStatement__Group__4__Impl"


    // $ANTLR start "rule__LineStatement__Group__5"
    // InternalRailSL.g:2124:1: rule__LineStatement__Group__5 : rule__LineStatement__Group__5__Impl rule__LineStatement__Group__6 ;
    public final void rule__LineStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2128:1: ( rule__LineStatement__Group__5__Impl rule__LineStatement__Group__6 )
            // InternalRailSL.g:2129:2: rule__LineStatement__Group__5__Impl rule__LineStatement__Group__6
            {
            pushFollow(FOLLOW_7);
            rule__LineStatement__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__6();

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
    // $ANTLR end "rule__LineStatement__Group__5"


    // $ANTLR start "rule__LineStatement__Group__5__Impl"
    // InternalRailSL.g:2136:1: rule__LineStatement__Group__5__Impl : ( ( rule__LineStatement__Alternatives_5 ) ) ;
    public final void rule__LineStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2140:1: ( ( ( rule__LineStatement__Alternatives_5 ) ) )
            // InternalRailSL.g:2141:1: ( ( rule__LineStatement__Alternatives_5 ) )
            {
            // InternalRailSL.g:2141:1: ( ( rule__LineStatement__Alternatives_5 ) )
            // InternalRailSL.g:2142:2: ( rule__LineStatement__Alternatives_5 )
            {
             before(grammarAccess.getLineStatementAccess().getAlternatives_5()); 
            // InternalRailSL.g:2143:2: ( rule__LineStatement__Alternatives_5 )
            // InternalRailSL.g:2143:3: rule__LineStatement__Alternatives_5
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Alternatives_5();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getAlternatives_5()); 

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
    // $ANTLR end "rule__LineStatement__Group__5__Impl"


    // $ANTLR start "rule__LineStatement__Group__6"
    // InternalRailSL.g:2151:1: rule__LineStatement__Group__6 : rule__LineStatement__Group__6__Impl ;
    public final void rule__LineStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2155:1: ( rule__LineStatement__Group__6__Impl )
            // InternalRailSL.g:2156:2: rule__LineStatement__Group__6__Impl
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Group__6__Impl();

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
    // $ANTLR end "rule__LineStatement__Group__6"


    // $ANTLR start "rule__LineStatement__Group__6__Impl"
    // InternalRailSL.g:2162:1: rule__LineStatement__Group__6__Impl : ( '.' ) ;
    public final void rule__LineStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2166:1: ( ( '.' ) )
            // InternalRailSL.g:2167:1: ( '.' )
            {
            // InternalRailSL.g:2167:1: ( '.' )
            // InternalRailSL.g:2168:2: '.'
            {
             before(grammarAccess.getLineStatementAccess().getFullStopKeyword_6()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getLineStatementAccess().getFullStopKeyword_6()); 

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
    // $ANTLR end "rule__LineStatement__Group__6__Impl"


    // $ANTLR start "rule__LineStatement__Group_3__0"
    // InternalRailSL.g:2178:1: rule__LineStatement__Group_3__0 : rule__LineStatement__Group_3__0__Impl rule__LineStatement__Group_3__1 ;
    public final void rule__LineStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2182:1: ( rule__LineStatement__Group_3__0__Impl rule__LineStatement__Group_3__1 )
            // InternalRailSL.g:2183:2: rule__LineStatement__Group_3__0__Impl rule__LineStatement__Group_3__1
            {
            pushFollow(FOLLOW_9);
            rule__LineStatement__Group_3__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group_3__1();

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
    // $ANTLR end "rule__LineStatement__Group_3__0"


    // $ANTLR start "rule__LineStatement__Group_3__0__Impl"
    // InternalRailSL.g:2190:1: rule__LineStatement__Group_3__0__Impl : ( ( rule__LineStatement__Alternatives_3_0 ) ) ;
    public final void rule__LineStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2194:1: ( ( ( rule__LineStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:2195:1: ( ( rule__LineStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:2195:1: ( ( rule__LineStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:2196:2: ( rule__LineStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getLineStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:2197:2: ( rule__LineStatement__Alternatives_3_0 )
            // InternalRailSL.g:2197:3: rule__LineStatement__Alternatives_3_0
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Alternatives_3_0();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getAlternatives_3_0()); 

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
    // $ANTLR end "rule__LineStatement__Group_3__0__Impl"


    // $ANTLR start "rule__LineStatement__Group_3__1"
    // InternalRailSL.g:2205:1: rule__LineStatement__Group_3__1 : rule__LineStatement__Group_3__1__Impl ;
    public final void rule__LineStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2209:1: ( rule__LineStatement__Group_3__1__Impl )
            // InternalRailSL.g:2210:2: rule__LineStatement__Group_3__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Group_3__1__Impl();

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
    // $ANTLR end "rule__LineStatement__Group_3__1"


    // $ANTLR start "rule__LineStatement__Group_3__1__Impl"
    // InternalRailSL.g:2216:1: rule__LineStatement__Group_3__1__Impl : ( ( rule__LineStatement__RailLinesAssignment_3_1 ) ) ;
    public final void rule__LineStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2220:1: ( ( ( rule__LineStatement__RailLinesAssignment_3_1 ) ) )
            // InternalRailSL.g:2221:1: ( ( rule__LineStatement__RailLinesAssignment_3_1 ) )
            {
            // InternalRailSL.g:2221:1: ( ( rule__LineStatement__RailLinesAssignment_3_1 ) )
            // InternalRailSL.g:2222:2: ( rule__LineStatement__RailLinesAssignment_3_1 )
            {
             before(grammarAccess.getLineStatementAccess().getRailLinesAssignment_3_1()); 
            // InternalRailSL.g:2223:2: ( rule__LineStatement__RailLinesAssignment_3_1 )
            // InternalRailSL.g:2223:3: rule__LineStatement__RailLinesAssignment_3_1
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__RailLinesAssignment_3_1();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getRailLinesAssignment_3_1()); 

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
    // $ANTLR end "rule__LineStatement__Group_3__1__Impl"


    // $ANTLR start "rule__LineStatement__Group_5_1__0"
    // InternalRailSL.g:2232:1: rule__LineStatement__Group_5_1__0 : rule__LineStatement__Group_5_1__0__Impl rule__LineStatement__Group_5_1__1 ;
    public final void rule__LineStatement__Group_5_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2236:1: ( rule__LineStatement__Group_5_1__0__Impl rule__LineStatement__Group_5_1__1 )
            // InternalRailSL.g:2237:2: rule__LineStatement__Group_5_1__0__Impl rule__LineStatement__Group_5_1__1
            {
            pushFollow(FOLLOW_13);
            rule__LineStatement__Group_5_1__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__LineStatement__Group_5_1__1();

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
    // $ANTLR end "rule__LineStatement__Group_5_1__0"


    // $ANTLR start "rule__LineStatement__Group_5_1__0__Impl"
    // InternalRailSL.g:2244:1: rule__LineStatement__Group_5_1__0__Impl : ( ( rule__LineStatement__SpeedAssignment_5_1_0 ) ) ;
    public final void rule__LineStatement__Group_5_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2248:1: ( ( ( rule__LineStatement__SpeedAssignment_5_1_0 ) ) )
            // InternalRailSL.g:2249:1: ( ( rule__LineStatement__SpeedAssignment_5_1_0 ) )
            {
            // InternalRailSL.g:2249:1: ( ( rule__LineStatement__SpeedAssignment_5_1_0 ) )
            // InternalRailSL.g:2250:2: ( rule__LineStatement__SpeedAssignment_5_1_0 )
            {
             before(grammarAccess.getLineStatementAccess().getSpeedAssignment_5_1_0()); 
            // InternalRailSL.g:2251:2: ( rule__LineStatement__SpeedAssignment_5_1_0 )
            // InternalRailSL.g:2251:3: rule__LineStatement__SpeedAssignment_5_1_0
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__SpeedAssignment_5_1_0();

            state._fsp--;


            }

             after(grammarAccess.getLineStatementAccess().getSpeedAssignment_5_1_0()); 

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
    // $ANTLR end "rule__LineStatement__Group_5_1__0__Impl"


    // $ANTLR start "rule__LineStatement__Group_5_1__1"
    // InternalRailSL.g:2259:1: rule__LineStatement__Group_5_1__1 : rule__LineStatement__Group_5_1__1__Impl ;
    public final void rule__LineStatement__Group_5_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2263:1: ( rule__LineStatement__Group_5_1__1__Impl )
            // InternalRailSL.g:2264:2: rule__LineStatement__Group_5_1__1__Impl
            {
            pushFollow(FOLLOW_2);
            rule__LineStatement__Group_5_1__1__Impl();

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
    // $ANTLR end "rule__LineStatement__Group_5_1__1"


    // $ANTLR start "rule__LineStatement__Group_5_1__1__Impl"
    // InternalRailSL.g:2270:1: rule__LineStatement__Group_5_1__1__Impl : ( ( rule__LineStatement__ReverseAssignment_5_1_1 )? ) ;
    public final void rule__LineStatement__Group_5_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2274:1: ( ( ( rule__LineStatement__ReverseAssignment_5_1_1 )? ) )
            // InternalRailSL.g:2275:1: ( ( rule__LineStatement__ReverseAssignment_5_1_1 )? )
            {
            // InternalRailSL.g:2275:1: ( ( rule__LineStatement__ReverseAssignment_5_1_1 )? )
            // InternalRailSL.g:2276:2: ( rule__LineStatement__ReverseAssignment_5_1_1 )?
            {
             before(grammarAccess.getLineStatementAccess().getReverseAssignment_5_1_1()); 
            // InternalRailSL.g:2277:2: ( rule__LineStatement__ReverseAssignment_5_1_1 )?
            int alt38=2;
            int LA38_0 = input.LA(1);

            if ( (LA38_0==122) ) {
                alt38=1;
            }
            switch (alt38) {
                case 1 :
                    // InternalRailSL.g:2277:3: rule__LineStatement__ReverseAssignment_5_1_1
                    {
                    pushFollow(FOLLOW_2);
                    rule__LineStatement__ReverseAssignment_5_1_1();

                    state._fsp--;


                    }
                    break;

            }

             after(grammarAccess.getLineStatementAccess().getReverseAssignment_5_1_1()); 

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
    // $ANTLR end "rule__LineStatement__Group_5_1__1__Impl"


    // $ANTLR start "rule__TrackStatement__Group__0"
    // InternalRailSL.g:2286:1: rule__TrackStatement__Group__0 : rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1 ;
    public final void rule__TrackStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2290:1: ( rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1 )
            // InternalRailSL.g:2291:2: rule__TrackStatement__Group__0__Impl rule__TrackStatement__Group__1
            {
            pushFollow(FOLLOW_14);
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
    // InternalRailSL.g:2298:1: rule__TrackStatement__Group__0__Impl : ( ( rule__TrackStatement__Alternatives_0 ) ) ;
    public final void rule__TrackStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2302:1: ( ( ( rule__TrackStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2303:1: ( ( rule__TrackStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2303:1: ( ( rule__TrackStatement__Alternatives_0 ) )
            // InternalRailSL.g:2304:2: ( rule__TrackStatement__Alternatives_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2305:2: ( rule__TrackStatement__Alternatives_0 )
            // InternalRailSL.g:2305:3: rule__TrackStatement__Alternatives_0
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
    // InternalRailSL.g:2313:1: rule__TrackStatement__Group__1 : rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2 ;
    public final void rule__TrackStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2317:1: ( rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2 )
            // InternalRailSL.g:2318:2: rule__TrackStatement__Group__1__Impl rule__TrackStatement__Group__2
            {
            pushFollow(FOLLOW_15);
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
    // InternalRailSL.g:2325:1: rule__TrackStatement__Group__1__Impl : ( 'track' ) ;
    public final void rule__TrackStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2329:1: ( ( 'track' ) )
            // InternalRailSL.g:2330:1: ( 'track' )
            {
            // InternalRailSL.g:2330:1: ( 'track' )
            // InternalRailSL.g:2331:2: 'track'
            {
             before(grammarAccess.getTrackStatementAccess().getTrackKeyword_1()); 
            match(input,113,FOLLOW_2); 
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
    // InternalRailSL.g:2340:1: rule__TrackStatement__Group__2 : rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3 ;
    public final void rule__TrackStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2344:1: ( rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3 )
            // InternalRailSL.g:2345:2: rule__TrackStatement__Group__2__Impl rule__TrackStatement__Group__3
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
    // InternalRailSL.g:2352:1: rule__TrackStatement__Group__2__Impl : ( ( rule__TrackStatement__SegmentsAssignment_2 ) ) ;
    public final void rule__TrackStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2356:1: ( ( ( rule__TrackStatement__SegmentsAssignment_2 ) ) )
            // InternalRailSL.g:2357:1: ( ( rule__TrackStatement__SegmentsAssignment_2 ) )
            {
            // InternalRailSL.g:2357:1: ( ( rule__TrackStatement__SegmentsAssignment_2 ) )
            // InternalRailSL.g:2358:2: ( rule__TrackStatement__SegmentsAssignment_2 )
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_2()); 
            // InternalRailSL.g:2359:2: ( rule__TrackStatement__SegmentsAssignment_2 )
            // InternalRailSL.g:2359:3: rule__TrackStatement__SegmentsAssignment_2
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
    // InternalRailSL.g:2367:1: rule__TrackStatement__Group__3 : rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4 ;
    public final void rule__TrackStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2371:1: ( rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4 )
            // InternalRailSL.g:2372:2: rule__TrackStatement__Group__3__Impl rule__TrackStatement__Group__4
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
    // InternalRailSL.g:2379:1: rule__TrackStatement__Group__3__Impl : ( ( rule__TrackStatement__Group_3__0 )* ) ;
    public final void rule__TrackStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2383:1: ( ( ( rule__TrackStatement__Group_3__0 )* ) )
            // InternalRailSL.g:2384:1: ( ( rule__TrackStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:2384:1: ( ( rule__TrackStatement__Group_3__0 )* )
            // InternalRailSL.g:2385:2: ( rule__TrackStatement__Group_3__0 )*
            {
             before(grammarAccess.getTrackStatementAccess().getGroup_3()); 
            // InternalRailSL.g:2386:2: ( rule__TrackStatement__Group_3__0 )*
            loop39:
            do {
                int alt39=2;
                int LA39_0 = input.LA(1);

                if ( ((LA39_0>=18 && LA39_0<=19)) ) {
                    alt39=1;
                }


                switch (alt39) {
            	case 1 :
            	    // InternalRailSL.g:2386:3: rule__TrackStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__TrackStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop39;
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
    // InternalRailSL.g:2394:1: rule__TrackStatement__Group__4 : rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5 ;
    public final void rule__TrackStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2398:1: ( rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5 )
            // InternalRailSL.g:2399:2: rule__TrackStatement__Group__4__Impl rule__TrackStatement__Group__5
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
    // InternalRailSL.g:2406:1: rule__TrackStatement__Group__4__Impl : ( 'to' ) ;
    public final void rule__TrackStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2410:1: ( ( 'to' ) )
            // InternalRailSL.g:2411:1: ( 'to' )
            {
            // InternalRailSL.g:2411:1: ( 'to' )
            // InternalRailSL.g:2412:2: 'to'
            {
             before(grammarAccess.getTrackStatementAccess().getToKeyword_4()); 
            match(input,112,FOLLOW_2); 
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
    // InternalRailSL.g:2421:1: rule__TrackStatement__Group__5 : rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6 ;
    public final void rule__TrackStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2425:1: ( rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6 )
            // InternalRailSL.g:2426:2: rule__TrackStatement__Group__5__Impl rule__TrackStatement__Group__6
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
    // InternalRailSL.g:2433:1: rule__TrackStatement__Group__5__Impl : ( ( rule__TrackStatement__Alternatives_5 ) ) ;
    public final void rule__TrackStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2437:1: ( ( ( rule__TrackStatement__Alternatives_5 ) ) )
            // InternalRailSL.g:2438:1: ( ( rule__TrackStatement__Alternatives_5 ) )
            {
            // InternalRailSL.g:2438:1: ( ( rule__TrackStatement__Alternatives_5 ) )
            // InternalRailSL.g:2439:2: ( rule__TrackStatement__Alternatives_5 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_5()); 
            // InternalRailSL.g:2440:2: ( rule__TrackStatement__Alternatives_5 )
            // InternalRailSL.g:2440:3: rule__TrackStatement__Alternatives_5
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
    // InternalRailSL.g:2448:1: rule__TrackStatement__Group__6 : rule__TrackStatement__Group__6__Impl ;
    public final void rule__TrackStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2452:1: ( rule__TrackStatement__Group__6__Impl )
            // InternalRailSL.g:2453:2: rule__TrackStatement__Group__6__Impl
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
    // InternalRailSL.g:2459:1: rule__TrackStatement__Group__6__Impl : ( '.' ) ;
    public final void rule__TrackStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2463:1: ( ( '.' ) )
            // InternalRailSL.g:2464:1: ( '.' )
            {
            // InternalRailSL.g:2464:1: ( '.' )
            // InternalRailSL.g:2465:2: '.'
            {
             before(grammarAccess.getTrackStatementAccess().getFullStopKeyword_6()); 
            match(input,110,FOLLOW_2); 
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
    // InternalRailSL.g:2475:1: rule__TrackStatement__Group_3__0 : rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1 ;
    public final void rule__TrackStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2479:1: ( rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1 )
            // InternalRailSL.g:2480:2: rule__TrackStatement__Group_3__0__Impl rule__TrackStatement__Group_3__1
            {
            pushFollow(FOLLOW_15);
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
    // InternalRailSL.g:2487:1: rule__TrackStatement__Group_3__0__Impl : ( ( rule__TrackStatement__Alternatives_3_0 ) ) ;
    public final void rule__TrackStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2491:1: ( ( ( rule__TrackStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:2492:1: ( ( rule__TrackStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:2492:1: ( ( rule__TrackStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:2493:2: ( rule__TrackStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:2494:2: ( rule__TrackStatement__Alternatives_3_0 )
            // InternalRailSL.g:2494:3: rule__TrackStatement__Alternatives_3_0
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
    // InternalRailSL.g:2502:1: rule__TrackStatement__Group_3__1 : rule__TrackStatement__Group_3__1__Impl ;
    public final void rule__TrackStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2506:1: ( rule__TrackStatement__Group_3__1__Impl )
            // InternalRailSL.g:2507:2: rule__TrackStatement__Group_3__1__Impl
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
    // InternalRailSL.g:2513:1: rule__TrackStatement__Group_3__1__Impl : ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) ) ;
    public final void rule__TrackStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2517:1: ( ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) ) )
            // InternalRailSL.g:2518:1: ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) )
            {
            // InternalRailSL.g:2518:1: ( ( rule__TrackStatement__SegmentsAssignment_3_1 ) )
            // InternalRailSL.g:2519:2: ( rule__TrackStatement__SegmentsAssignment_3_1 )
            {
             before(grammarAccess.getTrackStatementAccess().getSegmentsAssignment_3_1()); 
            // InternalRailSL.g:2520:2: ( rule__TrackStatement__SegmentsAssignment_3_1 )
            // InternalRailSL.g:2520:3: rule__TrackStatement__SegmentsAssignment_3_1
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
    // InternalRailSL.g:2529:1: rule__TrackStatement__Group_5_1__0 : rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1 ;
    public final void rule__TrackStatement__Group_5_1__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2533:1: ( rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1 )
            // InternalRailSL.g:2534:2: rule__TrackStatement__Group_5_1__0__Impl rule__TrackStatement__Group_5_1__1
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
    // InternalRailSL.g:2541:1: rule__TrackStatement__Group_5_1__0__Impl : ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) ) ;
    public final void rule__TrackStatement__Group_5_1__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2545:1: ( ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) ) )
            // InternalRailSL.g:2546:1: ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) )
            {
            // InternalRailSL.g:2546:1: ( ( rule__TrackStatement__SpeedAssignment_5_1_0 ) )
            // InternalRailSL.g:2547:2: ( rule__TrackStatement__SpeedAssignment_5_1_0 )
            {
             before(grammarAccess.getTrackStatementAccess().getSpeedAssignment_5_1_0()); 
            // InternalRailSL.g:2548:2: ( rule__TrackStatement__SpeedAssignment_5_1_0 )
            // InternalRailSL.g:2548:3: rule__TrackStatement__SpeedAssignment_5_1_0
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
    // InternalRailSL.g:2556:1: rule__TrackStatement__Group_5_1__1 : rule__TrackStatement__Group_5_1__1__Impl ;
    public final void rule__TrackStatement__Group_5_1__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2560:1: ( rule__TrackStatement__Group_5_1__1__Impl )
            // InternalRailSL.g:2561:2: rule__TrackStatement__Group_5_1__1__Impl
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
    // InternalRailSL.g:2567:1: rule__TrackStatement__Group_5_1__1__Impl : ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? ) ;
    public final void rule__TrackStatement__Group_5_1__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2571:1: ( ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? ) )
            // InternalRailSL.g:2572:1: ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? )
            {
            // InternalRailSL.g:2572:1: ( ( rule__TrackStatement__ReverseAssignment_5_1_1 )? )
            // InternalRailSL.g:2573:2: ( rule__TrackStatement__ReverseAssignment_5_1_1 )?
            {
             before(grammarAccess.getTrackStatementAccess().getReverseAssignment_5_1_1()); 
            // InternalRailSL.g:2574:2: ( rule__TrackStatement__ReverseAssignment_5_1_1 )?
            int alt40=2;
            int LA40_0 = input.LA(1);

            if ( (LA40_0==122) ) {
                alt40=1;
            }
            switch (alt40) {
                case 1 :
                    // InternalRailSL.g:2574:3: rule__TrackStatement__ReverseAssignment_5_1_1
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
    // InternalRailSL.g:2583:1: rule__PointStatement__Group__0 : rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1 ;
    public final void rule__PointStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2587:1: ( rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1 )
            // InternalRailSL.g:2588:2: rule__PointStatement__Group__0__Impl rule__PointStatement__Group__1
            {
            pushFollow(FOLLOW_16);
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
    // InternalRailSL.g:2595:1: rule__PointStatement__Group__0__Impl : ( ( rule__PointStatement__Alternatives_0 ) ) ;
    public final void rule__PointStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2599:1: ( ( ( rule__PointStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2600:1: ( ( rule__PointStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2600:1: ( ( rule__PointStatement__Alternatives_0 ) )
            // InternalRailSL.g:2601:2: ( rule__PointStatement__Alternatives_0 )
            {
             before(grammarAccess.getPointStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2602:2: ( rule__PointStatement__Alternatives_0 )
            // InternalRailSL.g:2602:3: rule__PointStatement__Alternatives_0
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
    // InternalRailSL.g:2610:1: rule__PointStatement__Group__1 : rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2 ;
    public final void rule__PointStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2614:1: ( rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2 )
            // InternalRailSL.g:2615:2: rule__PointStatement__Group__1__Impl rule__PointStatement__Group__2
            {
            pushFollow(FOLLOW_17);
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
    // InternalRailSL.g:2622:1: rule__PointStatement__Group__1__Impl : ( 'point' ) ;
    public final void rule__PointStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2626:1: ( ( 'point' ) )
            // InternalRailSL.g:2627:1: ( 'point' )
            {
            // InternalRailSL.g:2627:1: ( 'point' )
            // InternalRailSL.g:2628:2: 'point'
            {
             before(grammarAccess.getPointStatementAccess().getPointKeyword_1()); 
            match(input,114,FOLLOW_2); 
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
    // InternalRailSL.g:2637:1: rule__PointStatement__Group__2 : rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3 ;
    public final void rule__PointStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2641:1: ( rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3 )
            // InternalRailSL.g:2642:2: rule__PointStatement__Group__2__Impl rule__PointStatement__Group__3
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
    // InternalRailSL.g:2649:1: rule__PointStatement__Group__2__Impl : ( ( rule__PointStatement__PointsAssignment_2 ) ) ;
    public final void rule__PointStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2653:1: ( ( ( rule__PointStatement__PointsAssignment_2 ) ) )
            // InternalRailSL.g:2654:1: ( ( rule__PointStatement__PointsAssignment_2 ) )
            {
            // InternalRailSL.g:2654:1: ( ( rule__PointStatement__PointsAssignment_2 ) )
            // InternalRailSL.g:2655:2: ( rule__PointStatement__PointsAssignment_2 )
            {
             before(grammarAccess.getPointStatementAccess().getPointsAssignment_2()); 
            // InternalRailSL.g:2656:2: ( rule__PointStatement__PointsAssignment_2 )
            // InternalRailSL.g:2656:3: rule__PointStatement__PointsAssignment_2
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
    // InternalRailSL.g:2664:1: rule__PointStatement__Group__3 : rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4 ;
    public final void rule__PointStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2668:1: ( rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4 )
            // InternalRailSL.g:2669:2: rule__PointStatement__Group__3__Impl rule__PointStatement__Group__4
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
    // InternalRailSL.g:2676:1: rule__PointStatement__Group__3__Impl : ( ( rule__PointStatement__Group_3__0 )* ) ;
    public final void rule__PointStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2680:1: ( ( ( rule__PointStatement__Group_3__0 )* ) )
            // InternalRailSL.g:2681:1: ( ( rule__PointStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:2681:1: ( ( rule__PointStatement__Group_3__0 )* )
            // InternalRailSL.g:2682:2: ( rule__PointStatement__Group_3__0 )*
            {
             before(grammarAccess.getPointStatementAccess().getGroup_3()); 
            // InternalRailSL.g:2683:2: ( rule__PointStatement__Group_3__0 )*
            loop41:
            do {
                int alt41=2;
                int LA41_0 = input.LA(1);

                if ( ((LA41_0>=18 && LA41_0<=19)) ) {
                    alt41=1;
                }


                switch (alt41) {
            	case 1 :
            	    // InternalRailSL.g:2683:3: rule__PointStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__PointStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop41;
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
    // InternalRailSL.g:2691:1: rule__PointStatement__Group__4 : rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5 ;
    public final void rule__PointStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2695:1: ( rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5 )
            // InternalRailSL.g:2696:2: rule__PointStatement__Group__4__Impl rule__PointStatement__Group__5
            {
            pushFollow(FOLLOW_18);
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
    // InternalRailSL.g:2703:1: rule__PointStatement__Group__4__Impl : ( 'to' ) ;
    public final void rule__PointStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2707:1: ( ( 'to' ) )
            // InternalRailSL.g:2708:1: ( 'to' )
            {
            // InternalRailSL.g:2708:1: ( 'to' )
            // InternalRailSL.g:2709:2: 'to'
            {
             before(grammarAccess.getPointStatementAccess().getToKeyword_4()); 
            match(input,112,FOLLOW_2); 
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
    // InternalRailSL.g:2718:1: rule__PointStatement__Group__5 : rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6 ;
    public final void rule__PointStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2722:1: ( rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6 )
            // InternalRailSL.g:2723:2: rule__PointStatement__Group__5__Impl rule__PointStatement__Group__6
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
    // InternalRailSL.g:2730:1: rule__PointStatement__Group__5__Impl : ( ( rule__PointStatement__OrientationAssignment_5 ) ) ;
    public final void rule__PointStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2734:1: ( ( ( rule__PointStatement__OrientationAssignment_5 ) ) )
            // InternalRailSL.g:2735:1: ( ( rule__PointStatement__OrientationAssignment_5 ) )
            {
            // InternalRailSL.g:2735:1: ( ( rule__PointStatement__OrientationAssignment_5 ) )
            // InternalRailSL.g:2736:2: ( rule__PointStatement__OrientationAssignment_5 )
            {
             before(grammarAccess.getPointStatementAccess().getOrientationAssignment_5()); 
            // InternalRailSL.g:2737:2: ( rule__PointStatement__OrientationAssignment_5 )
            // InternalRailSL.g:2737:3: rule__PointStatement__OrientationAssignment_5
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
    // InternalRailSL.g:2745:1: rule__PointStatement__Group__6 : rule__PointStatement__Group__6__Impl ;
    public final void rule__PointStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2749:1: ( rule__PointStatement__Group__6__Impl )
            // InternalRailSL.g:2750:2: rule__PointStatement__Group__6__Impl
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
    // InternalRailSL.g:2756:1: rule__PointStatement__Group__6__Impl : ( '.' ) ;
    public final void rule__PointStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2760:1: ( ( '.' ) )
            // InternalRailSL.g:2761:1: ( '.' )
            {
            // InternalRailSL.g:2761:1: ( '.' )
            // InternalRailSL.g:2762:2: '.'
            {
             before(grammarAccess.getPointStatementAccess().getFullStopKeyword_6()); 
            match(input,110,FOLLOW_2); 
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
    // InternalRailSL.g:2772:1: rule__PointStatement__Group_3__0 : rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1 ;
    public final void rule__PointStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2776:1: ( rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1 )
            // InternalRailSL.g:2777:2: rule__PointStatement__Group_3__0__Impl rule__PointStatement__Group_3__1
            {
            pushFollow(FOLLOW_17);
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
    // InternalRailSL.g:2784:1: rule__PointStatement__Group_3__0__Impl : ( ( rule__PointStatement__Alternatives_3_0 ) ) ;
    public final void rule__PointStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2788:1: ( ( ( rule__PointStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:2789:1: ( ( rule__PointStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:2789:1: ( ( rule__PointStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:2790:2: ( rule__PointStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getPointStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:2791:2: ( rule__PointStatement__Alternatives_3_0 )
            // InternalRailSL.g:2791:3: rule__PointStatement__Alternatives_3_0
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
    // InternalRailSL.g:2799:1: rule__PointStatement__Group_3__1 : rule__PointStatement__Group_3__1__Impl ;
    public final void rule__PointStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2803:1: ( rule__PointStatement__Group_3__1__Impl )
            // InternalRailSL.g:2804:2: rule__PointStatement__Group_3__1__Impl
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
    // InternalRailSL.g:2810:1: rule__PointStatement__Group_3__1__Impl : ( ( rule__PointStatement__PointsAssignment_3_1 ) ) ;
    public final void rule__PointStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2814:1: ( ( ( rule__PointStatement__PointsAssignment_3_1 ) ) )
            // InternalRailSL.g:2815:1: ( ( rule__PointStatement__PointsAssignment_3_1 ) )
            {
            // InternalRailSL.g:2815:1: ( ( rule__PointStatement__PointsAssignment_3_1 ) )
            // InternalRailSL.g:2816:2: ( rule__PointStatement__PointsAssignment_3_1 )
            {
             before(grammarAccess.getPointStatementAccess().getPointsAssignment_3_1()); 
            // InternalRailSL.g:2817:2: ( rule__PointStatement__PointsAssignment_3_1 )
            // InternalRailSL.g:2817:3: rule__PointStatement__PointsAssignment_3_1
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
    // InternalRailSL.g:2826:1: rule__TimeWaitStatement__Group__0 : rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1 ;
    public final void rule__TimeWaitStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2830:1: ( rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1 )
            // InternalRailSL.g:2831:2: rule__TimeWaitStatement__Group__0__Impl rule__TimeWaitStatement__Group__1
            {
            pushFollow(FOLLOW_19);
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
    // InternalRailSL.g:2838:1: rule__TimeWaitStatement__Group__0__Impl : ( ( rule__TimeWaitStatement__Alternatives_0 ) ) ;
    public final void rule__TimeWaitStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2842:1: ( ( ( rule__TimeWaitStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2843:1: ( ( rule__TimeWaitStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2843:1: ( ( rule__TimeWaitStatement__Alternatives_0 ) )
            // InternalRailSL.g:2844:2: ( rule__TimeWaitStatement__Alternatives_0 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2845:2: ( rule__TimeWaitStatement__Alternatives_0 )
            // InternalRailSL.g:2845:3: rule__TimeWaitStatement__Alternatives_0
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
    // InternalRailSL.g:2853:1: rule__TimeWaitStatement__Group__1 : rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2 ;
    public final void rule__TimeWaitStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2857:1: ( rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2 )
            // InternalRailSL.g:2858:2: rule__TimeWaitStatement__Group__1__Impl rule__TimeWaitStatement__Group__2
            {
            pushFollow(FOLLOW_19);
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
    // InternalRailSL.g:2865:1: rule__TimeWaitStatement__Group__1__Impl : ( ( 'for' )? ) ;
    public final void rule__TimeWaitStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2869:1: ( ( ( 'for' )? ) )
            // InternalRailSL.g:2870:1: ( ( 'for' )? )
            {
            // InternalRailSL.g:2870:1: ( ( 'for' )? )
            // InternalRailSL.g:2871:2: ( 'for' )?
            {
             before(grammarAccess.getTimeWaitStatementAccess().getForKeyword_1()); 
            // InternalRailSL.g:2872:2: ( 'for' )?
            int alt42=2;
            int LA42_0 = input.LA(1);

            if ( (LA42_0==115) ) {
                alt42=1;
            }
            switch (alt42) {
                case 1 :
                    // InternalRailSL.g:2872:3: 'for'
                    {
                    match(input,115,FOLLOW_2); 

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
    // InternalRailSL.g:2880:1: rule__TimeWaitStatement__Group__2 : rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3 ;
    public final void rule__TimeWaitStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2884:1: ( rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3 )
            // InternalRailSL.g:2885:2: rule__TimeWaitStatement__Group__2__Impl rule__TimeWaitStatement__Group__3
            {
            pushFollow(FOLLOW_20);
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
    // InternalRailSL.g:2892:1: rule__TimeWaitStatement__Group__2__Impl : ( ( rule__TimeWaitStatement__TimeAssignment_2 ) ) ;
    public final void rule__TimeWaitStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2896:1: ( ( ( rule__TimeWaitStatement__TimeAssignment_2 ) ) )
            // InternalRailSL.g:2897:1: ( ( rule__TimeWaitStatement__TimeAssignment_2 ) )
            {
            // InternalRailSL.g:2897:1: ( ( rule__TimeWaitStatement__TimeAssignment_2 ) )
            // InternalRailSL.g:2898:2: ( rule__TimeWaitStatement__TimeAssignment_2 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getTimeAssignment_2()); 
            // InternalRailSL.g:2899:2: ( rule__TimeWaitStatement__TimeAssignment_2 )
            // InternalRailSL.g:2899:3: rule__TimeWaitStatement__TimeAssignment_2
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
    // InternalRailSL.g:2907:1: rule__TimeWaitStatement__Group__3 : rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4 ;
    public final void rule__TimeWaitStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2911:1: ( rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4 )
            // InternalRailSL.g:2912:2: rule__TimeWaitStatement__Group__3__Impl rule__TimeWaitStatement__Group__4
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
    // InternalRailSL.g:2919:1: rule__TimeWaitStatement__Group__3__Impl : ( ( rule__TimeWaitStatement__Alternatives_3 ) ) ;
    public final void rule__TimeWaitStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2923:1: ( ( ( rule__TimeWaitStatement__Alternatives_3 ) ) )
            // InternalRailSL.g:2924:1: ( ( rule__TimeWaitStatement__Alternatives_3 ) )
            {
            // InternalRailSL.g:2924:1: ( ( rule__TimeWaitStatement__Alternatives_3 ) )
            // InternalRailSL.g:2925:2: ( rule__TimeWaitStatement__Alternatives_3 )
            {
             before(grammarAccess.getTimeWaitStatementAccess().getAlternatives_3()); 
            // InternalRailSL.g:2926:2: ( rule__TimeWaitStatement__Alternatives_3 )
            // InternalRailSL.g:2926:3: rule__TimeWaitStatement__Alternatives_3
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
    // InternalRailSL.g:2934:1: rule__TimeWaitStatement__Group__4 : rule__TimeWaitStatement__Group__4__Impl ;
    public final void rule__TimeWaitStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2938:1: ( rule__TimeWaitStatement__Group__4__Impl )
            // InternalRailSL.g:2939:2: rule__TimeWaitStatement__Group__4__Impl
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
    // InternalRailSL.g:2945:1: rule__TimeWaitStatement__Group__4__Impl : ( '.' ) ;
    public final void rule__TimeWaitStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2949:1: ( ( '.' ) )
            // InternalRailSL.g:2950:1: ( '.' )
            {
            // InternalRailSL.g:2950:1: ( '.' )
            // InternalRailSL.g:2951:2: '.'
            {
             before(grammarAccess.getTimeWaitStatementAccess().getFullStopKeyword_4()); 
            match(input,110,FOLLOW_2); 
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
    // InternalRailSL.g:2961:1: rule__ContactWaitStatement__Group__0 : rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1 ;
    public final void rule__ContactWaitStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2965:1: ( rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1 )
            // InternalRailSL.g:2966:2: rule__ContactWaitStatement__Group__0__Impl rule__ContactWaitStatement__Group__1
            {
            pushFollow(FOLLOW_21);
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
    // InternalRailSL.g:2973:1: rule__ContactWaitStatement__Group__0__Impl : ( ( rule__ContactWaitStatement__Alternatives_0 ) ) ;
    public final void rule__ContactWaitStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2977:1: ( ( ( rule__ContactWaitStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:2978:1: ( ( rule__ContactWaitStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:2978:1: ( ( rule__ContactWaitStatement__Alternatives_0 ) )
            // InternalRailSL.g:2979:2: ( rule__ContactWaitStatement__Alternatives_0 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:2980:2: ( rule__ContactWaitStatement__Alternatives_0 )
            // InternalRailSL.g:2980:3: rule__ContactWaitStatement__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getAlternatives_0()); 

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
    // InternalRailSL.g:2988:1: rule__ContactWaitStatement__Group__1 : rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2 ;
    public final void rule__ContactWaitStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:2992:1: ( rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2 )
            // InternalRailSL.g:2993:2: rule__ContactWaitStatement__Group__1__Impl rule__ContactWaitStatement__Group__2
            {
            pushFollow(FOLLOW_22);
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
    // InternalRailSL.g:3000:1: rule__ContactWaitStatement__Group__1__Impl : ( 'until' ) ;
    public final void rule__ContactWaitStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3004:1: ( ( 'until' ) )
            // InternalRailSL.g:3005:1: ( 'until' )
            {
            // InternalRailSL.g:3005:1: ( 'until' )
            // InternalRailSL.g:3006:2: 'until'
            {
             before(grammarAccess.getContactWaitStatementAccess().getUntilKeyword_1()); 
            match(input,27,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getUntilKeyword_1()); 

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
    // InternalRailSL.g:3015:1: rule__ContactWaitStatement__Group__2 : rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3 ;
    public final void rule__ContactWaitStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3019:1: ( rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3 )
            // InternalRailSL.g:3020:2: rule__ContactWaitStatement__Group__2__Impl rule__ContactWaitStatement__Group__3
            {
            pushFollow(FOLLOW_23);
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
    // InternalRailSL.g:3027:1: rule__ContactWaitStatement__Group__2__Impl : ( ( rule__ContactWaitStatement__ContactAssignment_2 ) ) ;
    public final void rule__ContactWaitStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3031:1: ( ( ( rule__ContactWaitStatement__ContactAssignment_2 ) ) )
            // InternalRailSL.g:3032:1: ( ( rule__ContactWaitStatement__ContactAssignment_2 ) )
            {
            // InternalRailSL.g:3032:1: ( ( rule__ContactWaitStatement__ContactAssignment_2 ) )
            // InternalRailSL.g:3033:2: ( rule__ContactWaitStatement__ContactAssignment_2 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactAssignment_2()); 
            // InternalRailSL.g:3034:2: ( rule__ContactWaitStatement__ContactAssignment_2 )
            // InternalRailSL.g:3034:3: rule__ContactWaitStatement__ContactAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__ContactAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getContactAssignment_2()); 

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
    // InternalRailSL.g:3042:1: rule__ContactWaitStatement__Group__3 : rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4 ;
    public final void rule__ContactWaitStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3046:1: ( rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4 )
            // InternalRailSL.g:3047:2: rule__ContactWaitStatement__Group__3__Impl rule__ContactWaitStatement__Group__4
            {
            pushFollow(FOLLOW_24);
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
    // InternalRailSL.g:3054:1: rule__ContactWaitStatement__Group__3__Impl : ( 'contact' ) ;
    public final void rule__ContactWaitStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3058:1: ( ( 'contact' ) )
            // InternalRailSL.g:3059:1: ( 'contact' )
            {
            // InternalRailSL.g:3059:1: ( 'contact' )
            // InternalRailSL.g:3060:2: 'contact'
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactKeyword_3()); 
            match(input,116,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getContactKeyword_3()); 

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
    // InternalRailSL.g:3069:1: rule__ContactWaitStatement__Group__4 : rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5 ;
    public final void rule__ContactWaitStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3073:1: ( rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5 )
            // InternalRailSL.g:3074:2: rule__ContactWaitStatement__Group__4__Impl rule__ContactWaitStatement__Group__5
            {
            pushFollow(FOLLOW_24);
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
    // InternalRailSL.g:3081:1: rule__ContactWaitStatement__Group__4__Impl : ( ( 'of' )? ) ;
    public final void rule__ContactWaitStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3085:1: ( ( ( 'of' )? ) )
            // InternalRailSL.g:3086:1: ( ( 'of' )? )
            {
            // InternalRailSL.g:3086:1: ( ( 'of' )? )
            // InternalRailSL.g:3087:2: ( 'of' )?
            {
             before(grammarAccess.getContactWaitStatementAccess().getOfKeyword_4()); 
            // InternalRailSL.g:3088:2: ( 'of' )?
            int alt43=2;
            int LA43_0 = input.LA(1);

            if ( (LA43_0==117) ) {
                alt43=1;
            }
            switch (alt43) {
                case 1 :
                    // InternalRailSL.g:3088:3: 'of'
                    {
                    match(input,117,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getContactWaitStatementAccess().getOfKeyword_4()); 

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
    // InternalRailSL.g:3096:1: rule__ContactWaitStatement__Group__5 : rule__ContactWaitStatement__Group__5__Impl rule__ContactWaitStatement__Group__6 ;
    public final void rule__ContactWaitStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3100:1: ( rule__ContactWaitStatement__Group__5__Impl rule__ContactWaitStatement__Group__6 )
            // InternalRailSL.g:3101:2: rule__ContactWaitStatement__Group__5__Impl rule__ContactWaitStatement__Group__6
            {
            pushFollow(FOLLOW_25);
            rule__ContactWaitStatement__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__6();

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
    // InternalRailSL.g:3108:1: rule__ContactWaitStatement__Group__5__Impl : ( ( rule__ContactWaitStatement__SegmentAssignment_5 ) ) ;
    public final void rule__ContactWaitStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3112:1: ( ( ( rule__ContactWaitStatement__SegmentAssignment_5 ) ) )
            // InternalRailSL.g:3113:1: ( ( rule__ContactWaitStatement__SegmentAssignment_5 ) )
            {
            // InternalRailSL.g:3113:1: ( ( rule__ContactWaitStatement__SegmentAssignment_5 ) )
            // InternalRailSL.g:3114:2: ( rule__ContactWaitStatement__SegmentAssignment_5 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getSegmentAssignment_5()); 
            // InternalRailSL.g:3115:2: ( rule__ContactWaitStatement__SegmentAssignment_5 )
            // InternalRailSL.g:3115:3: rule__ContactWaitStatement__SegmentAssignment_5
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__SegmentAssignment_5();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getSegmentAssignment_5()); 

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


    // $ANTLR start "rule__ContactWaitStatement__Group__6"
    // InternalRailSL.g:3123:1: rule__ContactWaitStatement__Group__6 : rule__ContactWaitStatement__Group__6__Impl rule__ContactWaitStatement__Group__7 ;
    public final void rule__ContactWaitStatement__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3127:1: ( rule__ContactWaitStatement__Group__6__Impl rule__ContactWaitStatement__Group__7 )
            // InternalRailSL.g:3128:2: rule__ContactWaitStatement__Group__6__Impl rule__ContactWaitStatement__Group__7
            {
            pushFollow(FOLLOW_26);
            rule__ContactWaitStatement__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__7();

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
    // $ANTLR end "rule__ContactWaitStatement__Group__6"


    // $ANTLR start "rule__ContactWaitStatement__Group__6__Impl"
    // InternalRailSL.g:3135:1: rule__ContactWaitStatement__Group__6__Impl : ( 'is' ) ;
    public final void rule__ContactWaitStatement__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3139:1: ( ( 'is' ) )
            // InternalRailSL.g:3140:1: ( 'is' )
            {
            // InternalRailSL.g:3140:1: ( 'is' )
            // InternalRailSL.g:3141:2: 'is'
            {
             before(grammarAccess.getContactWaitStatementAccess().getIsKeyword_6()); 
            match(input,118,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getIsKeyword_6()); 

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
    // $ANTLR end "rule__ContactWaitStatement__Group__6__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__7"
    // InternalRailSL.g:3150:1: rule__ContactWaitStatement__Group__7 : rule__ContactWaitStatement__Group__7__Impl rule__ContactWaitStatement__Group__8 ;
    public final void rule__ContactWaitStatement__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3154:1: ( rule__ContactWaitStatement__Group__7__Impl rule__ContactWaitStatement__Group__8 )
            // InternalRailSL.g:3155:2: rule__ContactWaitStatement__Group__7__Impl rule__ContactWaitStatement__Group__8
            {
            pushFollow(FOLLOW_7);
            rule__ContactWaitStatement__Group__7__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__8();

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
    // $ANTLR end "rule__ContactWaitStatement__Group__7"


    // $ANTLR start "rule__ContactWaitStatement__Group__7__Impl"
    // InternalRailSL.g:3162:1: rule__ContactWaitStatement__Group__7__Impl : ( ( rule__ContactWaitStatement__EventAssignment_7 ) ) ;
    public final void rule__ContactWaitStatement__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3166:1: ( ( ( rule__ContactWaitStatement__EventAssignment_7 ) ) )
            // InternalRailSL.g:3167:1: ( ( rule__ContactWaitStatement__EventAssignment_7 ) )
            {
            // InternalRailSL.g:3167:1: ( ( rule__ContactWaitStatement__EventAssignment_7 ) )
            // InternalRailSL.g:3168:2: ( rule__ContactWaitStatement__EventAssignment_7 )
            {
             before(grammarAccess.getContactWaitStatementAccess().getEventAssignment_7()); 
            // InternalRailSL.g:3169:2: ( rule__ContactWaitStatement__EventAssignment_7 )
            // InternalRailSL.g:3169:3: rule__ContactWaitStatement__EventAssignment_7
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__EventAssignment_7();

            state._fsp--;


            }

             after(grammarAccess.getContactWaitStatementAccess().getEventAssignment_7()); 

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
    // $ANTLR end "rule__ContactWaitStatement__Group__7__Impl"


    // $ANTLR start "rule__ContactWaitStatement__Group__8"
    // InternalRailSL.g:3177:1: rule__ContactWaitStatement__Group__8 : rule__ContactWaitStatement__Group__8__Impl ;
    public final void rule__ContactWaitStatement__Group__8() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3181:1: ( rule__ContactWaitStatement__Group__8__Impl )
            // InternalRailSL.g:3182:2: rule__ContactWaitStatement__Group__8__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ContactWaitStatement__Group__8__Impl();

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
    // $ANTLR end "rule__ContactWaitStatement__Group__8"


    // $ANTLR start "rule__ContactWaitStatement__Group__8__Impl"
    // InternalRailSL.g:3188:1: rule__ContactWaitStatement__Group__8__Impl : ( '.' ) ;
    public final void rule__ContactWaitStatement__Group__8__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3192:1: ( ( '.' ) )
            // InternalRailSL.g:3193:1: ( '.' )
            {
            // InternalRailSL.g:3193:1: ( '.' )
            // InternalRailSL.g:3194:2: '.'
            {
             before(grammarAccess.getContactWaitStatementAccess().getFullStopKeyword_8()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getContactWaitStatementAccess().getFullStopKeyword_8()); 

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
    // $ANTLR end "rule__ContactWaitStatement__Group__8__Impl"


    // $ANTLR start "rule__CrossingStatement__Group__0"
    // InternalRailSL.g:3204:1: rule__CrossingStatement__Group__0 : rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1 ;
    public final void rule__CrossingStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3208:1: ( rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1 )
            // InternalRailSL.g:3209:2: rule__CrossingStatement__Group__0__Impl rule__CrossingStatement__Group__1
            {
            pushFollow(FOLLOW_27);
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
    // InternalRailSL.g:3216:1: rule__CrossingStatement__Group__0__Impl : ( ( rule__CrossingStatement__ModeAssignment_0 ) ) ;
    public final void rule__CrossingStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3220:1: ( ( ( rule__CrossingStatement__ModeAssignment_0 ) ) )
            // InternalRailSL.g:3221:1: ( ( rule__CrossingStatement__ModeAssignment_0 ) )
            {
            // InternalRailSL.g:3221:1: ( ( rule__CrossingStatement__ModeAssignment_0 ) )
            // InternalRailSL.g:3222:2: ( rule__CrossingStatement__ModeAssignment_0 )
            {
             before(grammarAccess.getCrossingStatementAccess().getModeAssignment_0()); 
            // InternalRailSL.g:3223:2: ( rule__CrossingStatement__ModeAssignment_0 )
            // InternalRailSL.g:3223:3: rule__CrossingStatement__ModeAssignment_0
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
    // InternalRailSL.g:3231:1: rule__CrossingStatement__Group__1 : rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2 ;
    public final void rule__CrossingStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3235:1: ( rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2 )
            // InternalRailSL.g:3236:2: rule__CrossingStatement__Group__1__Impl rule__CrossingStatement__Group__2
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
    // InternalRailSL.g:3243:1: rule__CrossingStatement__Group__1__Impl : ( 'crossing' ) ;
    public final void rule__CrossingStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3247:1: ( ( 'crossing' ) )
            // InternalRailSL.g:3248:1: ( 'crossing' )
            {
            // InternalRailSL.g:3248:1: ( 'crossing' )
            // InternalRailSL.g:3249:2: 'crossing'
            {
             before(grammarAccess.getCrossingStatementAccess().getCrossingKeyword_1()); 
            match(input,119,FOLLOW_2); 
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
    // InternalRailSL.g:3258:1: rule__CrossingStatement__Group__2 : rule__CrossingStatement__Group__2__Impl ;
    public final void rule__CrossingStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3262:1: ( rule__CrossingStatement__Group__2__Impl )
            // InternalRailSL.g:3263:2: rule__CrossingStatement__Group__2__Impl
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
    // InternalRailSL.g:3269:1: rule__CrossingStatement__Group__2__Impl : ( '.' ) ;
    public final void rule__CrossingStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3273:1: ( ( '.' ) )
            // InternalRailSL.g:3274:1: ( '.' )
            {
            // InternalRailSL.g:3274:1: ( '.' )
            // InternalRailSL.g:3275:2: '.'
            {
             before(grammarAccess.getCrossingStatementAccess().getFullStopKeyword_2()); 
            match(input,110,FOLLOW_2); 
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
    // InternalRailSL.g:3285:1: rule__LightStatement__Group__0 : rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1 ;
    public final void rule__LightStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3289:1: ( rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1 )
            // InternalRailSL.g:3290:2: rule__LightStatement__Group__0__Impl rule__LightStatement__Group__1
            {
            pushFollow(FOLLOW_28);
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
    // InternalRailSL.g:3297:1: rule__LightStatement__Group__0__Impl : ( ( rule__LightStatement__Alternatives_0 ) ) ;
    public final void rule__LightStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3301:1: ( ( ( rule__LightStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:3302:1: ( ( rule__LightStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:3302:1: ( ( rule__LightStatement__Alternatives_0 ) )
            // InternalRailSL.g:3303:2: ( rule__LightStatement__Alternatives_0 )
            {
             before(grammarAccess.getLightStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:3304:2: ( rule__LightStatement__Alternatives_0 )
            // InternalRailSL.g:3304:3: rule__LightStatement__Alternatives_0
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
    // InternalRailSL.g:3312:1: rule__LightStatement__Group__1 : rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2 ;
    public final void rule__LightStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3316:1: ( rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2 )
            // InternalRailSL.g:3317:2: rule__LightStatement__Group__1__Impl rule__LightStatement__Group__2
            {
            pushFollow(FOLLOW_17);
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
    // InternalRailSL.g:3324:1: rule__LightStatement__Group__1__Impl : ( 'light' ) ;
    public final void rule__LightStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3328:1: ( ( 'light' ) )
            // InternalRailSL.g:3329:1: ( 'light' )
            {
            // InternalRailSL.g:3329:1: ( 'light' )
            // InternalRailSL.g:3330:2: 'light'
            {
             before(grammarAccess.getLightStatementAccess().getLightKeyword_1()); 
            match(input,120,FOLLOW_2); 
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
    // InternalRailSL.g:3339:1: rule__LightStatement__Group__2 : rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3 ;
    public final void rule__LightStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3343:1: ( rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3 )
            // InternalRailSL.g:3344:2: rule__LightStatement__Group__2__Impl rule__LightStatement__Group__3
            {
            pushFollow(FOLLOW_29);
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
    // InternalRailSL.g:3351:1: rule__LightStatement__Group__2__Impl : ( ( rule__LightStatement__LightsAssignment_2 ) ) ;
    public final void rule__LightStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3355:1: ( ( ( rule__LightStatement__LightsAssignment_2 ) ) )
            // InternalRailSL.g:3356:1: ( ( rule__LightStatement__LightsAssignment_2 ) )
            {
            // InternalRailSL.g:3356:1: ( ( rule__LightStatement__LightsAssignment_2 ) )
            // InternalRailSL.g:3357:2: ( rule__LightStatement__LightsAssignment_2 )
            {
             before(grammarAccess.getLightStatementAccess().getLightsAssignment_2()); 
            // InternalRailSL.g:3358:2: ( rule__LightStatement__LightsAssignment_2 )
            // InternalRailSL.g:3358:3: rule__LightStatement__LightsAssignment_2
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
    // InternalRailSL.g:3366:1: rule__LightStatement__Group__3 : rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4 ;
    public final void rule__LightStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3370:1: ( rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4 )
            // InternalRailSL.g:3371:2: rule__LightStatement__Group__3__Impl rule__LightStatement__Group__4
            {
            pushFollow(FOLLOW_29);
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
    // InternalRailSL.g:3378:1: rule__LightStatement__Group__3__Impl : ( ( rule__LightStatement__Group_3__0 )* ) ;
    public final void rule__LightStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3382:1: ( ( ( rule__LightStatement__Group_3__0 )* ) )
            // InternalRailSL.g:3383:1: ( ( rule__LightStatement__Group_3__0 )* )
            {
            // InternalRailSL.g:3383:1: ( ( rule__LightStatement__Group_3__0 )* )
            // InternalRailSL.g:3384:2: ( rule__LightStatement__Group_3__0 )*
            {
             before(grammarAccess.getLightStatementAccess().getGroup_3()); 
            // InternalRailSL.g:3385:2: ( rule__LightStatement__Group_3__0 )*
            loop44:
            do {
                int alt44=2;
                int LA44_0 = input.LA(1);

                if ( ((LA44_0>=18 && LA44_0<=19)) ) {
                    alt44=1;
                }


                switch (alt44) {
            	case 1 :
            	    // InternalRailSL.g:3385:3: rule__LightStatement__Group_3__0
            	    {
            	    pushFollow(FOLLOW_11);
            	    rule__LightStatement__Group_3__0();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop44;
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
    // InternalRailSL.g:3393:1: rule__LightStatement__Group__4 : rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5 ;
    public final void rule__LightStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3397:1: ( rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5 )
            // InternalRailSL.g:3398:2: rule__LightStatement__Group__4__Impl rule__LightStatement__Group__5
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
    // InternalRailSL.g:3405:1: rule__LightStatement__Group__4__Impl : ( ( rule__LightStatement__StateAssignment_4 ) ) ;
    public final void rule__LightStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3409:1: ( ( ( rule__LightStatement__StateAssignment_4 ) ) )
            // InternalRailSL.g:3410:1: ( ( rule__LightStatement__StateAssignment_4 ) )
            {
            // InternalRailSL.g:3410:1: ( ( rule__LightStatement__StateAssignment_4 ) )
            // InternalRailSL.g:3411:2: ( rule__LightStatement__StateAssignment_4 )
            {
             before(grammarAccess.getLightStatementAccess().getStateAssignment_4()); 
            // InternalRailSL.g:3412:2: ( rule__LightStatement__StateAssignment_4 )
            // InternalRailSL.g:3412:3: rule__LightStatement__StateAssignment_4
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
    // InternalRailSL.g:3420:1: rule__LightStatement__Group__5 : rule__LightStatement__Group__5__Impl ;
    public final void rule__LightStatement__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3424:1: ( rule__LightStatement__Group__5__Impl )
            // InternalRailSL.g:3425:2: rule__LightStatement__Group__5__Impl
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
    // InternalRailSL.g:3431:1: rule__LightStatement__Group__5__Impl : ( '.' ) ;
    public final void rule__LightStatement__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3435:1: ( ( '.' ) )
            // InternalRailSL.g:3436:1: ( '.' )
            {
            // InternalRailSL.g:3436:1: ( '.' )
            // InternalRailSL.g:3437:2: '.'
            {
             before(grammarAccess.getLightStatementAccess().getFullStopKeyword_5()); 
            match(input,110,FOLLOW_2); 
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
    // InternalRailSL.g:3447:1: rule__LightStatement__Group_3__0 : rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1 ;
    public final void rule__LightStatement__Group_3__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3451:1: ( rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1 )
            // InternalRailSL.g:3452:2: rule__LightStatement__Group_3__0__Impl rule__LightStatement__Group_3__1
            {
            pushFollow(FOLLOW_17);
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
    // InternalRailSL.g:3459:1: rule__LightStatement__Group_3__0__Impl : ( ( rule__LightStatement__Alternatives_3_0 ) ) ;
    public final void rule__LightStatement__Group_3__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3463:1: ( ( ( rule__LightStatement__Alternatives_3_0 ) ) )
            // InternalRailSL.g:3464:1: ( ( rule__LightStatement__Alternatives_3_0 ) )
            {
            // InternalRailSL.g:3464:1: ( ( rule__LightStatement__Alternatives_3_0 ) )
            // InternalRailSL.g:3465:2: ( rule__LightStatement__Alternatives_3_0 )
            {
             before(grammarAccess.getLightStatementAccess().getAlternatives_3_0()); 
            // InternalRailSL.g:3466:2: ( rule__LightStatement__Alternatives_3_0 )
            // InternalRailSL.g:3466:3: rule__LightStatement__Alternatives_3_0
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
    // InternalRailSL.g:3474:1: rule__LightStatement__Group_3__1 : rule__LightStatement__Group_3__1__Impl ;
    public final void rule__LightStatement__Group_3__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3478:1: ( rule__LightStatement__Group_3__1__Impl )
            // InternalRailSL.g:3479:2: rule__LightStatement__Group_3__1__Impl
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
    // InternalRailSL.g:3485:1: rule__LightStatement__Group_3__1__Impl : ( ( rule__LightStatement__LightsAssignment_3_1 ) ) ;
    public final void rule__LightStatement__Group_3__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3489:1: ( ( ( rule__LightStatement__LightsAssignment_3_1 ) ) )
            // InternalRailSL.g:3490:1: ( ( rule__LightStatement__LightsAssignment_3_1 ) )
            {
            // InternalRailSL.g:3490:1: ( ( rule__LightStatement__LightsAssignment_3_1 ) )
            // InternalRailSL.g:3491:2: ( rule__LightStatement__LightsAssignment_3_1 )
            {
             before(grammarAccess.getLightStatementAccess().getLightsAssignment_3_1()); 
            // InternalRailSL.g:3492:2: ( rule__LightStatement__LightsAssignment_3_1 )
            // InternalRailSL.g:3492:3: rule__LightStatement__LightsAssignment_3_1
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


    // $ANTLR start "rule__BellStatement__Group__0"
    // InternalRailSL.g:3501:1: rule__BellStatement__Group__0 : rule__BellStatement__Group__0__Impl rule__BellStatement__Group__1 ;
    public final void rule__BellStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3505:1: ( rule__BellStatement__Group__0__Impl rule__BellStatement__Group__1 )
            // InternalRailSL.g:3506:2: rule__BellStatement__Group__0__Impl rule__BellStatement__Group__1
            {
            pushFollow(FOLLOW_30);
            rule__BellStatement__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BellStatement__Group__1();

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
    // $ANTLR end "rule__BellStatement__Group__0"


    // $ANTLR start "rule__BellStatement__Group__0__Impl"
    // InternalRailSL.g:3513:1: rule__BellStatement__Group__0__Impl : ( ( rule__BellStatement__MuterAssignment_0 ) ) ;
    public final void rule__BellStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3517:1: ( ( ( rule__BellStatement__MuterAssignment_0 ) ) )
            // InternalRailSL.g:3518:1: ( ( rule__BellStatement__MuterAssignment_0 ) )
            {
            // InternalRailSL.g:3518:1: ( ( rule__BellStatement__MuterAssignment_0 ) )
            // InternalRailSL.g:3519:2: ( rule__BellStatement__MuterAssignment_0 )
            {
             before(grammarAccess.getBellStatementAccess().getMuterAssignment_0()); 
            // InternalRailSL.g:3520:2: ( rule__BellStatement__MuterAssignment_0 )
            // InternalRailSL.g:3520:3: rule__BellStatement__MuterAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__BellStatement__MuterAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getBellStatementAccess().getMuterAssignment_0()); 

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
    // $ANTLR end "rule__BellStatement__Group__0__Impl"


    // $ANTLR start "rule__BellStatement__Group__1"
    // InternalRailSL.g:3528:1: rule__BellStatement__Group__1 : rule__BellStatement__Group__1__Impl rule__BellStatement__Group__2 ;
    public final void rule__BellStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3532:1: ( rule__BellStatement__Group__1__Impl rule__BellStatement__Group__2 )
            // InternalRailSL.g:3533:2: rule__BellStatement__Group__1__Impl rule__BellStatement__Group__2
            {
            pushFollow(FOLLOW_7);
            rule__BellStatement__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__BellStatement__Group__2();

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
    // $ANTLR end "rule__BellStatement__Group__1"


    // $ANTLR start "rule__BellStatement__Group__1__Impl"
    // InternalRailSL.g:3540:1: rule__BellStatement__Group__1__Impl : ( 'bell' ) ;
    public final void rule__BellStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3544:1: ( ( 'bell' ) )
            // InternalRailSL.g:3545:1: ( 'bell' )
            {
            // InternalRailSL.g:3545:1: ( 'bell' )
            // InternalRailSL.g:3546:2: 'bell'
            {
             before(grammarAccess.getBellStatementAccess().getBellKeyword_1()); 
            match(input,121,FOLLOW_2); 
             after(grammarAccess.getBellStatementAccess().getBellKeyword_1()); 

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
    // $ANTLR end "rule__BellStatement__Group__1__Impl"


    // $ANTLR start "rule__BellStatement__Group__2"
    // InternalRailSL.g:3555:1: rule__BellStatement__Group__2 : rule__BellStatement__Group__2__Impl ;
    public final void rule__BellStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3559:1: ( rule__BellStatement__Group__2__Impl )
            // InternalRailSL.g:3560:2: rule__BellStatement__Group__2__Impl
            {
            pushFollow(FOLLOW_2);
            rule__BellStatement__Group__2__Impl();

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
    // $ANTLR end "rule__BellStatement__Group__2"


    // $ANTLR start "rule__BellStatement__Group__2__Impl"
    // InternalRailSL.g:3566:1: rule__BellStatement__Group__2__Impl : ( '.' ) ;
    public final void rule__BellStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3570:1: ( ( '.' ) )
            // InternalRailSL.g:3571:1: ( '.' )
            {
            // InternalRailSL.g:3571:1: ( '.' )
            // InternalRailSL.g:3572:2: '.'
            {
             before(grammarAccess.getBellStatementAccess().getFullStopKeyword_2()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getBellStatementAccess().getFullStopKeyword_2()); 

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
    // $ANTLR end "rule__BellStatement__Group__2__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__0"
    // InternalRailSL.g:3582:1: rule__ConditionalStatement__Group__0 : rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1 ;
    public final void rule__ConditionalStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3586:1: ( rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1 )
            // InternalRailSL.g:3587:2: rule__ConditionalStatement__Group__0__Impl rule__ConditionalStatement__Group__1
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
    // InternalRailSL.g:3594:1: rule__ConditionalStatement__Group__0__Impl : ( ( rule__ConditionalStatement__Alternatives_0 ) ) ;
    public final void rule__ConditionalStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3598:1: ( ( ( rule__ConditionalStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:3599:1: ( ( rule__ConditionalStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:3599:1: ( ( rule__ConditionalStatement__Alternatives_0 ) )
            // InternalRailSL.g:3600:2: ( rule__ConditionalStatement__Alternatives_0 )
            {
             before(grammarAccess.getConditionalStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:3601:2: ( rule__ConditionalStatement__Alternatives_0 )
            // InternalRailSL.g:3601:3: rule__ConditionalStatement__Alternatives_0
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
    // InternalRailSL.g:3609:1: rule__ConditionalStatement__Group__1 : rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2 ;
    public final void rule__ConditionalStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3613:1: ( rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2 )
            // InternalRailSL.g:3614:2: rule__ConditionalStatement__Group__1__Impl rule__ConditionalStatement__Group__2
            {
            pushFollow(FOLLOW_31);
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
    // InternalRailSL.g:3621:1: rule__ConditionalStatement__Group__1__Impl : ( ':' ) ;
    public final void rule__ConditionalStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3625:1: ( ( ':' ) )
            // InternalRailSL.g:3626:1: ( ':' )
            {
            // InternalRailSL.g:3626:1: ( ':' )
            // InternalRailSL.g:3627:2: ':'
            {
             before(grammarAccess.getConditionalStatementAccess().getColonKeyword_1()); 
            match(input,109,FOLLOW_2); 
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
    // InternalRailSL.g:3636:1: rule__ConditionalStatement__Group__2 : rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3 ;
    public final void rule__ConditionalStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3640:1: ( rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3 )
            // InternalRailSL.g:3641:2: rule__ConditionalStatement__Group__2__Impl rule__ConditionalStatement__Group__3
            {
            pushFollow(FOLLOW_5);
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
    // InternalRailSL.g:3648:1: rule__ConditionalStatement__Group__2__Impl : ( ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ( ( rule__ConditionalStatement__LinesAssignment_2 )* ) ) ;
    public final void rule__ConditionalStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3652:1: ( ( ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ( ( rule__ConditionalStatement__LinesAssignment_2 )* ) ) )
            // InternalRailSL.g:3653:1: ( ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ( ( rule__ConditionalStatement__LinesAssignment_2 )* ) )
            {
            // InternalRailSL.g:3653:1: ( ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ( ( rule__ConditionalStatement__LinesAssignment_2 )* ) )
            // InternalRailSL.g:3654:2: ( ( rule__ConditionalStatement__LinesAssignment_2 ) ) ( ( rule__ConditionalStatement__LinesAssignment_2 )* )
            {
            // InternalRailSL.g:3654:2: ( ( rule__ConditionalStatement__LinesAssignment_2 ) )
            // InternalRailSL.g:3655:3: ( rule__ConditionalStatement__LinesAssignment_2 )
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 
            // InternalRailSL.g:3656:3: ( rule__ConditionalStatement__LinesAssignment_2 )
            // InternalRailSL.g:3656:4: rule__ConditionalStatement__LinesAssignment_2
            {
            pushFollow(FOLLOW_32);
            rule__ConditionalStatement__LinesAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 

            }

            // InternalRailSL.g:3659:2: ( ( rule__ConditionalStatement__LinesAssignment_2 )* )
            // InternalRailSL.g:3660:3: ( rule__ConditionalStatement__LinesAssignment_2 )*
            {
             before(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 
            // InternalRailSL.g:3661:3: ( rule__ConditionalStatement__LinesAssignment_2 )*
            loop45:
            do {
                int alt45=2;
                int LA45_0 = input.LA(1);

                if ( (LA45_0==RULE_INT||(LA45_0>=26 && LA45_0<=27)||LA45_0==115) ) {
                    alt45=1;
                }


                switch (alt45) {
            	case 1 :
            	    // InternalRailSL.g:3661:4: rule__ConditionalStatement__LinesAssignment_2
            	    {
            	    pushFollow(FOLLOW_32);
            	    rule__ConditionalStatement__LinesAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop45;
                }
            } while (true);

             after(grammarAccess.getConditionalStatementAccess().getLinesAssignment_2()); 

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
    // $ANTLR end "rule__ConditionalStatement__Group__2__Impl"


    // $ANTLR start "rule__ConditionalStatement__Group__3"
    // InternalRailSL.g:3670:1: rule__ConditionalStatement__Group__3 : rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4 ;
    public final void rule__ConditionalStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3674:1: ( rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4 )
            // InternalRailSL.g:3675:2: rule__ConditionalStatement__Group__3__Impl rule__ConditionalStatement__Group__4
            {
            pushFollow(FOLLOW_7);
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
    // InternalRailSL.g:3682:1: rule__ConditionalStatement__Group__3__Impl : ( ruleBlockEnd ) ;
    public final void rule__ConditionalStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3686:1: ( ( ruleBlockEnd ) )
            // InternalRailSL.g:3687:1: ( ruleBlockEnd )
            {
            // InternalRailSL.g:3687:1: ( ruleBlockEnd )
            // InternalRailSL.g:3688:2: ruleBlockEnd
            {
             before(grammarAccess.getConditionalStatementAccess().getBlockEndParserRuleCall_3()); 
            pushFollow(FOLLOW_2);
            ruleBlockEnd();

            state._fsp--;

             after(grammarAccess.getConditionalStatementAccess().getBlockEndParserRuleCall_3()); 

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
    // InternalRailSL.g:3697:1: rule__ConditionalStatement__Group__4 : rule__ConditionalStatement__Group__4__Impl ;
    public final void rule__ConditionalStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3701:1: ( rule__ConditionalStatement__Group__4__Impl )
            // InternalRailSL.g:3702:2: rule__ConditionalStatement__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalStatement__Group__4__Impl();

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
    // InternalRailSL.g:3708:1: rule__ConditionalStatement__Group__4__Impl : ( '.' ) ;
    public final void rule__ConditionalStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3712:1: ( ( '.' ) )
            // InternalRailSL.g:3713:1: ( '.' )
            {
            // InternalRailSL.g:3713:1: ( '.' )
            // InternalRailSL.g:3714:2: '.'
            {
             before(grammarAccess.getConditionalStatementAccess().getFullStopKeyword_4()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getConditionalStatementAccess().getFullStopKeyword_4()); 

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


    // $ANTLR start "rule__ContactConditionalLine__Group__0"
    // InternalRailSL.g:3724:1: rule__ContactConditionalLine__Group__0 : rule__ContactConditionalLine__Group__0__Impl rule__ContactConditionalLine__Group__1 ;
    public final void rule__ContactConditionalLine__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3728:1: ( rule__ContactConditionalLine__Group__0__Impl rule__ContactConditionalLine__Group__1 )
            // InternalRailSL.g:3729:2: rule__ContactConditionalLine__Group__0__Impl rule__ContactConditionalLine__Group__1
            {
            pushFollow(FOLLOW_22);
            rule__ContactConditionalLine__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__1();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__0"


    // $ANTLR start "rule__ContactConditionalLine__Group__0__Impl"
    // InternalRailSL.g:3736:1: rule__ContactConditionalLine__Group__0__Impl : ( ( rule__ContactConditionalLine__Alternatives_0 ) ) ;
    public final void rule__ContactConditionalLine__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3740:1: ( ( ( rule__ContactConditionalLine__Alternatives_0 ) ) )
            // InternalRailSL.g:3741:1: ( ( rule__ContactConditionalLine__Alternatives_0 ) )
            {
            // InternalRailSL.g:3741:1: ( ( rule__ContactConditionalLine__Alternatives_0 ) )
            // InternalRailSL.g:3742:2: ( rule__ContactConditionalLine__Alternatives_0 )
            {
             before(grammarAccess.getContactConditionalLineAccess().getAlternatives_0()); 
            // InternalRailSL.g:3743:2: ( rule__ContactConditionalLine__Alternatives_0 )
            // InternalRailSL.g:3743:3: rule__ContactConditionalLine__Alternatives_0
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Alternatives_0();

            state._fsp--;


            }

             after(grammarAccess.getContactConditionalLineAccess().getAlternatives_0()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__0__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__1"
    // InternalRailSL.g:3751:1: rule__ContactConditionalLine__Group__1 : rule__ContactConditionalLine__Group__1__Impl rule__ContactConditionalLine__Group__2 ;
    public final void rule__ContactConditionalLine__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3755:1: ( rule__ContactConditionalLine__Group__1__Impl rule__ContactConditionalLine__Group__2 )
            // InternalRailSL.g:3756:2: rule__ContactConditionalLine__Group__1__Impl rule__ContactConditionalLine__Group__2
            {
            pushFollow(FOLLOW_23);
            rule__ContactConditionalLine__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__2();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__1"


    // $ANTLR start "rule__ContactConditionalLine__Group__1__Impl"
    // InternalRailSL.g:3763:1: rule__ContactConditionalLine__Group__1__Impl : ( ( rule__ContactConditionalLine__ContactAssignment_1 ) ) ;
    public final void rule__ContactConditionalLine__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3767:1: ( ( ( rule__ContactConditionalLine__ContactAssignment_1 ) ) )
            // InternalRailSL.g:3768:1: ( ( rule__ContactConditionalLine__ContactAssignment_1 ) )
            {
            // InternalRailSL.g:3768:1: ( ( rule__ContactConditionalLine__ContactAssignment_1 ) )
            // InternalRailSL.g:3769:2: ( rule__ContactConditionalLine__ContactAssignment_1 )
            {
             before(grammarAccess.getContactConditionalLineAccess().getContactAssignment_1()); 
            // InternalRailSL.g:3770:2: ( rule__ContactConditionalLine__ContactAssignment_1 )
            // InternalRailSL.g:3770:3: rule__ContactConditionalLine__ContactAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__ContactAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getContactConditionalLineAccess().getContactAssignment_1()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__1__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__2"
    // InternalRailSL.g:3778:1: rule__ContactConditionalLine__Group__2 : rule__ContactConditionalLine__Group__2__Impl rule__ContactConditionalLine__Group__3 ;
    public final void rule__ContactConditionalLine__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3782:1: ( rule__ContactConditionalLine__Group__2__Impl rule__ContactConditionalLine__Group__3 )
            // InternalRailSL.g:3783:2: rule__ContactConditionalLine__Group__2__Impl rule__ContactConditionalLine__Group__3
            {
            pushFollow(FOLLOW_24);
            rule__ContactConditionalLine__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__3();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__2"


    // $ANTLR start "rule__ContactConditionalLine__Group__2__Impl"
    // InternalRailSL.g:3790:1: rule__ContactConditionalLine__Group__2__Impl : ( 'contact' ) ;
    public final void rule__ContactConditionalLine__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3794:1: ( ( 'contact' ) )
            // InternalRailSL.g:3795:1: ( 'contact' )
            {
            // InternalRailSL.g:3795:1: ( 'contact' )
            // InternalRailSL.g:3796:2: 'contact'
            {
             before(grammarAccess.getContactConditionalLineAccess().getContactKeyword_2()); 
            match(input,116,FOLLOW_2); 
             after(grammarAccess.getContactConditionalLineAccess().getContactKeyword_2()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__2__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__3"
    // InternalRailSL.g:3805:1: rule__ContactConditionalLine__Group__3 : rule__ContactConditionalLine__Group__3__Impl rule__ContactConditionalLine__Group__4 ;
    public final void rule__ContactConditionalLine__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3809:1: ( rule__ContactConditionalLine__Group__3__Impl rule__ContactConditionalLine__Group__4 )
            // InternalRailSL.g:3810:2: rule__ContactConditionalLine__Group__3__Impl rule__ContactConditionalLine__Group__4
            {
            pushFollow(FOLLOW_24);
            rule__ContactConditionalLine__Group__3__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__4();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__3"


    // $ANTLR start "rule__ContactConditionalLine__Group__3__Impl"
    // InternalRailSL.g:3817:1: rule__ContactConditionalLine__Group__3__Impl : ( ( 'of' )? ) ;
    public final void rule__ContactConditionalLine__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3821:1: ( ( ( 'of' )? ) )
            // InternalRailSL.g:3822:1: ( ( 'of' )? )
            {
            // InternalRailSL.g:3822:1: ( ( 'of' )? )
            // InternalRailSL.g:3823:2: ( 'of' )?
            {
             before(grammarAccess.getContactConditionalLineAccess().getOfKeyword_3()); 
            // InternalRailSL.g:3824:2: ( 'of' )?
            int alt46=2;
            int LA46_0 = input.LA(1);

            if ( (LA46_0==117) ) {
                alt46=1;
            }
            switch (alt46) {
                case 1 :
                    // InternalRailSL.g:3824:3: 'of'
                    {
                    match(input,117,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getContactConditionalLineAccess().getOfKeyword_3()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__3__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__4"
    // InternalRailSL.g:3832:1: rule__ContactConditionalLine__Group__4 : rule__ContactConditionalLine__Group__4__Impl rule__ContactConditionalLine__Group__5 ;
    public final void rule__ContactConditionalLine__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3836:1: ( rule__ContactConditionalLine__Group__4__Impl rule__ContactConditionalLine__Group__5 )
            // InternalRailSL.g:3837:2: rule__ContactConditionalLine__Group__4__Impl rule__ContactConditionalLine__Group__5
            {
            pushFollow(FOLLOW_25);
            rule__ContactConditionalLine__Group__4__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__5();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__4"


    // $ANTLR start "rule__ContactConditionalLine__Group__4__Impl"
    // InternalRailSL.g:3844:1: rule__ContactConditionalLine__Group__4__Impl : ( ( rule__ContactConditionalLine__SegmentAssignment_4 ) ) ;
    public final void rule__ContactConditionalLine__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3848:1: ( ( ( rule__ContactConditionalLine__SegmentAssignment_4 ) ) )
            // InternalRailSL.g:3849:1: ( ( rule__ContactConditionalLine__SegmentAssignment_4 ) )
            {
            // InternalRailSL.g:3849:1: ( ( rule__ContactConditionalLine__SegmentAssignment_4 ) )
            // InternalRailSL.g:3850:2: ( rule__ContactConditionalLine__SegmentAssignment_4 )
            {
             before(grammarAccess.getContactConditionalLineAccess().getSegmentAssignment_4()); 
            // InternalRailSL.g:3851:2: ( rule__ContactConditionalLine__SegmentAssignment_4 )
            // InternalRailSL.g:3851:3: rule__ContactConditionalLine__SegmentAssignment_4
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__SegmentAssignment_4();

            state._fsp--;


            }

             after(grammarAccess.getContactConditionalLineAccess().getSegmentAssignment_4()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__4__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__5"
    // InternalRailSL.g:3859:1: rule__ContactConditionalLine__Group__5 : rule__ContactConditionalLine__Group__5__Impl rule__ContactConditionalLine__Group__6 ;
    public final void rule__ContactConditionalLine__Group__5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3863:1: ( rule__ContactConditionalLine__Group__5__Impl rule__ContactConditionalLine__Group__6 )
            // InternalRailSL.g:3864:2: rule__ContactConditionalLine__Group__5__Impl rule__ContactConditionalLine__Group__6
            {
            pushFollow(FOLLOW_26);
            rule__ContactConditionalLine__Group__5__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__6();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__5"


    // $ANTLR start "rule__ContactConditionalLine__Group__5__Impl"
    // InternalRailSL.g:3871:1: rule__ContactConditionalLine__Group__5__Impl : ( 'is' ) ;
    public final void rule__ContactConditionalLine__Group__5__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3875:1: ( ( 'is' ) )
            // InternalRailSL.g:3876:1: ( 'is' )
            {
            // InternalRailSL.g:3876:1: ( 'is' )
            // InternalRailSL.g:3877:2: 'is'
            {
             before(grammarAccess.getContactConditionalLineAccess().getIsKeyword_5()); 
            match(input,118,FOLLOW_2); 
             after(grammarAccess.getContactConditionalLineAccess().getIsKeyword_5()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__5__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__6"
    // InternalRailSL.g:3886:1: rule__ContactConditionalLine__Group__6 : rule__ContactConditionalLine__Group__6__Impl rule__ContactConditionalLine__Group__7 ;
    public final void rule__ContactConditionalLine__Group__6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3890:1: ( rule__ContactConditionalLine__Group__6__Impl rule__ContactConditionalLine__Group__7 )
            // InternalRailSL.g:3891:2: rule__ContactConditionalLine__Group__6__Impl rule__ContactConditionalLine__Group__7
            {
            pushFollow(FOLLOW_3);
            rule__ContactConditionalLine__Group__6__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__7();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__6"


    // $ANTLR start "rule__ContactConditionalLine__Group__6__Impl"
    // InternalRailSL.g:3898:1: rule__ContactConditionalLine__Group__6__Impl : ( ( rule__ContactConditionalLine__EventAssignment_6 ) ) ;
    public final void rule__ContactConditionalLine__Group__6__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3902:1: ( ( ( rule__ContactConditionalLine__EventAssignment_6 ) ) )
            // InternalRailSL.g:3903:1: ( ( rule__ContactConditionalLine__EventAssignment_6 ) )
            {
            // InternalRailSL.g:3903:1: ( ( rule__ContactConditionalLine__EventAssignment_6 ) )
            // InternalRailSL.g:3904:2: ( rule__ContactConditionalLine__EventAssignment_6 )
            {
             before(grammarAccess.getContactConditionalLineAccess().getEventAssignment_6()); 
            // InternalRailSL.g:3905:2: ( rule__ContactConditionalLine__EventAssignment_6 )
            // InternalRailSL.g:3905:3: rule__ContactConditionalLine__EventAssignment_6
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__EventAssignment_6();

            state._fsp--;


            }

             after(grammarAccess.getContactConditionalLineAccess().getEventAssignment_6()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__6__Impl"


    // $ANTLR start "rule__ContactConditionalLine__Group__7"
    // InternalRailSL.g:3913:1: rule__ContactConditionalLine__Group__7 : rule__ContactConditionalLine__Group__7__Impl ;
    public final void rule__ContactConditionalLine__Group__7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3917:1: ( rule__ContactConditionalLine__Group__7__Impl )
            // InternalRailSL.g:3918:2: rule__ContactConditionalLine__Group__7__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ContactConditionalLine__Group__7__Impl();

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
    // $ANTLR end "rule__ContactConditionalLine__Group__7"


    // $ANTLR start "rule__ContactConditionalLine__Group__7__Impl"
    // InternalRailSL.g:3924:1: rule__ContactConditionalLine__Group__7__Impl : ( ':' ) ;
    public final void rule__ContactConditionalLine__Group__7__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3928:1: ( ( ':' ) )
            // InternalRailSL.g:3929:1: ( ':' )
            {
            // InternalRailSL.g:3929:1: ( ':' )
            // InternalRailSL.g:3930:2: ':'
            {
             before(grammarAccess.getContactConditionalLineAccess().getColonKeyword_7()); 
            match(input,109,FOLLOW_2); 
             after(grammarAccess.getContactConditionalLineAccess().getColonKeyword_7()); 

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
    // $ANTLR end "rule__ContactConditionalLine__Group__7__Impl"


    // $ANTLR start "rule__TimeConditionalLine__Group__0"
    // InternalRailSL.g:3940:1: rule__TimeConditionalLine__Group__0 : rule__TimeConditionalLine__Group__0__Impl rule__TimeConditionalLine__Group__1 ;
    public final void rule__TimeConditionalLine__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3944:1: ( rule__TimeConditionalLine__Group__0__Impl rule__TimeConditionalLine__Group__1 )
            // InternalRailSL.g:3945:2: rule__TimeConditionalLine__Group__0__Impl rule__TimeConditionalLine__Group__1
            {
            pushFollow(FOLLOW_31);
            rule__TimeConditionalLine__Group__0__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Group__1();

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
    // $ANTLR end "rule__TimeConditionalLine__Group__0"


    // $ANTLR start "rule__TimeConditionalLine__Group__0__Impl"
    // InternalRailSL.g:3952:1: rule__TimeConditionalLine__Group__0__Impl : ( ( 'for' )? ) ;
    public final void rule__TimeConditionalLine__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3956:1: ( ( ( 'for' )? ) )
            // InternalRailSL.g:3957:1: ( ( 'for' )? )
            {
            // InternalRailSL.g:3957:1: ( ( 'for' )? )
            // InternalRailSL.g:3958:2: ( 'for' )?
            {
             before(grammarAccess.getTimeConditionalLineAccess().getForKeyword_0()); 
            // InternalRailSL.g:3959:2: ( 'for' )?
            int alt47=2;
            int LA47_0 = input.LA(1);

            if ( (LA47_0==115) ) {
                alt47=1;
            }
            switch (alt47) {
                case 1 :
                    // InternalRailSL.g:3959:3: 'for'
                    {
                    match(input,115,FOLLOW_2); 

                    }
                    break;

            }

             after(grammarAccess.getTimeConditionalLineAccess().getForKeyword_0()); 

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
    // $ANTLR end "rule__TimeConditionalLine__Group__0__Impl"


    // $ANTLR start "rule__TimeConditionalLine__Group__1"
    // InternalRailSL.g:3967:1: rule__TimeConditionalLine__Group__1 : rule__TimeConditionalLine__Group__1__Impl rule__TimeConditionalLine__Group__2 ;
    public final void rule__TimeConditionalLine__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3971:1: ( rule__TimeConditionalLine__Group__1__Impl rule__TimeConditionalLine__Group__2 )
            // InternalRailSL.g:3972:2: rule__TimeConditionalLine__Group__1__Impl rule__TimeConditionalLine__Group__2
            {
            pushFollow(FOLLOW_20);
            rule__TimeConditionalLine__Group__1__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Group__2();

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
    // $ANTLR end "rule__TimeConditionalLine__Group__1"


    // $ANTLR start "rule__TimeConditionalLine__Group__1__Impl"
    // InternalRailSL.g:3979:1: rule__TimeConditionalLine__Group__1__Impl : ( ( rule__TimeConditionalLine__TimeAssignment_1 ) ) ;
    public final void rule__TimeConditionalLine__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3983:1: ( ( ( rule__TimeConditionalLine__TimeAssignment_1 ) ) )
            // InternalRailSL.g:3984:1: ( ( rule__TimeConditionalLine__TimeAssignment_1 ) )
            {
            // InternalRailSL.g:3984:1: ( ( rule__TimeConditionalLine__TimeAssignment_1 ) )
            // InternalRailSL.g:3985:2: ( rule__TimeConditionalLine__TimeAssignment_1 )
            {
             before(grammarAccess.getTimeConditionalLineAccess().getTimeAssignment_1()); 
            // InternalRailSL.g:3986:2: ( rule__TimeConditionalLine__TimeAssignment_1 )
            // InternalRailSL.g:3986:3: rule__TimeConditionalLine__TimeAssignment_1
            {
            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__TimeAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getTimeConditionalLineAccess().getTimeAssignment_1()); 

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
    // $ANTLR end "rule__TimeConditionalLine__Group__1__Impl"


    // $ANTLR start "rule__TimeConditionalLine__Group__2"
    // InternalRailSL.g:3994:1: rule__TimeConditionalLine__Group__2 : rule__TimeConditionalLine__Group__2__Impl rule__TimeConditionalLine__Group__3 ;
    public final void rule__TimeConditionalLine__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:3998:1: ( rule__TimeConditionalLine__Group__2__Impl rule__TimeConditionalLine__Group__3 )
            // InternalRailSL.g:3999:2: rule__TimeConditionalLine__Group__2__Impl rule__TimeConditionalLine__Group__3
            {
            pushFollow(FOLLOW_3);
            rule__TimeConditionalLine__Group__2__Impl();

            state._fsp--;

            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Group__3();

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
    // $ANTLR end "rule__TimeConditionalLine__Group__2"


    // $ANTLR start "rule__TimeConditionalLine__Group__2__Impl"
    // InternalRailSL.g:4006:1: rule__TimeConditionalLine__Group__2__Impl : ( ( rule__TimeConditionalLine__Alternatives_2 ) ) ;
    public final void rule__TimeConditionalLine__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4010:1: ( ( ( rule__TimeConditionalLine__Alternatives_2 ) ) )
            // InternalRailSL.g:4011:1: ( ( rule__TimeConditionalLine__Alternatives_2 ) )
            {
            // InternalRailSL.g:4011:1: ( ( rule__TimeConditionalLine__Alternatives_2 ) )
            // InternalRailSL.g:4012:2: ( rule__TimeConditionalLine__Alternatives_2 )
            {
             before(grammarAccess.getTimeConditionalLineAccess().getAlternatives_2()); 
            // InternalRailSL.g:4013:2: ( rule__TimeConditionalLine__Alternatives_2 )
            // InternalRailSL.g:4013:3: rule__TimeConditionalLine__Alternatives_2
            {
            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Alternatives_2();

            state._fsp--;


            }

             after(grammarAccess.getTimeConditionalLineAccess().getAlternatives_2()); 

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
    // $ANTLR end "rule__TimeConditionalLine__Group__2__Impl"


    // $ANTLR start "rule__TimeConditionalLine__Group__3"
    // InternalRailSL.g:4021:1: rule__TimeConditionalLine__Group__3 : rule__TimeConditionalLine__Group__3__Impl ;
    public final void rule__TimeConditionalLine__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4025:1: ( rule__TimeConditionalLine__Group__3__Impl )
            // InternalRailSL.g:4026:2: rule__TimeConditionalLine__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__TimeConditionalLine__Group__3__Impl();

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
    // $ANTLR end "rule__TimeConditionalLine__Group__3"


    // $ANTLR start "rule__TimeConditionalLine__Group__3__Impl"
    // InternalRailSL.g:4032:1: rule__TimeConditionalLine__Group__3__Impl : ( ':' ) ;
    public final void rule__TimeConditionalLine__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4036:1: ( ( ':' ) )
            // InternalRailSL.g:4037:1: ( ':' )
            {
            // InternalRailSL.g:4037:1: ( ':' )
            // InternalRailSL.g:4038:2: ':'
            {
             before(grammarAccess.getTimeConditionalLineAccess().getColonKeyword_3()); 
            match(input,109,FOLLOW_2); 
             after(grammarAccess.getTimeConditionalLineAccess().getColonKeyword_3()); 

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
    // $ANTLR end "rule__TimeConditionalLine__Group__3__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__0"
    // InternalRailSL.g:4048:1: rule__ConditionalLine__Group__0 : rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1 ;
    public final void rule__ConditionalLine__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4052:1: ( rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1 )
            // InternalRailSL.g:4053:2: rule__ConditionalLine__Group__0__Impl rule__ConditionalLine__Group__1
            {
            pushFollow(FOLLOW_4);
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
    // InternalRailSL.g:4060:1: rule__ConditionalLine__Group__0__Impl : ( ( rule__ConditionalLine__ConditionsAssignment_0 ) ) ;
    public final void rule__ConditionalLine__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4064:1: ( ( ( rule__ConditionalLine__ConditionsAssignment_0 ) ) )
            // InternalRailSL.g:4065:1: ( ( rule__ConditionalLine__ConditionsAssignment_0 ) )
            {
            // InternalRailSL.g:4065:1: ( ( rule__ConditionalLine__ConditionsAssignment_0 ) )
            // InternalRailSL.g:4066:2: ( rule__ConditionalLine__ConditionsAssignment_0 )
            {
             before(grammarAccess.getConditionalLineAccess().getConditionsAssignment_0()); 
            // InternalRailSL.g:4067:2: ( rule__ConditionalLine__ConditionsAssignment_0 )
            // InternalRailSL.g:4067:3: rule__ConditionalLine__ConditionsAssignment_0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__ConditionsAssignment_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getConditionsAssignment_0()); 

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
    // InternalRailSL.g:4075:1: rule__ConditionalLine__Group__1 : rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2 ;
    public final void rule__ConditionalLine__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4079:1: ( rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2 )
            // InternalRailSL.g:4080:2: rule__ConditionalLine__Group__1__Impl rule__ConditionalLine__Group__2
            {
            pushFollow(FOLLOW_33);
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
    // InternalRailSL.g:4087:1: rule__ConditionalLine__Group__1__Impl : ( ( ( rule__ConditionalLine__StatementsAssignment_1 ) ) ( ( rule__ConditionalLine__StatementsAssignment_1 )* ) ) ;
    public final void rule__ConditionalLine__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4091:1: ( ( ( ( rule__ConditionalLine__StatementsAssignment_1 ) ) ( ( rule__ConditionalLine__StatementsAssignment_1 )* ) ) )
            // InternalRailSL.g:4092:1: ( ( ( rule__ConditionalLine__StatementsAssignment_1 ) ) ( ( rule__ConditionalLine__StatementsAssignment_1 )* ) )
            {
            // InternalRailSL.g:4092:1: ( ( ( rule__ConditionalLine__StatementsAssignment_1 ) ) ( ( rule__ConditionalLine__StatementsAssignment_1 )* ) )
            // InternalRailSL.g:4093:2: ( ( rule__ConditionalLine__StatementsAssignment_1 ) ) ( ( rule__ConditionalLine__StatementsAssignment_1 )* )
            {
            // InternalRailSL.g:4093:2: ( ( rule__ConditionalLine__StatementsAssignment_1 ) )
            // InternalRailSL.g:4094:3: ( rule__ConditionalLine__StatementsAssignment_1 )
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsAssignment_1()); 
            // InternalRailSL.g:4095:3: ( rule__ConditionalLine__StatementsAssignment_1 )
            // InternalRailSL.g:4095:4: rule__ConditionalLine__StatementsAssignment_1
            {
            pushFollow(FOLLOW_6);
            rule__ConditionalLine__StatementsAssignment_1();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getStatementsAssignment_1()); 

            }

            // InternalRailSL.g:4098:2: ( ( rule__ConditionalLine__StatementsAssignment_1 )* )
            // InternalRailSL.g:4099:3: ( rule__ConditionalLine__StatementsAssignment_1 )*
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsAssignment_1()); 
            // InternalRailSL.g:4100:3: ( rule__ConditionalLine__StatementsAssignment_1 )*
            loop48:
            do {
                int alt48=2;
                int LA48_0 = input.LA(1);

                if ( ((LA48_0>=12 && LA48_0<=13)||(LA48_0>=16 && LA48_0<=17)||(LA48_0>=20 && LA48_0<=21)||(LA48_0>=24 && LA48_0<=25)||(LA48_0>=28 && LA48_0<=29)||(LA48_0>=39 && LA48_0<=46)) ) {
                    alt48=1;
                }


                switch (alt48) {
            	case 1 :
            	    // InternalRailSL.g:4100:4: rule__ConditionalLine__StatementsAssignment_1
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__ConditionalLine__StatementsAssignment_1();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop48;
                }
            } while (true);

             after(grammarAccess.getConditionalLineAccess().getStatementsAssignment_1()); 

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
    // $ANTLR end "rule__ConditionalLine__Group__1__Impl"


    // $ANTLR start "rule__ConditionalLine__Group__2"
    // InternalRailSL.g:4109:1: rule__ConditionalLine__Group__2 : rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3 ;
    public final void rule__ConditionalLine__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4113:1: ( rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3 )
            // InternalRailSL.g:4114:2: rule__ConditionalLine__Group__2__Impl rule__ConditionalLine__Group__3
            {
            pushFollow(FOLLOW_7);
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
    // InternalRailSL.g:4121:1: rule__ConditionalLine__Group__2__Impl : ( ( rule__ConditionalLine__EndAssignment_2 ) ) ;
    public final void rule__ConditionalLine__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4125:1: ( ( ( rule__ConditionalLine__EndAssignment_2 ) ) )
            // InternalRailSL.g:4126:1: ( ( rule__ConditionalLine__EndAssignment_2 ) )
            {
            // InternalRailSL.g:4126:1: ( ( rule__ConditionalLine__EndAssignment_2 ) )
            // InternalRailSL.g:4127:2: ( rule__ConditionalLine__EndAssignment_2 )
            {
             before(grammarAccess.getConditionalLineAccess().getEndAssignment_2()); 
            // InternalRailSL.g:4128:2: ( rule__ConditionalLine__EndAssignment_2 )
            // InternalRailSL.g:4128:3: rule__ConditionalLine__EndAssignment_2
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__EndAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getEndAssignment_2()); 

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
    // InternalRailSL.g:4136:1: rule__ConditionalLine__Group__3 : rule__ConditionalLine__Group__3__Impl ;
    public final void rule__ConditionalLine__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4140:1: ( rule__ConditionalLine__Group__3__Impl )
            // InternalRailSL.g:4141:2: rule__ConditionalLine__Group__3__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__Group__3__Impl();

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
    // InternalRailSL.g:4147:1: rule__ConditionalLine__Group__3__Impl : ( '.' ) ;
    public final void rule__ConditionalLine__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4151:1: ( ( '.' ) )
            // InternalRailSL.g:4152:1: ( '.' )
            {
            // InternalRailSL.g:4152:1: ( '.' )
            // InternalRailSL.g:4153:2: '.'
            {
             before(grammarAccess.getConditionalLineAccess().getFullStopKeyword_3()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getConditionalLineAccess().getFullStopKeyword_3()); 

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


    // $ANTLR start "rule__ParallelStatement__Group__0"
    // InternalRailSL.g:4163:1: rule__ParallelStatement__Group__0 : rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1 ;
    public final void rule__ParallelStatement__Group__0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4167:1: ( rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1 )
            // InternalRailSL.g:4168:2: rule__ParallelStatement__Group__0__Impl rule__ParallelStatement__Group__1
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
    // InternalRailSL.g:4175:1: rule__ParallelStatement__Group__0__Impl : ( ( rule__ParallelStatement__Alternatives_0 ) ) ;
    public final void rule__ParallelStatement__Group__0__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4179:1: ( ( ( rule__ParallelStatement__Alternatives_0 ) ) )
            // InternalRailSL.g:4180:1: ( ( rule__ParallelStatement__Alternatives_0 ) )
            {
            // InternalRailSL.g:4180:1: ( ( rule__ParallelStatement__Alternatives_0 ) )
            // InternalRailSL.g:4181:2: ( rule__ParallelStatement__Alternatives_0 )
            {
             before(grammarAccess.getParallelStatementAccess().getAlternatives_0()); 
            // InternalRailSL.g:4182:2: ( rule__ParallelStatement__Alternatives_0 )
            // InternalRailSL.g:4182:3: rule__ParallelStatement__Alternatives_0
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
    // InternalRailSL.g:4190:1: rule__ParallelStatement__Group__1 : rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2 ;
    public final void rule__ParallelStatement__Group__1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4194:1: ( rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2 )
            // InternalRailSL.g:4195:2: rule__ParallelStatement__Group__1__Impl rule__ParallelStatement__Group__2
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
    // InternalRailSL.g:4202:1: rule__ParallelStatement__Group__1__Impl : ( ':' ) ;
    public final void rule__ParallelStatement__Group__1__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4206:1: ( ( ':' ) )
            // InternalRailSL.g:4207:1: ( ':' )
            {
            // InternalRailSL.g:4207:1: ( ':' )
            // InternalRailSL.g:4208:2: ':'
            {
             before(grammarAccess.getParallelStatementAccess().getColonKeyword_1()); 
            match(input,109,FOLLOW_2); 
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
    // InternalRailSL.g:4217:1: rule__ParallelStatement__Group__2 : rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3 ;
    public final void rule__ParallelStatement__Group__2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4221:1: ( rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3 )
            // InternalRailSL.g:4222:2: rule__ParallelStatement__Group__2__Impl rule__ParallelStatement__Group__3
            {
            pushFollow(FOLLOW_34);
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
    // InternalRailSL.g:4229:1: rule__ParallelStatement__Group__2__Impl : ( ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ( ( rule__ParallelStatement__BlocksAssignment_2 )* ) ) ;
    public final void rule__ParallelStatement__Group__2__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4233:1: ( ( ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ( ( rule__ParallelStatement__BlocksAssignment_2 )* ) ) )
            // InternalRailSL.g:4234:1: ( ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ( ( rule__ParallelStatement__BlocksAssignment_2 )* ) )
            {
            // InternalRailSL.g:4234:1: ( ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ( ( rule__ParallelStatement__BlocksAssignment_2 )* ) )
            // InternalRailSL.g:4235:2: ( ( rule__ParallelStatement__BlocksAssignment_2 ) ) ( ( rule__ParallelStatement__BlocksAssignment_2 )* )
            {
            // InternalRailSL.g:4235:2: ( ( rule__ParallelStatement__BlocksAssignment_2 ) )
            // InternalRailSL.g:4236:3: ( rule__ParallelStatement__BlocksAssignment_2 )
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 
            // InternalRailSL.g:4237:3: ( rule__ParallelStatement__BlocksAssignment_2 )
            // InternalRailSL.g:4237:4: rule__ParallelStatement__BlocksAssignment_2
            {
            pushFollow(FOLLOW_6);
            rule__ParallelStatement__BlocksAssignment_2();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 

            }

            // InternalRailSL.g:4240:2: ( ( rule__ParallelStatement__BlocksAssignment_2 )* )
            // InternalRailSL.g:4241:3: ( rule__ParallelStatement__BlocksAssignment_2 )*
            {
             before(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 
            // InternalRailSL.g:4242:3: ( rule__ParallelStatement__BlocksAssignment_2 )*
            loop49:
            do {
                int alt49=2;
                int LA49_0 = input.LA(1);

                if ( ((LA49_0>=12 && LA49_0<=13)) ) {
                    alt49=1;
                }


                switch (alt49) {
            	case 1 :
            	    // InternalRailSL.g:4242:4: rule__ParallelStatement__BlocksAssignment_2
            	    {
            	    pushFollow(FOLLOW_6);
            	    rule__ParallelStatement__BlocksAssignment_2();

            	    state._fsp--;


            	    }
            	    break;

            	default :
            	    break loop49;
                }
            } while (true);

             after(grammarAccess.getParallelStatementAccess().getBlocksAssignment_2()); 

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
    // $ANTLR end "rule__ParallelStatement__Group__2__Impl"


    // $ANTLR start "rule__ParallelStatement__Group__3"
    // InternalRailSL.g:4251:1: rule__ParallelStatement__Group__3 : rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4 ;
    public final void rule__ParallelStatement__Group__3() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4255:1: ( rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4 )
            // InternalRailSL.g:4256:2: rule__ParallelStatement__Group__3__Impl rule__ParallelStatement__Group__4
            {
            pushFollow(FOLLOW_7);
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
    // InternalRailSL.g:4263:1: rule__ParallelStatement__Group__3__Impl : ( ( rule__ParallelStatement__Alternatives_3 ) ) ;
    public final void rule__ParallelStatement__Group__3__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4267:1: ( ( ( rule__ParallelStatement__Alternatives_3 ) ) )
            // InternalRailSL.g:4268:1: ( ( rule__ParallelStatement__Alternatives_3 ) )
            {
            // InternalRailSL.g:4268:1: ( ( rule__ParallelStatement__Alternatives_3 ) )
            // InternalRailSL.g:4269:2: ( rule__ParallelStatement__Alternatives_3 )
            {
             before(grammarAccess.getParallelStatementAccess().getAlternatives_3()); 
            // InternalRailSL.g:4270:2: ( rule__ParallelStatement__Alternatives_3 )
            // InternalRailSL.g:4270:3: rule__ParallelStatement__Alternatives_3
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Alternatives_3();

            state._fsp--;


            }

             after(grammarAccess.getParallelStatementAccess().getAlternatives_3()); 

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
    // InternalRailSL.g:4278:1: rule__ParallelStatement__Group__4 : rule__ParallelStatement__Group__4__Impl ;
    public final void rule__ParallelStatement__Group__4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4282:1: ( rule__ParallelStatement__Group__4__Impl )
            // InternalRailSL.g:4283:2: rule__ParallelStatement__Group__4__Impl
            {
            pushFollow(FOLLOW_2);
            rule__ParallelStatement__Group__4__Impl();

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
    // InternalRailSL.g:4289:1: rule__ParallelStatement__Group__4__Impl : ( '.' ) ;
    public final void rule__ParallelStatement__Group__4__Impl() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4293:1: ( ( '.' ) )
            // InternalRailSL.g:4294:1: ( '.' )
            {
            // InternalRailSL.g:4294:1: ( '.' )
            // InternalRailSL.g:4295:2: '.'
            {
             before(grammarAccess.getParallelStatementAccess().getFullStopKeyword_4()); 
            match(input,110,FOLLOW_2); 
             after(grammarAccess.getParallelStatementAccess().getFullStopKeyword_4()); 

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


    // $ANTLR start "rule__RailProgram__BlockAssignment"
    // InternalRailSL.g:4305:1: rule__RailProgram__BlockAssignment : ( ruleBlock ) ;
    public final void rule__RailProgram__BlockAssignment() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4309:1: ( ( ruleBlock ) )
            // InternalRailSL.g:4310:2: ( ruleBlock )
            {
            // InternalRailSL.g:4310:2: ( ruleBlock )
            // InternalRailSL.g:4311:3: ruleBlock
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
    // InternalRailSL.g:4320:1: rule__Block__StatementsAssignment_2 : ( ruleStatement ) ;
    public final void rule__Block__StatementsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4324:1: ( ( ruleStatement ) )
            // InternalRailSL.g:4325:2: ( ruleStatement )
            {
            // InternalRailSL.g:4325:2: ( ruleStatement )
            // InternalRailSL.g:4326:3: ruleStatement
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


    // $ANTLR start "rule__LineStatement__RailLinesAssignment_2"
    // InternalRailSL.g:4335:1: rule__LineStatement__RailLinesAssignment_2 : ( ruleRailLine ) ;
    public final void rule__LineStatement__RailLinesAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4339:1: ( ( ruleRailLine ) )
            // InternalRailSL.g:4340:2: ( ruleRailLine )
            {
            // InternalRailSL.g:4340:2: ( ruleRailLine )
            // InternalRailSL.g:4341:3: ruleRailLine
            {
             before(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleRailLine();

            state._fsp--;

             after(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_2_0()); 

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
    // $ANTLR end "rule__LineStatement__RailLinesAssignment_2"


    // $ANTLR start "rule__LineStatement__RailLinesAssignment_3_1"
    // InternalRailSL.g:4350:1: rule__LineStatement__RailLinesAssignment_3_1 : ( ruleRailLine ) ;
    public final void rule__LineStatement__RailLinesAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4354:1: ( ( ruleRailLine ) )
            // InternalRailSL.g:4355:2: ( ruleRailLine )
            {
            // InternalRailSL.g:4355:2: ( ruleRailLine )
            // InternalRailSL.g:4356:3: ruleRailLine
            {
             before(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_3_1_0()); 
            pushFollow(FOLLOW_2);
            ruleRailLine();

            state._fsp--;

             after(grammarAccess.getLineStatementAccess().getRailLinesRailLineEnumRuleCall_3_1_0()); 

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
    // $ANTLR end "rule__LineStatement__RailLinesAssignment_3_1"


    // $ANTLR start "rule__LineStatement__SpeedAssignment_5_0"
    // InternalRailSL.g:4365:1: rule__LineStatement__SpeedAssignment_5_0 : ( ruleTrackSpeedStop ) ;
    public final void rule__LineStatement__SpeedAssignment_5_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4369:1: ( ( ruleTrackSpeedStop ) )
            // InternalRailSL.g:4370:2: ( ruleTrackSpeedStop )
            {
            // InternalRailSL.g:4370:2: ( ruleTrackSpeedStop )
            // InternalRailSL.g:4371:3: ruleTrackSpeedStop
            {
             before(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0()); 
            pushFollow(FOLLOW_2);
            ruleTrackSpeedStop();

            state._fsp--;

             after(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedStopEnumRuleCall_5_0_0()); 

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
    // $ANTLR end "rule__LineStatement__SpeedAssignment_5_0"


    // $ANTLR start "rule__LineStatement__SpeedAssignment_5_1_0"
    // InternalRailSL.g:4380:1: rule__LineStatement__SpeedAssignment_5_1_0 : ( ruleTrackSpeedDrive ) ;
    public final void rule__LineStatement__SpeedAssignment_5_1_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4384:1: ( ( ruleTrackSpeedDrive ) )
            // InternalRailSL.g:4385:2: ( ruleTrackSpeedDrive )
            {
            // InternalRailSL.g:4385:2: ( ruleTrackSpeedDrive )
            // InternalRailSL.g:4386:3: ruleTrackSpeedDrive
            {
             before(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0()); 
            pushFollow(FOLLOW_2);
            ruleTrackSpeedDrive();

            state._fsp--;

             after(grammarAccess.getLineStatementAccess().getSpeedTrackSpeedDriveEnumRuleCall_5_1_0_0()); 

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
    // $ANTLR end "rule__LineStatement__SpeedAssignment_5_1_0"


    // $ANTLR start "rule__LineStatement__ReverseAssignment_5_1_1"
    // InternalRailSL.g:4395:1: rule__LineStatement__ReverseAssignment_5_1_1 : ( ( 'reverse' ) ) ;
    public final void rule__LineStatement__ReverseAssignment_5_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4399:1: ( ( ( 'reverse' ) ) )
            // InternalRailSL.g:4400:2: ( ( 'reverse' ) )
            {
            // InternalRailSL.g:4400:2: ( ( 'reverse' ) )
            // InternalRailSL.g:4401:3: ( 'reverse' )
            {
             before(grammarAccess.getLineStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            // InternalRailSL.g:4402:3: ( 'reverse' )
            // InternalRailSL.g:4403:4: 'reverse'
            {
             before(grammarAccess.getLineStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            match(input,122,FOLLOW_2); 
             after(grammarAccess.getLineStatementAccess().getReverseReverseKeyword_5_1_1_0()); 

            }

             after(grammarAccess.getLineStatementAccess().getReverseReverseKeyword_5_1_1_0()); 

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
    // $ANTLR end "rule__LineStatement__ReverseAssignment_5_1_1"


    // $ANTLR start "rule__TrackStatement__SegmentsAssignment_2"
    // InternalRailSL.g:4414:1: rule__TrackStatement__SegmentsAssignment_2 : ( ruleRailSegment ) ;
    public final void rule__TrackStatement__SegmentsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4418:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:4419:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:4419:2: ( ruleRailSegment )
            // InternalRailSL.g:4420:3: ruleRailSegment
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
    // InternalRailSL.g:4429:1: rule__TrackStatement__SegmentsAssignment_3_1 : ( ruleRailSegment ) ;
    public final void rule__TrackStatement__SegmentsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4433:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:4434:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:4434:2: ( ruleRailSegment )
            // InternalRailSL.g:4435:3: ruleRailSegment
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
    // InternalRailSL.g:4444:1: rule__TrackStatement__SpeedAssignment_5_0 : ( ruleTrackSpeedStop ) ;
    public final void rule__TrackStatement__SpeedAssignment_5_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4448:1: ( ( ruleTrackSpeedStop ) )
            // InternalRailSL.g:4449:2: ( ruleTrackSpeedStop )
            {
            // InternalRailSL.g:4449:2: ( ruleTrackSpeedStop )
            // InternalRailSL.g:4450:3: ruleTrackSpeedStop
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
    // InternalRailSL.g:4459:1: rule__TrackStatement__SpeedAssignment_5_1_0 : ( ruleTrackSpeedDrive ) ;
    public final void rule__TrackStatement__SpeedAssignment_5_1_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4463:1: ( ( ruleTrackSpeedDrive ) )
            // InternalRailSL.g:4464:2: ( ruleTrackSpeedDrive )
            {
            // InternalRailSL.g:4464:2: ( ruleTrackSpeedDrive )
            // InternalRailSL.g:4465:3: ruleTrackSpeedDrive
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
    // InternalRailSL.g:4474:1: rule__TrackStatement__ReverseAssignment_5_1_1 : ( ( 'reverse' ) ) ;
    public final void rule__TrackStatement__ReverseAssignment_5_1_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4478:1: ( ( ( 'reverse' ) ) )
            // InternalRailSL.g:4479:2: ( ( 'reverse' ) )
            {
            // InternalRailSL.g:4479:2: ( ( 'reverse' ) )
            // InternalRailSL.g:4480:3: ( 'reverse' )
            {
             before(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            // InternalRailSL.g:4481:3: ( 'reverse' )
            // InternalRailSL.g:4482:4: 'reverse'
            {
             before(grammarAccess.getTrackStatementAccess().getReverseReverseKeyword_5_1_1_0()); 
            match(input,122,FOLLOW_2); 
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
    // InternalRailSL.g:4493:1: rule__PointStatement__PointsAssignment_2 : ( RULE_INT ) ;
    public final void rule__PointStatement__PointsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4497:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4498:2: ( RULE_INT )
            {
            // InternalRailSL.g:4498:2: ( RULE_INT )
            // InternalRailSL.g:4499:3: RULE_INT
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
    // InternalRailSL.g:4508:1: rule__PointStatement__PointsAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__PointStatement__PointsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4512:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4513:2: ( RULE_INT )
            {
            // InternalRailSL.g:4513:2: ( RULE_INT )
            // InternalRailSL.g:4514:3: RULE_INT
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
    // InternalRailSL.g:4523:1: rule__PointStatement__OrientationAssignment_5 : ( rulePointOrientation ) ;
    public final void rule__PointStatement__OrientationAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4527:1: ( ( rulePointOrientation ) )
            // InternalRailSL.g:4528:2: ( rulePointOrientation )
            {
            // InternalRailSL.g:4528:2: ( rulePointOrientation )
            // InternalRailSL.g:4529:3: rulePointOrientation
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
    // InternalRailSL.g:4538:1: rule__TimeWaitStatement__TimeAssignment_2 : ( RULE_INT ) ;
    public final void rule__TimeWaitStatement__TimeAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4542:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4543:2: ( RULE_INT )
            {
            // InternalRailSL.g:4543:2: ( RULE_INT )
            // InternalRailSL.g:4544:3: RULE_INT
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


    // $ANTLR start "rule__ContactWaitStatement__ContactAssignment_2"
    // InternalRailSL.g:4553:1: rule__ContactWaitStatement__ContactAssignment_2 : ( ruleContactPosition ) ;
    public final void rule__ContactWaitStatement__ContactAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4557:1: ( ( ruleContactPosition ) )
            // InternalRailSL.g:4558:2: ( ruleContactPosition )
            {
            // InternalRailSL.g:4558:2: ( ruleContactPosition )
            // InternalRailSL.g:4559:3: ruleContactPosition
            {
             before(grammarAccess.getContactWaitStatementAccess().getContactContactPositionEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleContactPosition();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getContactContactPositionEnumRuleCall_2_0()); 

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
    // $ANTLR end "rule__ContactWaitStatement__ContactAssignment_2"


    // $ANTLR start "rule__ContactWaitStatement__SegmentAssignment_5"
    // InternalRailSL.g:4568:1: rule__ContactWaitStatement__SegmentAssignment_5 : ( ruleRailSegment ) ;
    public final void rule__ContactWaitStatement__SegmentAssignment_5() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4572:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:4573:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:4573:2: ( ruleRailSegment )
            // InternalRailSL.g:4574:3: ruleRailSegment
            {
             before(grammarAccess.getContactWaitStatementAccess().getSegmentRailSegmentEnumRuleCall_5_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getSegmentRailSegmentEnumRuleCall_5_0()); 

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
    // $ANTLR end "rule__ContactWaitStatement__SegmentAssignment_5"


    // $ANTLR start "rule__ContactWaitStatement__EventAssignment_7"
    // InternalRailSL.g:4583:1: rule__ContactWaitStatement__EventAssignment_7 : ( ruleContactEvent ) ;
    public final void rule__ContactWaitStatement__EventAssignment_7() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4587:1: ( ( ruleContactEvent ) )
            // InternalRailSL.g:4588:2: ( ruleContactEvent )
            {
            // InternalRailSL.g:4588:2: ( ruleContactEvent )
            // InternalRailSL.g:4589:3: ruleContactEvent
            {
             before(grammarAccess.getContactWaitStatementAccess().getEventContactEventEnumRuleCall_7_0()); 
            pushFollow(FOLLOW_2);
            ruleContactEvent();

            state._fsp--;

             after(grammarAccess.getContactWaitStatementAccess().getEventContactEventEnumRuleCall_7_0()); 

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
    // $ANTLR end "rule__ContactWaitStatement__EventAssignment_7"


    // $ANTLR start "rule__CrossingStatement__ModeAssignment_0"
    // InternalRailSL.g:4598:1: rule__CrossingStatement__ModeAssignment_0 : ( ruleCrossingMode ) ;
    public final void rule__CrossingStatement__ModeAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4602:1: ( ( ruleCrossingMode ) )
            // InternalRailSL.g:4603:2: ( ruleCrossingMode )
            {
            // InternalRailSL.g:4603:2: ( ruleCrossingMode )
            // InternalRailSL.g:4604:3: ruleCrossingMode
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
    // InternalRailSL.g:4613:1: rule__LightStatement__LightsAssignment_2 : ( RULE_INT ) ;
    public final void rule__LightStatement__LightsAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4617:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4618:2: ( RULE_INT )
            {
            // InternalRailSL.g:4618:2: ( RULE_INT )
            // InternalRailSL.g:4619:3: RULE_INT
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
    // InternalRailSL.g:4628:1: rule__LightStatement__LightsAssignment_3_1 : ( RULE_INT ) ;
    public final void rule__LightStatement__LightsAssignment_3_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4632:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4633:2: ( RULE_INT )
            {
            // InternalRailSL.g:4633:2: ( RULE_INT )
            // InternalRailSL.g:4634:3: RULE_INT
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
    // InternalRailSL.g:4643:1: rule__LightStatement__StateAssignment_4 : ( ruleLightMode ) ;
    public final void rule__LightStatement__StateAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4647:1: ( ( ruleLightMode ) )
            // InternalRailSL.g:4648:2: ( ruleLightMode )
            {
            // InternalRailSL.g:4648:2: ( ruleLightMode )
            // InternalRailSL.g:4649:3: ruleLightMode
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


    // $ANTLR start "rule__BellStatement__MuterAssignment_0"
    // InternalRailSL.g:4658:1: rule__BellStatement__MuterAssignment_0 : ( ruleMuteOP ) ;
    public final void rule__BellStatement__MuterAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4662:1: ( ( ruleMuteOP ) )
            // InternalRailSL.g:4663:2: ( ruleMuteOP )
            {
            // InternalRailSL.g:4663:2: ( ruleMuteOP )
            // InternalRailSL.g:4664:3: ruleMuteOP
            {
             before(grammarAccess.getBellStatementAccess().getMuterMuteOPEnumRuleCall_0_0()); 
            pushFollow(FOLLOW_2);
            ruleMuteOP();

            state._fsp--;

             after(grammarAccess.getBellStatementAccess().getMuterMuteOPEnumRuleCall_0_0()); 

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
    // $ANTLR end "rule__BellStatement__MuterAssignment_0"


    // $ANTLR start "rule__ConditionalStatement__LinesAssignment_2"
    // InternalRailSL.g:4673:1: rule__ConditionalStatement__LinesAssignment_2 : ( ruleConditionalLine ) ;
    public final void rule__ConditionalStatement__LinesAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4677:1: ( ( ruleConditionalLine ) )
            // InternalRailSL.g:4678:2: ( ruleConditionalLine )
            {
            // InternalRailSL.g:4678:2: ( ruleConditionalLine )
            // InternalRailSL.g:4679:3: ruleConditionalLine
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


    // $ANTLR start "rule__ContactConditionalLine__ContactAssignment_1"
    // InternalRailSL.g:4688:1: rule__ContactConditionalLine__ContactAssignment_1 : ( ruleContactPosition ) ;
    public final void rule__ContactConditionalLine__ContactAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4692:1: ( ( ruleContactPosition ) )
            // InternalRailSL.g:4693:2: ( ruleContactPosition )
            {
            // InternalRailSL.g:4693:2: ( ruleContactPosition )
            // InternalRailSL.g:4694:3: ruleContactPosition
            {
             before(grammarAccess.getContactConditionalLineAccess().getContactContactPositionEnumRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleContactPosition();

            state._fsp--;

             after(grammarAccess.getContactConditionalLineAccess().getContactContactPositionEnumRuleCall_1_0()); 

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
    // $ANTLR end "rule__ContactConditionalLine__ContactAssignment_1"


    // $ANTLR start "rule__ContactConditionalLine__SegmentAssignment_4"
    // InternalRailSL.g:4703:1: rule__ContactConditionalLine__SegmentAssignment_4 : ( ruleRailSegment ) ;
    public final void rule__ContactConditionalLine__SegmentAssignment_4() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4707:1: ( ( ruleRailSegment ) )
            // InternalRailSL.g:4708:2: ( ruleRailSegment )
            {
            // InternalRailSL.g:4708:2: ( ruleRailSegment )
            // InternalRailSL.g:4709:3: ruleRailSegment
            {
             before(grammarAccess.getContactConditionalLineAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 
            pushFollow(FOLLOW_2);
            ruleRailSegment();

            state._fsp--;

             after(grammarAccess.getContactConditionalLineAccess().getSegmentRailSegmentEnumRuleCall_4_0()); 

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
    // $ANTLR end "rule__ContactConditionalLine__SegmentAssignment_4"


    // $ANTLR start "rule__ContactConditionalLine__EventAssignment_6"
    // InternalRailSL.g:4718:1: rule__ContactConditionalLine__EventAssignment_6 : ( ruleContactEvent ) ;
    public final void rule__ContactConditionalLine__EventAssignment_6() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4722:1: ( ( ruleContactEvent ) )
            // InternalRailSL.g:4723:2: ( ruleContactEvent )
            {
            // InternalRailSL.g:4723:2: ( ruleContactEvent )
            // InternalRailSL.g:4724:3: ruleContactEvent
            {
             before(grammarAccess.getContactConditionalLineAccess().getEventContactEventEnumRuleCall_6_0()); 
            pushFollow(FOLLOW_2);
            ruleContactEvent();

            state._fsp--;

             after(grammarAccess.getContactConditionalLineAccess().getEventContactEventEnumRuleCall_6_0()); 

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
    // $ANTLR end "rule__ContactConditionalLine__EventAssignment_6"


    // $ANTLR start "rule__TimeConditionalLine__TimeAssignment_1"
    // InternalRailSL.g:4733:1: rule__TimeConditionalLine__TimeAssignment_1 : ( RULE_INT ) ;
    public final void rule__TimeConditionalLine__TimeAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4737:1: ( ( RULE_INT ) )
            // InternalRailSL.g:4738:2: ( RULE_INT )
            {
            // InternalRailSL.g:4738:2: ( RULE_INT )
            // InternalRailSL.g:4739:3: RULE_INT
            {
             before(grammarAccess.getTimeConditionalLineAccess().getTimeINTTerminalRuleCall_1_0()); 
            match(input,RULE_INT,FOLLOW_2); 
             after(grammarAccess.getTimeConditionalLineAccess().getTimeINTTerminalRuleCall_1_0()); 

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
    // $ANTLR end "rule__TimeConditionalLine__TimeAssignment_1"


    // $ANTLR start "rule__ConditionalLine__ConditionsAssignment_0"
    // InternalRailSL.g:4748:1: rule__ConditionalLine__ConditionsAssignment_0 : ( ( rule__ConditionalLine__ConditionsAlternatives_0_0 ) ) ;
    public final void rule__ConditionalLine__ConditionsAssignment_0() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4752:1: ( ( ( rule__ConditionalLine__ConditionsAlternatives_0_0 ) ) )
            // InternalRailSL.g:4753:2: ( ( rule__ConditionalLine__ConditionsAlternatives_0_0 ) )
            {
            // InternalRailSL.g:4753:2: ( ( rule__ConditionalLine__ConditionsAlternatives_0_0 ) )
            // InternalRailSL.g:4754:3: ( rule__ConditionalLine__ConditionsAlternatives_0_0 )
            {
             before(grammarAccess.getConditionalLineAccess().getConditionsAlternatives_0_0()); 
            // InternalRailSL.g:4755:3: ( rule__ConditionalLine__ConditionsAlternatives_0_0 )
            // InternalRailSL.g:4755:4: rule__ConditionalLine__ConditionsAlternatives_0_0
            {
            pushFollow(FOLLOW_2);
            rule__ConditionalLine__ConditionsAlternatives_0_0();

            state._fsp--;


            }

             after(grammarAccess.getConditionalLineAccess().getConditionsAlternatives_0_0()); 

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
    // $ANTLR end "rule__ConditionalLine__ConditionsAssignment_0"


    // $ANTLR start "rule__ConditionalLine__StatementsAssignment_1"
    // InternalRailSL.g:4763:1: rule__ConditionalLine__StatementsAssignment_1 : ( ruleStatement ) ;
    public final void rule__ConditionalLine__StatementsAssignment_1() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4767:1: ( ( ruleStatement ) )
            // InternalRailSL.g:4768:2: ( ruleStatement )
            {
            // InternalRailSL.g:4768:2: ( ruleStatement )
            // InternalRailSL.g:4769:3: ruleStatement
            {
             before(grammarAccess.getConditionalLineAccess().getStatementsStatementParserRuleCall_1_0()); 
            pushFollow(FOLLOW_2);
            ruleStatement();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getStatementsStatementParserRuleCall_1_0()); 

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
    // $ANTLR end "rule__ConditionalLine__StatementsAssignment_1"


    // $ANTLR start "rule__ConditionalLine__EndAssignment_2"
    // InternalRailSL.g:4778:1: rule__ConditionalLine__EndAssignment_2 : ( ruleConditionalEnd ) ;
    public final void rule__ConditionalLine__EndAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4782:1: ( ( ruleConditionalEnd ) )
            // InternalRailSL.g:4783:2: ( ruleConditionalEnd )
            {
            // InternalRailSL.g:4783:2: ( ruleConditionalEnd )
            // InternalRailSL.g:4784:3: ruleConditionalEnd
            {
             before(grammarAccess.getConditionalLineAccess().getEndConditionalEndEnumRuleCall_2_0()); 
            pushFollow(FOLLOW_2);
            ruleConditionalEnd();

            state._fsp--;

             after(grammarAccess.getConditionalLineAccess().getEndConditionalEndEnumRuleCall_2_0()); 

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
    // $ANTLR end "rule__ConditionalLine__EndAssignment_2"


    // $ANTLR start "rule__ParallelStatement__BlocksAssignment_2"
    // InternalRailSL.g:4793:1: rule__ParallelStatement__BlocksAssignment_2 : ( ruleBlock ) ;
    public final void rule__ParallelStatement__BlocksAssignment_2() throws RecognitionException {

        		int stackSize = keepStackSize();
        	
        try {
            // InternalRailSL.g:4797:1: ( ( ruleBlock ) )
            // InternalRailSL.g:4798:2: ( ruleBlock )
            {
            // InternalRailSL.g:4798:2: ( ruleBlock )
            // InternalRailSL.g:4799:3: ruleBlock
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

    // Delegated rules


 

    public static final BitSet FOLLOW_1 = new BitSet(new long[]{0x0000000000000000L});
    public static final BitSet FOLLOW_2 = new BitSet(new long[]{0x0000000000000002L});
    public static final BitSet FOLLOW_3 = new BitSet(new long[]{0x0000000000000000L,0x0000200000000000L});
    public static final BitSet FOLLOW_4 = new BitSet(new long[]{0x00007F8033333000L});
    public static final BitSet FOLLOW_5 = new BitSet(new long[]{0x000000000000C000L});
    public static final BitSet FOLLOW_6 = new BitSet(new long[]{0x00007F8033333002L});
    public static final BitSet FOLLOW_7 = new BitSet(new long[]{0x0000000000000000L,0x0000400000000000L});
    public static final BitSet FOLLOW_8 = new BitSet(new long[]{0x0000000000000000L,0x0000800000000000L});
    public static final BitSet FOLLOW_9 = new BitSet(new long[]{0x1FE0000000000000L});
    public static final BitSet FOLLOW_10 = new BitSet(new long[]{0x00000000000C0000L,0x0001000000000000L});
    public static final BitSet FOLLOW_11 = new BitSet(new long[]{0x00000000000C0002L});
    public static final BitSet FOLLOW_12 = new BitSet(new long[]{0x0000000300000800L});
    public static final BitSet FOLLOW_13 = new BitSet(new long[]{0x0000000000000000L,0x0400000000000000L});
    public static final BitSet FOLLOW_14 = new BitSet(new long[]{0x0000000000000000L,0x0002000000000000L});
    public static final BitSet FOLLOW_15 = new BitSet(new long[]{0xE000000000000000L,0x00001FFFFFFFFFFFL});
    public static final BitSet FOLLOW_16 = new BitSet(new long[]{0x0000000000000000L,0x0004000000000000L});
    public static final BitSet FOLLOW_17 = new BitSet(new long[]{0x0000000000000010L});
    public static final BitSet FOLLOW_18 = new BitSet(new long[]{0x0000000C00000000L});
    public static final BitSet FOLLOW_19 = new BitSet(new long[]{0x0000000000000010L,0x0008000000000000L});
    public static final BitSet FOLLOW_20 = new BitSet(new long[]{0x0000000000C00000L});
    public static final BitSet FOLLOW_21 = new BitSet(new long[]{0x0000000008000000L});
    public static final BitSet FOLLOW_22 = new BitSet(new long[]{0x0000004000800000L});
    public static final BitSet FOLLOW_23 = new BitSet(new long[]{0x0000000000000000L,0x0010000000000000L});
    public static final BitSet FOLLOW_24 = new BitSet(new long[]{0xE000000000000000L,0x00201FFFFFFFFFFFL});
    public static final BitSet FOLLOW_25 = new BitSet(new long[]{0x0000000000000000L,0x0040000000000000L});
    public static final BitSet FOLLOW_26 = new BitSet(new long[]{0x0000003000000000L});
    public static final BitSet FOLLOW_27 = new BitSet(new long[]{0x0000000000000000L,0x0080000000000000L});
    public static final BitSet FOLLOW_28 = new BitSet(new long[]{0x0000000000000000L,0x0100000000000000L});
    public static final BitSet FOLLOW_29 = new BitSet(new long[]{0x00018000000C0000L});
    public static final BitSet FOLLOW_30 = new BitSet(new long[]{0x0000000000000000L,0x0200000000000000L});
    public static final BitSet FOLLOW_31 = new BitSet(new long[]{0x000000000C000010L,0x0008000000000000L});
    public static final BitSet FOLLOW_32 = new BitSet(new long[]{0x000000000C000012L,0x0008000000000000L});
    public static final BitSet FOLLOW_33 = new BitSet(new long[]{0x001E000000000000L});
    public static final BitSet FOLLOW_34 = new BitSet(new long[]{0x00000000C0000000L});

}