package omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.messages.application;

import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.types.Flyweight;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.types.Message;
import omi.flyweights.euronext.optiq.streamproregulatory.sbe.v6_67.types.TextView;

/**
 * Represents the Rts1PostTradeTransparencyMessage message from the StreamProRegulatory protocol.
 *
 * <p>
 * RTS1PostTradeTransparencyMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Rts1PostTradeTransparencyMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Rts 1 Post Trade Transparency Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 287;

    /**
     * Where {@link #tradingDateAndTime()} starts, from the message's start.
     */
    public static final int TRADING_DATE_AND_TIME_OFFSET = 0;

    /**
     * Where {@link #instrumentIdentificationCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_IDENTIFICATION_CODE_OFFSET = 28;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 40;

    /**
     * Where {@link #missingPrice()} starts, from the message's start.
     */
    public static final int MISSING_PRICE_OFFSET = 60;

    /**
     * Where {@link #priceCurrency()} starts, from the message's start.
     */
    public static final int PRICE_CURRENCY_OFFSET = 64;

    /**
     * Where {@link #priceNotation()} starts, from the message's start.
     */
    public static final int PRICE_NOTATION_OFFSET = 67;

    /**
     * Where {@link #quantity()} starts, from the message's start.
     */
    public static final int QUANTITY_OFFSET = 71;

    /**
     * Where {@link #venueOfExecution()} starts, from the message's start.
     */
    public static final int VENUE_OF_EXECUTION_OFFSET = 91;

    /**
     * Where {@link #thirdCountryTradingVenueExecution()} starts, from the message's start.
     */
    public static final int THIRD_COUNTRY_TRADING_VENUE_EXECUTION_OFFSET = 95;

    /**
     * Where {@link #tradingSystemType()} starts, from the message's start.
     */
    public static final int TRADING_SYSTEM_TYPE_OFFSET = 99;

    /**
     * Where {@link #publicationDateAndTime()} starts, from the message's start.
     */
    public static final int PUBLICATION_DATE_AND_TIME_OFFSET = 103;

    /**
     * Where {@link #venueOfPublication()} starts, from the message's start.
     */
    public static final int VENUE_OF_PUBLICATION_OFFSET = 131;

    /**
     * Where {@link #transactionIdentificationCode()} starts, from the message's start.
     */
    public static final int TRANSACTION_IDENTIFICATION_CODE_OFFSET = 135;

    /**
     * Where {@link #flags()} starts, from the message's start.
     */
    public static final int FLAGS_OFFSET = 187;

    private final TextView tradingDateAndTimeView = new TextView(28, (byte) '\u0000', false, true);

    private final TextView instrumentIdentificationCodeView = new TextView(12, (byte) '\u0000', false, true);

    private final TextView priceView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView missingPriceView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView priceCurrencyView = new TextView(3, (byte) '\u0000', false, true);

    private final TextView priceNotationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView quantityView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView venueOfExecutionView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView thirdCountryTradingVenueExecutionView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView tradingSystemTypeView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView publicationDateAndTimeView = new TextView(28, (byte) '\u0000', false, true);

    private final TextView venueOfPublicationView = new TextView(4, (byte) '\u0000', false, true);

    private final TextView transactionIdentificationCodeView = new TextView(52, (byte) '\u0000', false, true);

    private final TextView flagsView = new TextView(100, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Rts1PostTradeTransparencyMessage() {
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
     * tradingDateAndTime
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView tradingDateAndTime() {
        return tradingDateAndTimeView.wrap(buffer, offset + TRADING_DATE_AND_TIME_OFFSET);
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
     * missingPrice
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView missingPrice() {
        return missingPriceView.wrap(buffer, offset + MISSING_PRICE_OFFSET);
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
     * venueOfExecution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfExecution() {
        return venueOfExecutionView.wrap(buffer, offset + VENUE_OF_EXECUTION_OFFSET);
    }

    /**
     * thirdCountryTradingVenueExecution
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView thirdCountryTradingVenueExecution() {
        return thirdCountryTradingVenueExecutionView.wrap(buffer, offset + THIRD_COUNTRY_TRADING_VENUE_EXECUTION_OFFSET);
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
     * publicationDateAndTime
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView publicationDateAndTime() {
        return publicationDateAndTimeView.wrap(buffer, offset + PUBLICATION_DATE_AND_TIME_OFFSET);
    }

    /**
     * venueOfPublication
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView venueOfPublication() {
        return venueOfPublicationView.wrap(buffer, offset + VENUE_OF_PUBLICATION_OFFSET);
    }

    /**
     * transactionIdentificationCode
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView transactionIdentificationCode() {
        return transactionIdentificationCodeView.wrap(buffer, offset + TRANSACTION_IDENTIFICATION_CODE_OFFSET);
    }

    /**
     * flags
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView flags() {
        return flagsView.wrap(buffer, offset + FLAGS_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("tradingDateAndTime=").append(tradingDateAndTime());
        builder.append(", instrumentIdentificationCode=").append(instrumentIdentificationCode());
        builder.append(", price=").append(price());
        builder.append(", missingPrice=").append(missingPrice());
        builder.append(", priceCurrency=").append(priceCurrency());
        builder.append(", priceNotation=").append(priceNotation());
        builder.append(", quantity=").append(quantity());
        builder.append(", venueOfExecution=").append(venueOfExecution());
        builder.append(", thirdCountryTradingVenueExecution=").append(thirdCountryTradingVenueExecution());
        builder.append(", tradingSystemType=").append(tradingSystemType());
        builder.append(", publicationDateAndTime=").append(publicationDateAndTime());
        builder.append(", venueOfPublication=").append(venueOfPublication());
        builder.append(", transactionIdentificationCode=").append(transactionIdentificationCode());
        builder.append(", flags=").append(flags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
