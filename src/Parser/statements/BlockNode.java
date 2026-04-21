package Parser.statements;
import Parser.*;
import Tokenizer.*;
import Visitor.Visitor;

public class BlockNode extends StatementNode {
    public BlockNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("LBRACE", ""));
    }

    @Override
    public AstNode parse() {
        consume("LBRACE");
        while (parser.tokenIndex < parser.tokens.size() &&
               !parser.tokens.get(parser.tokenIndex).equals(new Token("RBRACE", ""))) {
            AstNode child = new StatementNode(parser).createChild();
            if (child == null) {
                parser.errorCount++;
                System.err.println("Unexpected token in block: " +
                    parser.tokens.get(parser.tokenIndex).getTokenName());
                break;
            }
            addChild(child.parse());
        }
        consume("RBRACE");
        return this;
    }

    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitBlock(this);
    }
}