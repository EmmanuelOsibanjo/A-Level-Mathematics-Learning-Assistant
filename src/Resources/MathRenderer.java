package Resources;

import javafx.concurrent.Worker;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

public class MathRenderer {
    private WebView webView;
    private boolean ready = false;
    private String pendingLatex = null;

    public MathRenderer() {
        webView = new WebView();
        WebEngine engine = webView.getEngine();
        engine.load(getClass().getResource("math.html").toExternalForm());

        engine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                ready = true;
                if (pendingLatex != null) {
                    runScript(pendingLatex);
                    pendingLatex = null;
                }
            }
        });
    }

    public void render(String latex) {
        if (ready) {
            runScript(latex);
        } else {
            pendingLatex = latex;
        }
    }

    private void runScript(String latex) {
        webView.getEngine().executeScript("setMath('" + escape(latex) + "')");
    }

    private String escape(String text) {
        return text.replace("\\", "\\\\").replace("'", "\\'");
    }

    public WebView getView() {
        return webView;
    }
}


