package PracticeCement.source;

public class AdapterWithoutExpansion extends AbstractOrderAdapter {

    @Override
    protected String getDelimiter() {
        return "#";
    }
}