package parser.statements;
import Tokenizer.*;
import parser.*;
import parser.expressions.*;

public class WhileStatementNode extends StatementNode {
    public WhileStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_WHILE", "while"));
    }

    @Override
    public AstNode parse() {
        parser.tokenIndex++; // Consume the 'while' token
        parser.tokenIndex++; // Consume the '(' token
        addChild(new ExpressionNode(parser).parse());
        parser.tokenIndex++; // Consume the ')' token
        addChild(new BlockNode(parser).parse());
        return this;
    }

    @Override
    public AstNode createChild() {
        return null;
    }
}
