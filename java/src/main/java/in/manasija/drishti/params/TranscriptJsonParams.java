package in.manasija.drishti.params;

/**
 * Lookup for {@code GET /v1/concalls/transcript/json}: one concall's transcript as JSON turns.
 *
 * <p>Identify the call with {@link #id(String)}, or with {@link #quarter(String)} and
 * {@link #symbol(String)} or {@link #scripCode(String)}. Setters are fluent and every unset
 * filter is omitted from the request:
 *
 * <pre>{@code
 * new TranscriptJsonParams().quarter("q4_26").symbol("TCS").includeWords(true)
 * }</pre>
 *
 * @see in.manasija.drishti.DrishtiClient#getConcallsTranscriptJson(TranscriptJsonParams)
 */
public final class TranscriptJsonParams extends QueryParams<TranscriptJsonParams> {

    /** Creates an empty lookup; set the id, or the quarter and company. */
    public TranscriptJsonParams() {
    }

    /**
     * Selects the call by its id.
     *
     * @param value the conference call id, or {@code null} to clear it
     * @return this object, for chaining
     */
    public TranscriptJsonParams id(String value) {
        return set("id", value);
    }

    /**
     * Sets the fiscal quarter.
     *
     * @param value the fiscal quarter, written {@code q<quarter>_<yy>}, or {@code null} to clear it
     * @return this object, for chaining
     */
    public TranscriptJsonParams quarter(String value) {
        return set("quarter", value);
    }

    /**
     * Selects the company by NSE trading symbol.
     *
     * @param value the trading symbol, or {@code null} to clear it
     * @return this object, for chaining
     */
    public TranscriptJsonParams symbol(String value) {
        return set("symbol", value);
    }

    /**
     * Selects the company by BSE scrip code.
     *
     * @param value the BSE scrip code, or {@code null} to clear it
     * @return this object, for chaining
     */
    public TranscriptJsonParams scripCode(String value) {
        return set("scrip_code", value);
    }

    /**
     * Adds word timestamps to each turn ({@code turns[].words}); costs one extra credit.
     *
     * @param value whether to include words, or {@code null} to clear it
     * @return this object, for chaining
     */
    public TranscriptJsonParams includeWords(Boolean value) {
        return set("include_words", value);
    }
}
