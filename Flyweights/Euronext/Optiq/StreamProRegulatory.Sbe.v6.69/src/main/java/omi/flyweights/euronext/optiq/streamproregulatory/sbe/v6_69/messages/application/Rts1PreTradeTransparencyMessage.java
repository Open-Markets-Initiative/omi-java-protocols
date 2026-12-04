package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.messages.application;

import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.types.Flyweight;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.types.Message;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_69.types.TextView;

/**
 * Represents the Rts1PreTradeTransparencyMessage message from the StreamProRegulatory protocol.
 *
 * <p>
 * RTS1PreTradeTransparencyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Rts1PreTradeTransparencyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rts 1 Pre Trade Transparency Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 172;

    /**
     * Where {@link #updateDateAndTime()} starts, from the message's start.
     */
    public static final int UPDATE_DATE_AND_TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 28;

    /**
     * Where {@link #side()} starts, from the message's start.
     */
    public static final int SIDE_OFFSET = 40;

    /**
     * Where {@link #marketMaker()} starts, from the message's start.
     */
    public static final int MARKET_MAKER_OFFSET = 44;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 64;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 84;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 87;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 91;

    /**
     * Where {@link #quantityCurrency()} starts, from the message's start.
     */
    public static final int QUANTITY_CURRENCY_OFFSET = 111;

    /**
     * Where {@link #aggregatedNumberOfOrdersAndQuotes()} starts, from the message's start.
     */
    public static final int AGGREGATED_NUMBER_OF_ORDERS_AND_QUOTES_OFFSET = 114;

    /**
     * Where {@link #venue()} starts, from the message's start.
     */
    public static final int VENUE_OFFSET = 132;

    /**
     * Where {@link #tradingSystemType()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TYPE_OFFSET = 136;

    /**
     * Where {@link #tradingPhase()} starts, from the message's start.
     */
    public static final int TRADING_PHASE_OFFSET = 140;

    /**
     * Where {@link #publicationDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_AND_TIME_OFFSET = 144;

    private final TextView updateDateAndTimeView = new TextView(28, (byte) '\u0000', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView sideView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView marketMakerView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView priceView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView quantityView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView quantityCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView aggregatedNumberOfOrdersAndQuotesView = new TextView(18, (byte) '\u0000', false, true);

    private final TextView venueView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradingSystemTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradingPhaseView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView publicationDateAndTimeView = new TextView(28, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Rts1PreTradeTransparencyMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * updateDateAndTime
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView updateDateAndTime() {
        return updateDateAndTimeView.wrap(buffer, offset + UPDATE_DATE_AND_TIME_OFFSET);
    }

    /**
     * instrumentIdentificationCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentIdentificationCode() {
        return instrumentIdentificationCodeView.wrap(buffer, offset + INSTRUMENT_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * side
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView side() {
        return sideView.wrap(buffer, offset + SIDE_OFFSET);
    }

    /**
     * marketMaker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView marketMaker() {
        return marketMakerView.wrap(buffer, offset + MARKET_MAKER_OFFSET);
    }

    /**
     * price
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView price() {
        return priceView.wrap(buffer, offset + PRICE_OFFSET);
    }

    /**
     * priceCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceCurrency() {
        return priceCurrencyView.wrap(buffer, offset + PRICE_CURRENCY_OFFSET);
    }

    /**
     * priceNotation
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView priceNotation() {
        return priceNotationView.wrap(buffer, offset + PRICE_NOTATION_OFFSET);
    }

    /**
     * quantity
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantity() {
        return quantityView.wrap(buffer, offset + QUANTITY_OFFSET);
    }

    /**
     * quantityCurrency
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView quantityCurrency() {
        return quantityCurrencyView.wrap(buffer, offset + QUANTITY_CURRENCY_OFFSET);
    }

    /**
     * aggregatedNumberOfOrdersAndQuotes
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView aggregatedNumberOfOrdersAndQuotes() {
        return aggregatedNumberOfOrdersAndQuotesView.wrap(buffer, offset + AGGREGATED_NUMBER_OF_ORDERS_AND_QUOTES_OFFSET);
    }

    /**
     * venue
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venue() {
        return venueView.wrap(buffer, offset + VENUE_OFFSET);
    }

    /**
     * tradingSystemType
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingSystemType() {
        return tradingSystemTypeView.wrap(buffer, offset + TRADING_SYSTEM_TYPE_OFFSET);
    }

    /**
     * tradingPhase
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingPhase() {
        return tradingPhaseView.wrap(buffer, offset + TRADING_PHASE_OFFSET);
    }

    /**
     * publicationDateAndTime
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicationDateAndTime() {
        return publicationDateAndTimeView.wrap(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("updateDateAndTime=").append(updateDateAndTime());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", side=").append(side());
        builder.append(", marketMaker=").append(marketMaker());
        builder.append(", price=").append(price());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", quantity=").append(quantity());
        builder.append(", quantityCurrency=").append(quantityCurrency());
        builder.append(", aggregatedNumberOfOrdersAndQuotes=").append(aggregatedNumberOfOrdersAndQuotes());
        builder.append(", venue=").append(venue());
        builder.append(", tradingSystemType=").append(tradingSystemType());
        builder.append(", tradingPhase=").append(tradingPhase());
        builder.append(", publicationDateAndTime=").append(publicationDateAndTime());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
