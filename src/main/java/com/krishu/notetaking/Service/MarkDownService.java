package com.krishu.notetaking.Service;

import org.commonmark.node.Node;
import org.commonmark.renderer.html.HtmlRenderer;
import org.springframework.stereotype.Service;
import org.commonmark.parser.Parser;

@Service
public class MarkDownService {
    private final Parser parse;
    private final HtmlRenderer render;

    public MarkDownService(){
        this.parse=Parser.builder().build();
        this.render=HtmlRenderer.builder().build();
    }

    public String renderMarkDown(String markdown){
        Node markDown=parse.parse(markdown);
        return render.render(markDown);
    }
}
