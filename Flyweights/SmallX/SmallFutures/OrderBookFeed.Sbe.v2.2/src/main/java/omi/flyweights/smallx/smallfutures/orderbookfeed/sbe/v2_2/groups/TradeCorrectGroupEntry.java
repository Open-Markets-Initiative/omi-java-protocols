package omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.groups;

import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.AggressorSide;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.enums.TradeUpdateAction;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Codec;
import omi.flyweights.smallx.smallfutures.orderbookfeed.sbe.v2_2.types.Flyweight;
import org.agrona.DirectBuffer;

/**
 * One entry of Trade Correct Group.
 *
 * <p>
 * NoTrades
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class TradeCorrectGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 52;

    /**
     * Where {@link #tradeUpdateAction()} starts, from the entry's start.
     */
    public static final int TRADE_UPDATE_ACTION_OFFSET = 0;

    /**
     * Where {@link #tradeId()} starts, from the entry's start.
     */
    public static final int TRADE_ID_OFFSET = 1;

    /**
     * Where {@link #time()} starts, from the entry's start.
     */
    public static final int TIME_OFFSET = 9;

    /**
     * Where {@link #price()} starts, from the entry's start.
     */
    public static final int PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #price()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_DECIMALS = 7;

    /**
     * Where {@link #size()} starts, from the entry's start.
     */
    public static final int SIZE_OFFSET = 25;

    /**
     * The decimal places of {@link #size()}: its raw integer is the value times ten to this power.
     */
    public static final int SIZE_DECIMALS = 0;

    /**
     * Where {@link #aggressorSide()} starts, from the entry's start.
     */
    public static final int AGGRESSOR_SIDE_OFFSET = 33;

    /**
     * Where {@link #buyOrderId()} starts, from the entry's start.
     */
    public static final int BUY_ORDER_ID_OFFSET = 34;

    /**
     * Where {@link #sellOrderId()} starts, from the entry's start.
     */
    public static final int SELL_ORDER_ID_OFFSET = 42;

    /**
     * Where {@link #tradeConditions()} starts, from the entry's start.
     */
    public static final int TRADE_CONDITIONS_OFFSET = 50;

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public TradeCorrectGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * Trade update type
     *
     * @return the value, or null when the protocol declares none for {@link #tradeUpdateActionRaw()}
     */
    public TradeUpdateAction tradeUpdateAction() {
        return TradeUpdateAction.get(tradeUpdateActionRaw());
    }

    /**
     * Trade update type
     *
     * @return the value as it was sent
     */
    public char tradeUpdateActionRaw() {
        return (char) (buffer.getByte(offset + TRADE_UPDATE_ACTION_OFFSET) & 0xFF);
    }

    /**
     * Unique numeric trade identifier
     *
     * @return the value
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * Trade timestamp, or the order timestamp in the Order Book Snapshot Message
     *
     * @return nanoseconds since the Unix epoch
     */
    public long time() {
        return Codec.getLongLE(buffer, offset + TIME_OFFSET);
    }

    /**
     * Trade price, or the order price in the Order Book Snapshot Message
     *
     * @return the raw integer, the value times ten to the power of PRICE_DECIMALS
     */
    public long price() {
        return Codec.getLongLE(buffer, offset + PRICE_OFFSET);
    }

    /**
     * Trade quantity, or the order quantity in order book messages
     *
     * @return the raw integer, the value times ten to the power of SIZE_DECIMALS
     */
    public long size() {
        return Codec.getLongLE(buffer, offset + SIZE_OFFSET);
    }

    /**
     * Trade aggressor side
     *
     * @return the value, or null when the protocol declares none for {@link #aggressorSideRaw()}
     */
    public AggressorSide aggressorSide() {
        return AggressorSide.get(aggressorSideRaw());
    }

    /**
     * Trade aggressor side
     *
     * @return the value as it was sent
     */
    public char aggressorSideRaw() {
        return (char) (buffer.getByte(offset + AGGRESSOR_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Id of the 'buy' order. Order id here is the same as reported in FIX protocol
     *
     * @return the value
     */
    public long buyOrderId() {
        return Codec.getLongLE(buffer, offset + BUY_ORDER_ID_OFFSET);
    }

    /**
     * Id of the 'sell' order. Order id here is the same as reported in FIX protocol
     *
     * @return the value
     */
    public long sellOrderId() {
        return Codec.getLongLE(buffer, offset + SELL_ORDER_ID_OFFSET);
    }

    /**
     * Bit set of trade condition flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public short tradeConditions() {
        return Codec.getShortLE(buffer, offset + TRADE_CONDITIONS_OFFSET);
    }

    /**
     * Spread leg fill with calculated synthetic price
     *
     * @return bit 0 of {@link #tradeConditions()}
     */
    public boolean tradeConditionsSynthetic() {
        return (tradeConditions() & 1L) != 0L;
    }

    /**
     * Trade is a result of opening auction
     *
     * @return bit 1 of {@link #tradeConditions()}
     */
    public boolean tradeConditionsAuction() {
        return ((tradeConditions() >>> 1) & 1L) != 0L;
    }

    /**
     * 14 reserved bits
     *
     * @return bits 2 through 15 of {@link #tradeConditions()}
     */
    public int tradeConditionsReserved3To() {
        return (int) ((tradeConditions() >>> 2) & 0x3FFFL);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        TradeUpdateAction tradeUpdateAction = tradeUpdateAction();
        if (tradeUpdateAction == null) {
            builder.append("tradeUpdateAction=").append(tradeUpdateActionRaw());
        }
        else {
            builder.append("tradeUpdateAction=").append(tradeUpdateAction.name());
        }
        builder.append(", tradeId=").append(tradeId());
        builder.append(", time=").append(time());
        builder.append(", price=").append(price());
        builder.append(", size=").append(size());
        AggressorSide aggressorSide = aggressorSide();
        if (aggressorSide == null) {
            builder.append(", aggressorSide=").append(aggressorSideRaw());
        }
        else {
            builder.append(", aggressorSide=").append(aggressorSide.name());
        }
        builder.append(", buyOrderId=").append(buyOrderId());
        builder.append(", sellOrderId=").append(sellOrderId());
        builder.append(", tradeConditions=").append(tradeConditions());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
