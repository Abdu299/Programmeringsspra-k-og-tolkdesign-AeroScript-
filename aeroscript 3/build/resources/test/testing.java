import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;

import no.uio.aeroscript.antlr.AeroScriptLexer;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.error.ThrowingErrorListener;
import no.uio.aeroscript.runtime.TypeChecker;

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


    public void testIt(){
        String test1= " -> RandomTour { ascend by 20 } ";
        TypeChecker tc = toCheck(test1);
        System.out.println(tc);
    }

}


