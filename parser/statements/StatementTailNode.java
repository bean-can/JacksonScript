package parser.statements;

import parser.*;
import Tokenizer.*;
import parser.expressions.*;

public class StatementTailNode extends StatementNode {
    public StatementTailNode(Parser parser) {
        super(parser);
        FIRST.add(new Token("IDENTIFIER", "[a-zA-Z][a-zA-Z0-9]*"));
    }
    @Override
    public AstNode parse() {
        
        return this;
    }
    @Override
    public AstNode createChild() {
        return null;
    }

    
}