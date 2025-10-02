package net.vitasystems.truffle.hellolang;

import com.oracle.truffle.api.CallTarget;
import com.oracle.truffle.api.TruffleLanguage;

import java.io.BufferedReader;

@TruffleLanguage.Registration(
    id = "hello-lang",
    name = "HelloLang",
    version = "1.0",
    defaultMimeType = HelloLanguage.MIME_TYPE,
    characterMimeTypes = HelloLanguage.MIME_TYPE
)
public class HelloLanguage extends TruffleLanguage<HelloLanguage.Context> {
    static final String MIME_TYPE = "application/x-hellolang";

    public static final class Context {
        void println(String msg) {
            System.out.println("[HelloLang] " + msg);
        }
    }

    @Override
    protected CallTarget parse(ParsingRequest request) throws Exception {
        BufferedReader in = new BufferedReader(request.getSource().getReader());
        String line;
        StringBuilder rslt = new StringBuilder();
        while ((line = in.readLine()) != null) {
            rslt.append(line);
        }

        return HelloParser.parse(this, new Context(), rslt.toString());
    }

    @Override
    protected Context createContext(Env env) {
        return new Context();
    }
}
