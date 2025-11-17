package no.uio.aeroscript;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.error.ThrowingErrorListener;
import no.uio.aeroscript.runtime.TypeChecker;
import no.uio.aeroscript.runtime.Typen;
public class testing {
    

    public TypeChecker toCheck(String content){
        
            AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));

            lexer.removeErrorListeners();
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            parser.removeErrorListeners();
            parser.addErrorListener(ThrowingErrorListener.INSTANCE); 
            AeroScriptParser.ProgramContext programContext = parser.program();

            TypeChecker typeChecker = new TypeChecker(programContext);
            return typeChecker;
    }

    public AeroScriptParser.ActionContext testAc(String content){
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));

            lexer.removeErrorListeners();
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            parser.removeErrorListeners();
            parser.addErrorListener(ThrowingErrorListener.INSTANCE);
            AeroScriptParser.ActionContext ac = parser.action();
            return ac;
    }

    public AeroScriptParser.PointContext testPoint(String content){
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));
   
             lexer.removeErrorListeners();
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
           
            AeroScriptParser parser = new AeroScriptParser(tokens);
           
            parser.removeErrorListeners();
            parser.addErrorListener(ThrowingErrorListener.INSTANCE);
            System.out.println(parser.point());
            AeroScriptParser.PointContext ac = parser.point();
            System.out.println("h1");
            return ac;
    }

    public AeroScriptParser.ExpressionContext testEx(String content){
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));

            lexer.removeErrorListeners();
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            parser.removeErrorListeners();
            parser.addErrorListener(ThrowingErrorListener.INSTANCE);
            AeroScriptParser.ExpressionContext ac = parser.expression();
            return ac;
    }


    public AeroScriptParser.ExecutionContext testExecu(String content){
        AeroScriptLexer lexer = new AeroScriptLexer(CharStreams.fromString(content));

            lexer.removeErrorListeners();
            lexer.addErrorListener(ThrowingErrorListener.INSTANCE);
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            AeroScriptParser parser = new AeroScriptParser(tokens);
            parser.removeErrorListeners();
            parser.addErrorListener(ThrowingErrorListener.INSTANCE);
            AeroScriptParser.ExecutionContext ac = parser.execution();
            return ac;
    }


    

    public void testIt(){
        String test1 = " -> RandomTour { ascend by 20 } ";
        TypeChecker tc = toCheck(test1);
        System.out.println("Running test1: " + test1);
        System.out.println("TypeChecker result: " + tc);
    System.out.println("-------------------------");

        String test2 = "ascend by 20";
        Typen tt = tc.visitAction(this.testAc(test2));
        if (tt == Typen.NUM) {
            System.out.println("Visit ascend action tested correctly.");
        } else {
            System.out.println("Error: Expected NUM but got " + tt + " for test2.");
        }
        
        System.out.println("-------------------------");
        
        String test3 = "point (50, 50)";
       Typen t3 = tc.visitExpression(this.testEx(test3));
       if (t3 != Typen.POINT) {
            System.out.println("this sould be Point: " + t3);
       }else{
        System.out.println("Point Expression test checked correctly!");
       }

        System.out.println("-------------------------");
    
        String test4 = " 50 ";
        Typen t4 = tc.visitExpression(this.testEx(test4));
        if (t4 == Typen.NUM) {
            System.out.println("Testing Expression, expected NUM, got: " + t4);
        } else {
            System.out.println("Error: Expected NUM but got " + t4 + " for test4.");
        }

        System.out.println("-------------------------");
    
        String test5 = "TakeOff {\r\n ascend by 20} ";
        Typen t5 = tc.visitExecution(this.testExecu(test5));
        if (t5 == Typen.NUM) {
            System.out.println("Testing Execution, expected NUM, got: " + t5);
        } else {
            System.out.println("Error: Expected NUM but got " + t5 + " for test5.");
        }


        System.out.println("-------------------------");

        String test6 = "descend by 20";
        Typen t6 = tc.visitAction(this.testAc(test6));
        if (t6 == Typen.NUM) {
            System.out.println("Visit descend action tested correctly.");
        } else {
            System.out.println("Error: Expected NUM but got " + t6 + " for test6.");
        }

        System.out.println("-------------------------");
    
        String test7 = "turn by 20";
        Typen t7 = tc.visitAction(this.testAc(test7));
        if (t7 == Typen.NUM) {
            System.out.println("Visit turn action tested correctly.");
        } else {
            System.out.println("Error: Expected NUM but got " + t7 + " for test7.");
        }

        System.out.println("-------------------------");
    
        String test8 = "descend to ground";
        Typen t8 = tc.visitAction(this.testAc(test8));
        if (t8 == null) {
            System.out.println("Visit descend to ground tested correctly.");
        } else {
            System.out.println("Error: Expected null but got " + t8 + " for test8.");
        }
    }    

}

