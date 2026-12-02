package omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.messages.application;

import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Codec;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Flyweight;
import omi.flyweights.asx.asxderivatives.ntp.itch.v1_05.types.Message;

/**
 * Represents the EquilibriumPriceMessage message from the Ntp protocol.
 *
 * <p>
 * This message is disseminated in response to changes in the equilibrium price for an order book during a pre-open period
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EquilibriumPriceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Equilibrium Price Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 42;

    /**
     * Where {@link #nanoseconds()} starts, from the message's start.
     */
    public static final int NANOSECONDS_OFFSET = 0;

    /**
     * Where {@link #tradeDate()} starts, from the message's start.
     */
    public static final int TRADE_DATE_OFFSET = 4;

    /**
     * Where {@link #tradeableInstrumentId()} starts, from the message's start.
     */
    public static final int TRADEABLE_INSTRUMENT_ID_OFFSET = 6;

    /**
     * Where {@link #equilibriumPrice()} starts, from the message's start.
     */
    public static final int EQUILIBRIUM_PRICE_OFFSET = 10;

    /**
     * The decimal places of {@link #equilibriumPrice()}: its raw integer is the value times ten to this power.
     */
    public static final int EQUILIBRIUM_PRICE_DECIMALS = 2;

    /**
     * Where {@link #matchedQuantity()} starts, from the message's start.
     */
    public static final int MATCHED_QUANTITY_OFFSET = 18;

    /**
     * Where {@link #bidQuantity()} starts, from the message's start.
     */
    public static final int BID_QUANTITY_OFFSET = 26;

    /**
     * Where {@link #askQuantity()} starts, from the message's start.
     */
    public static final int ASK_QUANTITY_OFFSET = 34;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EquilibriumPriceMessage() {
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
     * Nanoseconds portion of the Nanoseconds, accurate to 1,000 nanoseconds.
     *
     * @return the value
     */
    public long nanoseconds() {
        return Codec.getIntBE(buffer, offset + NANOSECONDS_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Trade Date. Represented as number of days since 1 January 1970.
     *
     * @return the value
     */
    public int tradeDate() {
        return Codec.getShortBE(buffer, offset + TRADE_DATE_OFFSET) & 0xFFFF;
    }

    /**
     * Identifier of the Order Book.
     *
     * @return the value
     */
    public long tradeableInstrumentId() {
        return Codec.getIntBE(buffer, offset + TRADEABLE_INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Price at which matching will occur.
     *
     * @return the raw integer, the value times ten to the power of EQUILIBRIUM_PRICE_DECIMALS
     */
    public long equilibriumPrice() {
        return Codec.getLongBE(buffer, offset + EQUILIBRIUM_PRICE_OFFSET);
    }

    /**
     * The indicative auction volume.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long matchedQuantity() {
        return Codec.getLongBE(buffer, offset + MATCHED_QUANTITY_OFFSET);
    }

    /**
     * Total Bid Quantity available for execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long bidQuantity() {
        return Codec.getLongBE(buffer, offset + BID_QUANTITY_OFFSET);
    }

    /**
     * Total Ask Quantity available for execution.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long askQuantity() {
        return Codec.getLongBE(buffer, offset + ASK_QUANTITY_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("nanoseconds=").append(nanoseconds());
        builder.append(", tradeDate=").append(tradeDate());
        builder.append(", tradeableInstrumentId=").append(tradeableInstrumentId());
        builder.append(", equilibriumPrice=").append(equilibriumPrice());
        builder.append(", matchedQuantity=").append(Long.toUnsignedString(matchedQuantity()));
        builder.append(", bidQuantity=").append(Long.toUnsignedString(bidQuantity()));
        builder.append(", askQuantity=").append(Long.toUnsignedString(askQuantity()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
