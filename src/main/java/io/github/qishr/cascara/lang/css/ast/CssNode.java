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


package io.github.qishr.cascara.lang.css.ast;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

import io.github.qishr.cascara.common.lang.ast.AstNode;
import io.github.qishr.cascara.common.lang.ast.CommentAstNode;
import io.github.qishr.cascara.lang.css.token.CssToken;

public class CssNode implements AstNode {
    CssNode parent = null;
    List<CssNode> children = new ArrayList<>();
    String anchorName = null;
    String tagName = null;
    CssToken startToken;

    public void addChild(CssNode child) {
        if (child != null) {
            child.setParent(this);
            this.children.add(child);
        }
    }

    public void setParent(CssNode parent) {
        this.parent = parent;
    }

    public CssNode getParent() {
        return parent;
    }

    public List<CssNode> getChildren() {
        return children;
    }

    public <T extends CssNode> List<T> getDescendants(Class<T> type) {
        List<T> constructList = new ArrayList<>();
        traverseConstructs(this, type, constructList);
        return constructList;
    }

    private <T extends CssNode> void traverseConstructs(CssNode node, Class<T> type, List<T> constructList) {
        if (type.isInstance(node)) {
            constructList.add(type.cast(node));
        }
        for (CssNode child : node.getChildren()) {
            traverseConstructs(child, type, constructList);
        }
    }

    public <T extends CssNode> T getFirstDescendant(Class<T> type) {
        for (CssNode child : this.getChildren()) {
            if (type.isInstance(child)) {
                return type.cast(child);
            }
            T instance = child.getFirstDescendant(type);
            if (instance != null) {
                return instance;
            }
        }
        return null;
    }

    public <T extends CssNode> T getFirstAncestor(Class<T> type) {
        CssNode node = this.getParent();
        while (node != null) {
            if (type.isInstance(node)) {
                return type.cast(node);
            }
            node = node.getParent();
        }
        return null;
    }

    public String getAnchorName() {
        return anchorName;
    }

    public void setAnchorName(String anchorName) {
        this.anchorName = anchorName;
    }

    public String getTagName() {
        return tagName;
    }

    public void setTagName(String tagName) {
        this.tagName = tagName;
    }

    public CssToken getStartToken() {
        return startToken;
    }

    public void setStartToken(CssToken startToken) {
        this.startToken = startToken;
    }

    @Override
    public int getStartLine() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStartLine'");
    }

    @Override
    public int getStartColumn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getStartColumn'");
    }

    @Override
    public int getEndLine() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEndLine'");
    }

    @Override
    public int getEndColumn() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getEndColumn'");
    }

    // @Override
    // public URI getOriginUri() {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'getOriginUri'");
    // }

    @Override
    public List<CommentAstNode> getComments() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getComments'");
    }

    // public CssNode findNode(CssNode root, String... path) {
    // }

    // public CssNode findNode(String... path) {
    //     return findNode(this, path);
    // }

    // public String getString(CssNode root, String... path) {
    //     CssNode node = findNode(root, path);
    //     return null;
    // }

    // public String getString(String... path) {
    //     return getString(this, path);
    // }

}
