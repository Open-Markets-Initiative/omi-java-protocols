package omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.messages.application;

import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums.Bypass;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums.CrossType;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.enums.SettlementType;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Codec;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Flyweight;
import omi.flyweights.tradelogiq.omegaats.multicastlevel2.itch.v2_01.types.Message;

/**
 * Represents the CrossTradeMessage message from the MulticastLevel2 protocol.
 *
 * <p>
 * Cross trades are only accepted on Omega ATS.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class CrossTradeMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Cross Trade Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 31;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 0;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 1;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 3;

    /**
     * Where {@link #shares()} starts, from the message's start.
     */
    public static final int SHARES_OFFSET = 11;

    /**
     * Where {@link #price()} starts, from the message's start.
     */
    public static final int PRICE_OFFSET = 15;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 4;

    /**
     * Where {@link #matchNumber()} starts, from the message's start.
     */
    public static final int MATCH_NUMBER_OFFSET = 19;

    /**
     * Where {@link #buyBrokerId()} starts, from the message's start.
     */
    public static final int BUY_BROKER_ID_OFFSET = 23;

    /**
     * Where {@link #sellBrokerId()} starts, from the message's start.
     */
    public static final int SELL_BROKER_ID_OFFSET = 25;

    /**
     * Where {@link #bypass()} starts, from the message's start.
     */
    public static final int BYPASS_OFFSET = 27;

    /**
     * Where {@link #settlementType()} starts, from the message's start.
     */
    public static final int SETTLEMENT_TYPE_OFFSET = 28;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public CrossTradeMessage() {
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
     * The kind of cross being reported
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The kind of cross being reported
     *
     * @return the value as it was sent
     */
    public char crossTypeRaw() {
        return (char) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Internal instrument identifier for Omega ATS and Lynx ATS
     *
     * @return the value
     */
    public int instrumentId() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long timestamp() {
        return Codec.getLongBE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Total number of shares associated with the order being added to the book
     *
     * @return the value
     */
    public long shares() {
        return Codec.getIntBE(buffer, offset + SHARES_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The display price of the new order.
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getIntBE(buffer, offset + PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Day unique Match Number for this execution.
     *
     * @return the value
     */
    public long matchNumber() {
        return Codec.getIntBE(buffer, offset + MATCH_NUMBER_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Buy broker number or '1' for anonymous
     *
     * @return the value
     */
    public int buyBrokerId() {
        return Codec.getShortBE(buffer, offset + BUY_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Sell broker number or '1' for anonymous
     *
     * @return the value
     */
    public int sellBrokerId() {
        return Codec.getShortBE(buffer, offset + SELL_BROKER_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Whether the cross bypassed the order book
     *
     * @return the value, or null when the protocol declares none for {@link #bypassRaw()}
     */
    public Bypass bypass() {
        return Bypass.get(bypassRaw());
    }

    /**
     * Whether the cross bypassed the order book
     *
     * @return the value as it was sent
     */
    public char bypassRaw() {
        return (char) (buffer.getByte(offset + BYPASS_OFFSET) & 0xFF);
    }

    /**
     * Settlement terms of the cross
     *
     * @return the value, or null when the protocol declares none for {@link #settlementTypeRaw()}
     */
    public SettlementType settlementType() {
        return SettlementType.get(settlementTypeRaw());
    }

    /**
     * Settlement terms of the cross
     *
     * @return the value as it was sent
     */
    public char settlementTypeRaw() {
        return (char) (buffer.getByte(offset + SETTLEMENT_TYPE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append("crossType=").append(crossTypeRaw());
        }
        else {
            builder.append("crossType=").append(crossType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", timestamp=").append(Long.toUnsignedString(timestamp()));
        builder.append(", shares=").append(shares());
        builder.append(", price=").append(price());
        builder.append(", matchNumber=").append(matchNumber());
        builder.append(", buyBrokerId=").append(buyBrokerId());
        builder.append(", sellBrokerId=").append(sellBrokerId());
        Bypass bypass = bypass();
        if (bypass == null) {
            builder.append(", bypass=").append(bypassRaw());
        }
        else {
            builder.append(", bypass=").append(bypass.name());
        }
        SettlementType settlementType = settlementType();
        if (settlementType == null) {
            builder.append(", settlementType=").append(settlementTypeRaw());
        }
        else {
            builder.append(", settlementType=").append(settlementType.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
