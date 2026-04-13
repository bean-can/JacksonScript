package parser.statements;
import Tokenizer.Token;
import parser.Parser;
import parser.expressions.ExpressionNode;
import parser.AstNode;
public class IfStatementNode extends StatementNode {
    public IfStatementNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_IF","if"));
    }
    @Override
    public AstNode parse() {
        parser.tokenIndex++; // Consume the 'if' token
        parser.tokenIndex++; // Consume the '(' token
        addChild(new ExpressionNode(parser).parse());
        parser.tokenIndex++; // Consume the ')' token
        addChild(new BlockNode(parser).parse());
        while (parser.tokenIndex < parser.tokens.size() && parser.tokens.get(parser.tokenIndex).equals(new Token("KW_ELSEIF", "elseif"))) {
            parser.tokenIndex++; // Consume the 'elseif' token
            parser.tokenIndex++; // Consume the '(' token
            addChild(new ExpressionNode(parser).parse());
            parser.tokenIndex++; // Consume the ')' token
            addChild(new BlockNode(parser).parse());
        }
        if (parser.tokenIndex < parser.tokens.size() && parser.tokens.get(parser.tokenIndex).equals(new Token("KW_ELSE", "else"))) {
            parser.tokenIndex++; // Consume the 'else' token
            addChild(new BlockNode(parser).parse());
        }
        return this;
    }
    @Override
    public AstNode createChild() {
        return null;
    }
}
