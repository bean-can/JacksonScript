package Visitor;
import Parser.AstNode;
import Parser.ProgramNode;
import Parser.statements.*;
public interface Visitor {
    Object visit(AstNode node);
    Object visitBlock(BlockNode node);
    Object visitBreak(BreakStatementNode node);
    Object visitContinue(ContinueStatementNode node);
    Object visitExpression(ExpressionNode node);
    Object visitFor(ForStatementNode node);
    Object visitFunctionCall(FunctionCallNode node);
    Object visitFunctionDeclaration(FunctionDeclarationNode node);
    Object visitIdentifier(IdentifierStartNode node);
    Object visitIf(IfStatementNode node);
    Object visitMove(MoveStatementTailNode node);
    Object visitParameter(ParameterNode node);
    Object visitPrint(PrintStatementNode node);
    Object visitReturn(ReturnStatementNode node);
    Object visitShow(ShowStatementNode node);
    Object visitSpellDB(SpellDatabaseStatementNode node);
    Object visitStatement(StatementNode node);
    Object visitVariableAssign(VariableAssignTailNode node);
    Object visitVariableDeclare(VariableDeclarationNode node);
    Object visitWhile(WhileStatementNode node);
    Object visitProgram(ProgramNode node);
}
