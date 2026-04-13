package parser.statements;
import Tokenizer.*;
import parser.*;
import parser.expressions.*;
public class ForStatementNode extends StatementNode {
    public ForStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_FOR", "for"));
    }
    @Override
    public AstNode parse() {
        parser.tokenIndex++; // Consume the 'for' token
        parser.tokenIndex++; // Consume the '(' token
        addChild(new VariableDeclarationNode(parser).parse());
        addChild(new ExpressionNode(parser).parse());
        parser.tokenIndex++; // Consume the ';' token
        addChild(new StatementNode(parser).parse());
        parser.tokenIndex++; // Consume the ')' token
        addChild(new BlockNode(parser).parse());
        return this;
    }
    @Override
    public AstNode createChild() {
        return null;
    }
}
