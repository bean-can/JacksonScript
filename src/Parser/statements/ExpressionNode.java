package Parser.statements;
import Parser.*;
import Visitor.Visitor;

public class ExpressionNode extends AstNode {
    public ExpressionNode(Parser parser) {
        super(parser);
    }

    @Override
    public AstNode parse() {
        parseLogicalOr();
        return this;
    }

    private void parseLogicalOr() {
        parseLogicalAnd();
        while (parser.tokenIndex < parser.tokens.size() &&
               parser.tokens.get(parser.tokenIndex).getTokenName().equals("OP_OR")) {
            consume("OP_OR");
            parseLogicalAnd();
        }
    }

    private void parseLogicalAnd() {
        parseEquality();
        while (parser.tokenIndex < parser.tokens.size() &&
               parser.tokens.get(parser.tokenIndex).getTokenName().equals("OP_AND")) {
            consume("OP_AND");
            parseEquality();
        }
    }

    private void parseEquality() {
        parseRelational();
    }

    private void parseRelational() {
    parseAdditive();
    if (parser.tokenIndex < parser.tokens.size()) {
        String name = parser.tokens.get(parser.tokenIndex).getTokenName();
        if (name.equals("OP_EQUALS") || name.equals("OP_NOTEQUAL") ||
            name.equals("OP_GT") || name.equals("OP_LT") ||
            name.equals("OP_GTE") || name.equals("OP_LTE")) {
            parser.tokenIndex++;
            parseAdditive();
        }
    }
}

    private void parseAdditive() {
        parseMultiplicative();
        while (parser.tokenIndex < parser.tokens.size()) {
            String name = parser.tokens.get(parser.tokenIndex).getTokenName();
            if (name.equals("OP_PLUS")) {
                consume("OP_PLUS");
                parseMultiplicative();
            } else if (name.equals("OP_MINUS")) {
                consume("OP_MINUS");
                parseMultiplicative();
            } else break;
        }
    }

    private void parseMultiplicative() {
        parseUnary();
        while (parser.tokenIndex < parser.tokens.size()) {
            String name = parser.tokens.get(parser.tokenIndex).getTokenName();
            if (name.equals("OP_MULTIPLY")) {
                consume("OP_MULTIPLY");
                parseUnary();
            } else if (name.equals("OP_DIVIDE")) {
                consume("OP_DIVIDE");
                parseUnary();
            } else break;
        }
    }

    private void parseUnary() {
    if (parser.tokenIndex < parser.tokens.size() &&
        parser.tokens.get(parser.tokenIndex).getTokenName().equals("OP_NOT")) {
        consume("OP_NOT");
        parseUnary();
    } else if (parser.tokenIndex < parser.tokens.size() &&
               parser.tokens.get(parser.tokenIndex).getTokenName().equals("OP_MINUS")) {
        consume("OP_MINUS");
        parseUnary();
    } else {
        parsePrimary();
    }
}

    private void parsePrimary() {
        if (parser.tokenIndex >= parser.tokens.size()) return;
        String name = parser.tokens.get(parser.tokenIndex).getTokenName();

        if (name.equals("INT_LITERAL") || name.equals("STRING_LITERAL") ||
            name.equals("KW_TRUE") || name.equals("KW_FALSE")) {
            parser.tokenIndex++; // consume literal
        } else if (name.equals("KW_POKEMON")) {
            consume("KW_POKEMON");
            consume("LPAREN");
            if (!parser.tokens.get(parser.tokenIndex).getTokenName().equals("RPAREN")) {
                parseLogicalOr();
            }
            consume("RPAREN");
        } else if (name.equals("IDENTIFIER")) {
            parser.tokenIndex++; // consume identifier
            if (parser.tokenIndex < parser.tokens.size()) {
                String next = parser.tokens.get(parser.tokenIndex).getTokenName();
                if (next.equals("LPAREN")) {
                    consume("LPAREN");
                    while (!parser.tokens.get(parser.tokenIndex).getTokenName().equals("RPAREN")) {
                        parseLogicalOr();
                        if (parser.tokens.get(parser.tokenIndex).getTokenName().equals("COMMA")) {
                            consume("COMMA");
                        } else break;
                    }
                    consume("RPAREN");
                } else if (next.equals("DOT")) {
                    // field access chain
                    while (parser.tokenIndex < parser.tokens.size() &&
                           parser.tokens.get(parser.tokenIndex).getTokenName().equals("DOT")) {
                        consume("DOT");
                        consume("IDENTIFIER");
                    }
                }
            }
        } else if (name.equals("LPAREN")) {
            consume("LPAREN");
            parseLogicalOr();
            consume("RPAREN");
        } else {
            parser.errorCount++;
            System.err.println("Syntax error in expression: unexpected token " + name);
        }
    }
    @Override
    public Object accept(Visitor visitor) {
        return visitor.visitExpression(this);
    }
    @Override
    public AstNode createChild() { return null; }
}
