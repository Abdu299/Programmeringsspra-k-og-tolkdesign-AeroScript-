package no.uio.aeroscript.runtime;

import no.uio.aeroscript.antlr.AeroScriptBaseVisitor;
import no.uio.aeroscript.antlr.AeroScriptParser;
import no.uio.aeroscript.error.TypeError;


public class TypeChecker extends AeroScriptBaseVisitor<Object>  {


    private AeroScriptParser.ProgramContext ctx;

    public TypeChecker(AeroScriptParser.ProgramContext ctx) {
        this.ctx = ctx;
    }

    public void check() {
        visitProgram(ctx);
    }

    @Override
    public Object visitProgram(AeroScriptParser.ProgramContext ctx) {
        for (AeroScriptParser.ExecutionContext execution : ctx.execution()){
            return visitExecution(execution);
        }
        return null;
    }

    @Override
    public Typen visitStatement(AeroScriptParser.StatementContext ctx) {

        if (ctx.action() != null){
            return visitAction(ctx.action());
        }

        if (ctx.execution() != null){
            return visitExecution(ctx.execution());
        }
        return null;

    }

    public Typen visitExecution(AeroScriptParser.ExecutionContext ctx) {
        for (AeroScriptParser.StatementContext statement : ctx.statement()){
            return visitStatement(statement);
        }
        return null;
    }

    @Override
    public Typen visitAction(AeroScriptParser.ActionContext ctx) {
        if (ctx.acMove() != null){
            return visitAcMove(ctx.acMove());
        } 
        else if (ctx.acTurn() != null){
            return visitAcTurn(ctx.acTurn());
        }
        
        else if (ctx.acAscend() != null){
            return visitAcAscend(ctx.acAscend());
        }

        else if (ctx.acDescend() != null){
            return visitAcDescend(ctx.acDescend());
        }

        if (ctx.FOR() != null || ctx.ATSPEED() != null){
            var expression = (Typen) visit(ctx.expression());
            if (expression != Typen.NUM)
            throw new TypeError("Invalid input for time or speed! Input should be a number!");}

        return null;
    }

    @Override
    public Typen visitAcMove(AeroScriptParser.AcMoveContext ctx) {
        var expression = (Typen) visit(ctx.expression());

        if (ctx.TO() != null){
            if (expression == Typen.POINT){
                return expression;
            } else {throw new TypeError("Can only move to a point!");}
        }
            
        if (ctx.BY() != null){
            if (expression == Typen.NUM){
                return expression;
            } else {throw new TypeError("Can only move by a number!");}
        }   
        return null;
    }
        

    @Override
    public Typen visitAcTurn(AeroScriptParser.AcTurnContext ctx) {
        var expression = (Typen) visit(ctx.expression());
        if (expression == Typen.NUM){
            return expression;
        }else{
            throw new TypeError("Expression in Turn can only be a number");
        }
    }

    @Override
    public Typen visitAcAscend(AeroScriptParser.AcAscendContext ctx) {
        
        var expression = (Typen) visit(ctx.expression());
       
        if (expression != Typen.NUM){
            throw new TypeError("Expression in Ascend can only be a number");
        }
        return Typen.NUM;
    }

    @Override
    public Typen visitAcDescend(AeroScriptParser.AcDescendContext ctx) {
        if (ctx.GROUND() != null){
            return null;
        }
        if (ctx.DESEND() != null){
            var expression = (Typen) visit(ctx.expression());
            if (expression == Typen.NUM){
                return (Typen) visit(ctx.expression());
            }
        } else{throw new TypeError("Expression in Descend can only be a number");}

        
        return null;
    }


    @Override
    public Typen visitRange(AeroScriptParser.RangeContext ctx) {
        var m = (Typen) visit(ctx.expression(0));
        var n = (Typen) visit(ctx.expression(1));

        if (m == Typen.NUM && n == Typen.NUM){
            return Typen.NUM;
        }

        if (m == Typen.NUM && n == Typen.POINT){
            throw new TypeError("InvalidRange : [NUMBER, POINT]");
        }

        if (m == Typen.POINT && n == Typen.NUM){
            throw new TypeError("InvalidRange : [POINT, NUMBER]");
        }

        if (m == Typen.POINT && n == Typen.POINT){
            throw new TypeError("InvalidRange : [POINT, POINT]");
        }
        
        return null;
    }

    @Override
    public Typen visitPoint(AeroScriptParser.PointContext ctx) {
        
        var x = (Typen) visit(ctx.expression(0));
        var y = (Typen) visit(ctx.expression(1));

        if (x == Typen.NUM && y == Typen.NUM){
            return Typen.POINT;
        }

        if (x == Typen.NUM && y == Typen.POINT){
            throw new TypeError("InvalidPoint : Point(NUMBER, POINT)");
        }

        if (x == Typen.POINT && y == Typen.NUM){
            throw new TypeError("InvalidPoint : Point(POINT, NUMBER)");
        }

        if (x == Typen.POINT && y == Typen.POINT){
            throw new TypeError("InvalidPoint : Point(POINT, POINT)");
        }

        return null;
    }


    @Override
    public Typen visitExpression(AeroScriptParser.ExpressionContext ctx) {
        if (ctx.NUMBER() != null){
            return Typen.NUM;
        }

        if (ctx.NEG() != null){
            var expression = visit(ctx.expression(0));
            if (expression != Typen.NUM){
                throw new TypeError("You can only negate a number or a point");
            } 
                return Typen.NUM;
        }
            
        if (ctx.TIMES() != null || ctx.PLUS() != null || ctx.MINUS() != null){
            var left = (Typen) visit(ctx.expression(0));
            var right = (Typen) visit(ctx.expression(1));

            if (left != Typen.NUM || right != Typen.NUM){
                throw new TypeError("Arithmetic operation can only be done with numbers!");
            }
            return Typen.NUM;
        }

        if (ctx.POINT() != null){
            return (Typen) visitPoint(ctx.point());
        }

        if (ctx.RANDOM() != null){
            if (ctx.range() != null){
                return (Typen) visitRange(ctx.range());
            }
            return Typen.NUM;
            
        }

        if (ctx.LPAREN() != null){
            return (Typen) visitExpression(ctx.expression(0));
        }
        
        throw new IllegalArgumentException("Invalid Expression");
        
    }
}
