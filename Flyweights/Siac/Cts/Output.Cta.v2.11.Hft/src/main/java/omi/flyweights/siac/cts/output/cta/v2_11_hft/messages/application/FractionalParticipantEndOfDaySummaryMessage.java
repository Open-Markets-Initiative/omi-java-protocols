package omi.flyweights.siac.cts.output.cta.v2_11_hft.messages.application;

import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.InstrumentType;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.enums.Tick;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Codec;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Flyweight;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.Message;
import omi.flyweights.siac.cts.output.cta.v2_11_hft.types.TextView;

/**
 * Represents the FractionalParticipantEndOfDaySummaryMessage message from the Output protocol.
 *
 * <p>
 * Provides by security, the Participant Open, High, Low, Last, Volume and Tick information for CTA eligible securities, Local Issues and Bonds. Volume is represented as a fractional value
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class FractionalParticipantEndOfDaySummaryMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Fractional Participant End Of Day Summary Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 58;

    /**
     * Where {@link #securitySymbol()} starts, from the message's start.
     */
    public static final int SECURITY_SYMBOL_OFFSET = 0;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 11;

    /**
     * Where {@link #payloadParticipantId()} starts, from the message's start.
     */
    public static final int PAYLOAD_PARTICIPANT_ID_OFFSET = 12;

    /**
     * Where {@link #previousClosePriceDate()} starts, from the message's start.
     */
    public static final int PREVIOUS_CLOSE_PRICE_DATE_OFFSET = 13;

    /**
     * Where {@link #lastPrice()} starts, from the message's start.
     */
    public static final int LAST_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #lastPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LAST_PRICE_DECIMALS = 6;

    /**
     * Where {@link #highPrice()} starts, from the message's start.
     */
    public static final int HIGH_PRICE_OFFSET = 25;

    /**
     * The decimal places of {@link #highPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int HIGH_PRICE_DECIMALS = 6;

    /**
     * Where {@link #lowPrice()} starts, from the message's start.
     */
    public static final int LOW_PRICE_OFFSET = 33;

    /**
     * The decimal places of {@link #lowPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int LOW_PRICE_DECIMALS = 6;

    /**
     * Where {@link #openPrice()} starts, from the message's start.
     */
    public static final int OPEN_PRICE_OFFSET = 41;

    /**
     * The decimal places of {@link #openPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int OPEN_PRICE_DECIMALS = 6;

    /**
     * Where {@link #fractionalTotalVolume()} starts, from the message's start.
     */
    public static final int FRACTIONAL_TOTAL_VOLUME_OFFSET = 49;

    /**
     * The decimal places of {@link #fractionalTotalVolume()}: its raw integer is the value times ten to this power.
     */
    public static final int FRACTIONAL_TOTAL_VOLUME_DECIMALS = 6;

    /**
     * Where {@link #tick()} starts, from the message's start.
     */
    public static final int TICK_OFFSET = 57;

    private final TextView securitySymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public FractionalParticipantEndOfDaySummaryMessage() {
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
     * Identifies the Security Symbol. Left justified, space-filled
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView securitySymbol() {
        return securitySymbolView.wrap(buffer, offset + SECURITY_SYMBOL_OFFSET);
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Identifies the instrument type relevant to the trade
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Participant ID carried in the message payload (distinct from the message-header Participant ID).
     *
     * @return the character
     */
    public char payloadParticipantId() {
        return (char) (buffer.getByte(offset + PAYLOAD_PARTICIPANT_ID_OFFSET) & 0xFF);
    }

    /**
     * Represents the date the security last traded. Represented in seconds since Epoch
     *
     * @return the value
     */
    public long previousClosePriceDate() {
        return Codec.getIntBE(buffer, offset + PREVIOUS_CLOSE_PRICE_DATE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Represents the last price for that security either on a Consolidated or an individual Participant basis at the time it is disseminated. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of LAST_PRICE_DECIMALS
     */
    public long lastPrice() {
        return Codec.getLongBE(buffer, offset + LAST_PRICE_OFFSET);
    }

    /**
     * Represents the highest price paid for a security during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of HIGH_PRICE_DECIMALS
     */
    public long highPrice() {
        return Codec.getLongBE(buffer, offset + HIGH_PRICE_OFFSET);
    }

    /**
     * Represents the lowest price paid for a security during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of LOW_PRICE_DECIMALS
     */
    public long lowPrice() {
        return Codec.getLongBE(buffer, offset + LOW_PRICE_OFFSET);
    }

    /**
     * Represents the first qualifying price paid for a security during the trading day. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of OPEN_PRICE_DECIMALS
     */
    public long openPrice() {
        return Codec.getLongBE(buffer, offset + OPEN_PRICE_OFFSET);
    }

    /**
     * Contains Total Volume of shares traded in a security either on a Consolidated or an individual Participant basis. Has implied 6 decimal places
     *
     * @return the raw integer, the value times ten to the power of FRACTIONAL_TOTAL_VOLUME_DECIMALS
     */
    public long fractionalTotalVolume() {
        return Codec.getLongBE(buffer, offset + FRACTIONAL_TOTAL_VOLUME_OFFSET);
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value, or null when the protocol declares none for {@link #tickRaw()}
     */
    public Tick tick() {
        return Tick.get(tickRaw());
    }

    /**
     * Represents for a Participant the upward, downward or unchanged price movement in a security's trades
     *
     * @return the value as it was sent
     */
    public char tickRaw() {
        return (char) (buffer.getByte(offset + TICK_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("securitySymbol=").append(securitySymbol());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", payloadParticipantId=").append(payloadParticipantId());
        builder.append(", previousClosePriceDate=").append(previousClosePriceDate());
        builder.append(", lastPrice=").append(Long.toUnsignedString(lastPrice()));
        builder.append(", highPrice=").append(Long.toUnsignedString(highPrice()));
        builder.append(", lowPrice=").append(Long.toUnsignedString(lowPrice()));
        builder.append(", openPrice=").append(Long.toUnsignedString(openPrice()));
        builder.append(", fractionalTotalVolume=").append(Long.toUnsignedString(fractionalTotalVolume()));
        Tick tick = tick();
        if (tick == null) {
            builder.append(", tick=").append(tickRaw());
        }
        else {
            builder.append(", tick=").append(tick.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
