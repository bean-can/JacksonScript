package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;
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
        if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_POKEMON", "Pokemon"))) {
            consume("KW_POKEMON");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_INT", "int"))) {
            consume("KW_INT");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_STRING", "String"))) {
            consume("KW_STRING");
        } else if (parser.tokens.get(parser.tokenIndex).equals(new Token("KW_BOOLEAN", "boolean"))) {
            consume("KW_BOOLEAN");
        } else {
            parser.errorCount++;
            System.err.println("Expected a type declaration at token index " + parser.tokenIndex);
        }

        consume("IDENTIFIER");
        consume("OP_ASSIGN");
        addChild(new ExpressionNode(parser).parse());
        consume("SEMICOLON");
        return this;
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitVariableDeclare(this);
    }
}