package Visitor;
import Parser.statements.*;
import Parser.*;
public class ASTPrintVisitor implements Visitor{
    private int indentIndex = 0;

    private void print(String text) {
        System.out.println(" ".repeat(indentIndex * 2) + text);
    }

    @Override
    public Object visit(AstNode node) {
        node.accept(this);
        return null;
    }

    @Override
    public Object visitBlock(BlockNode node) {
        print("Block");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitBreak(BreakStatementNode node) {
        print("BreakStatement");
        return null;
    }

    @Override
    public Object visitContinue(ContinueStatementNode node) {
        print("ContinueStatement");
        return null;
    }

    @Override
    public Object visitExpression(ExpressionNode node) {
        print("Expression");
        return null;
    }

    @Override
    public Object visitFor(ForStatementNode node) {
        print("ForStatement");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitFunctionCall(FunctionCallNode node) {
        indentIndex++;
        print("FunctionCallTail ");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        indentIndex--;
        return null;
    }

    @Override
    public Object visitFunctionDeclaration(FunctionDeclarationNode node) {
        print("FunctionDeclaration ");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitIdentifier(IdentifierStartNode node) {
        print("Identifier start");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitIf(IfStatementNode node) {
        print("IfStatement");
        indentIndex++;
        for (AstNode child : node.children) {
            child.accept(this);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitMove(MoveStatementTailNode node) {
        print("MoveStatementTail");
        return null;
    }

    @Override
    public Object visitParameter(ParameterNode node) {
        print("Parameter ");
        return null;
    }

    @Override
    public Object visitPrint(PrintStatementNode node) {
    print("PrintStatement");
    return null;
    }

    @Override
    public Object visitReturn(ReturnStatementNode node) {
        print("ReturnStatement");
        return null;
    }

    @Override
    public Object visitShow(ShowStatementNode node) {
        print("ShowStatement");
        return null;
    }

    @Override
    public Object visitSpellDB(SpellDatabaseStatementNode node) {
        print("SpellDatabaseStatement");
        return null;
    }

    @Override
    public Object visitStatement(StatementNode node) {
        print("Statement");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitVariableAssign(VariableAssignTailNode node) {
        print("VariableAssignTail");
        return null;
    }

    @Override
    public Object visitVariableDeclare(VariableDeclarationNode node) {
        print("VariableDeclaration");
        return null;
    }

    @Override
    public Object visitWhile(WhileStatementNode node) {
        print("WhileStatement");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }

    @Override
    public Object visitProgram(ProgramNode node) {
        print("Program");
        indentIndex++;
        for (AstNode child : node.children) {
            visit(child);
        }
        indentIndex--;
        return null;
    }
}
