package omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.enums.PriceUpdateType;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.snapshotfulldepth.wats.v1_7_6_20.types.Message;

/**
 * Represents the PriceUpdate message from the SnapshotFullDepth protocol.
 *
 * <p>
 * Message indicating a price or YTM update
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class PriceUpdate extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Price Update";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 0;

    /**
     * Where {@link #priceUpdateType()} starts, from the message's start.
     */
    public static final int PRICE_UPDATE_TYPE_OFFSET = 4;

    /**
     * Where {@link #priceYtmPresence()} starts, from the message's start.
     */
    public static final int PRICE_YTM_PRESENCE_OFFSET = 5;

    /**
     * Where {@link #value()} starts, from the message's start.
     */
    public static final int VALUE_OFFSET = 7;

    /**
     * The decimal places of {@link #value()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_DECIMALS = 8;

    /**
     * Where {@link #valueBid()} starts, from the message's start.
     */
    public static final int VALUE_BID_OFFSET = 15;

    /**
     * The decimal places of {@link #valueBid()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_BID_DECIMALS = 8;

    /**
     * Where {@link #valueAsk()} starts, from the message's start.
     */
    public static final int VALUE_ASK_OFFSET = 23;

    /**
     * The decimal places of {@link #valueAsk()}: its raw integer is the value times ten to this power.
     */
    public static final int VALUE_ASK_DECIMALS = 8;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public PriceUpdate() {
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
     * ID of financial instrument
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntLE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates price update message variant
     *
     * @return the value, or null when the protocol declares none for {@link #priceUpdateTypeRaw()}
     */
    public PriceUpdateType priceUpdateType() {
        return PriceUpdateType.get(priceUpdateTypeRaw());
    }

    /**
     * Indicates price update message variant
     *
     * @return the value as it was sent
     */
    public short priceUpdateTypeRaw() {
        return (short) (buffer.getByte(offset + PRICE_UPDATE_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Bit flags indicating the filling of 'value', 'valueAsk', 'valueBid' attributes in the price update message
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short priceYtmPresence() {
        return Codec.getShortLE(buffer, offset + PRICE_YTM_PRESENCE_OFFSET);
    }

    /**
     * A price was provided
     *
     * @return bit 0 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceValuePriceYtmPresence() {
        return (priceYtmPresence() & 1L) != 0L;
    }

    /**
     * A bid price was provided
     *
     * @return bit 1 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceValueBidPriceYtmPresence() {
        return ((priceYtmPresence() >>> 1) & 1L) != 0L;
    }

    /**
     * An ask price was provided
     *
     * @return bit 2 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceValueAskPriceYtmPresence() {
        return ((priceYtmPresence() >>> 2) & 1L) != 0L;
    }

    /**
     * YTM was not provided due to the absence of its calculation
     *
     * @return bit 3 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceYtmNoCalc() {
        return ((priceYtmPresence() >>> 3) & 1L) != 0L;
    }

    /**
     * Bid YTM was not provided due to the absence of its calculation
     *
     * @return bit 4 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceYtmBidNoCalc() {
        return ((priceYtmPresence() >>> 4) & 1L) != 0L;
    }

    /**
     * Ask YTM was not provided due to the absence of its calculation
     *
     * @return bit 5 of {@link #priceYtmPresence()}
     */
    public boolean priceYtmPresenceYtmAskNoCalc() {
        return ((priceYtmPresence() >>> 5) & 1L) != 0L;
    }

    /**
     * Reserved
     *
     * @return bits 6 through 15 of {@link #priceYtmPresence()}
     */
    public int priceYtmPresenceReserved() {
        return (int) ((priceYtmPresence() >>> 6) & 0x3FFL);
    }

    /**
     * Indicates the updated price or YTM
     *
     * @return the raw integer, the value times ten to the power of VALUE_DECIMALS
     */
    public long value() {
        return Codec.getLongLE(buffer, offset + VALUE_OFFSET);
    }

    /**
     * Indicates the updated bid price or bid YTM
     *
     * @return the raw integer, the value times ten to the power of VALUE_BID_DECIMALS
     */
    public long valueBid() {
        return Codec.getLongLE(buffer, offset + VALUE_BID_OFFSET);
    }

    /**
     * Indicates the updated ask price or ask YTM
     *
     * @return the raw integer, the value times ten to the power of VALUE_ASK_DECIMALS
     */
    public long valueAsk() {
        return Codec.getLongLE(buffer, offset + VALUE_ASK_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("instrumentId=").append(instrumentId());
        PriceUpdateType priceUpdateType = priceUpdateType();
        if (priceUpdateType == null) {
            builder.append(", priceUpdateType=").append(priceUpdateTypeRaw());
        }
        else {
            builder.append(", priceUpdateType=").append(priceUpdateType.name());
        }
        builder.append(", priceYtmPresence=").append(priceYtmPresence());
        builder.append(", value=").append(value());
        builder.append(", valueBid=").append(valueBid());
        builder.append(", valueAsk=").append(valueAsk());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
