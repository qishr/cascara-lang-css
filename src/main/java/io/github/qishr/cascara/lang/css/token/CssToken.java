// # License & Terms
//
// This file is part of **Cascara**.
//
// **Cascara** is free software: you can redistribute it and/or modify
// it under the terms of the GNU General Public License as published by
// the Free Software Foundation, either version 3 of the License, or
// (at your option) any later version.
//
// This program is distributed in the hope that it will be useful,
// but WITHOUT ANY WARRANTY; without even the implied warranty of
// MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
// GNU General Public License for more details.
//
// You should have received a copy of the GNU General Public License
// along with this program. If not, see <https://www.gnu.org/licenses/>.
//
// ---
//
// ## Special Runtime Exception
//
// As a special exception, the copyright holders of this library give you
// permission to link this library with independent modules to produce an
// executable, regardless of the license terms of these independent modules,
// and to copy and distribute the resulting executable under terms of your
// choice, provided that you also meet, for each linked independent module,
// the terms and conditions of the license of that module.
//
// An independent module is a module which is not derived from or based on
// this library. If you modify this library, you may extend this exception
// to your version of the library, but you are not obligated to do so. If
// you do not wish to do so, delete this exception statement from your
// version.


package io.github.qishr.cascara.lang.css.token;

import io.github.qishr.cascara.common.lang.token.Token;

public class CssToken implements Token {
    private CssTokenType type;
    private String lexeme;
    private String content;
    private int offset;
    private int line;
    private int column;

    public CssToken(CssTokenType type, String lexeme, int offset, int line, int column) {
        this.type = type;
        this.lexeme = lexeme;
        this.offset = offset;
        this.line = line;
        this.column = column;
    }

    @Override
    public CssTokenType getType() {
        return type;
    }

    @Override
    public String getLexeme() {
        return lexeme;
    }

    @Override
    public int getOffset() {
        return offset;
    }

    @Override
    public int getStartLine() {
        return line;
    }

    @Override
    public int getStartColumn() {
        return column;
    }

    @Override
    public String getContent() {
        return content;
    }

    @Override
    public String toString() {
        String displayLexeme = this.lexeme.replace("\n", "\\n").replace("\r", "\\r").replace("\"", "\\\"");
        return String.format("[%-20s | '%-15s' | S:%d L:%d C:%d]", this.type, displayLexeme, this.offset, this.line, this.column);
    }
}
