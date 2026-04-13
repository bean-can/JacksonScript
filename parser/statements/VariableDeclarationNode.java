package parser.statements;
import Tokenizer.*;
import parser.*;
import parser.expressions.*;
public class VariableDeclarationNode extends StatementNode {
    public VariableDeclarationNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("KW_POKEMON", "Pokemon"));
        FIRST.add(new Token("KW_INT", "int"));
        FIRST.add(new Token("KW_STRING", "String"));
        FIRST.add(new Token("KW_BOOLEAN", "boolean"));
    }

    @Override
    public AstNode parse() {
        parser.tokenIndex++; // Consume the type token
        parser.tokenIndex++; // Consume the identifier token
        parser.tokenIndex++; // Consume the '=' token
        addChild(new ExpressionNode(parser).parse());
        parser.tokenIndex++; // Consume the ';' token
        return this;
    }

    @Override
    public AstNode createChild() {
        return null;
    }
}