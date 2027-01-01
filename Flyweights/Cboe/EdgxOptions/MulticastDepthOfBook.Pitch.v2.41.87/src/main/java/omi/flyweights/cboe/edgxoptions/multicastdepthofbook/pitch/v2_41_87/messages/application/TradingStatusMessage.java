package omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.messages.application;

import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.enums.GthTradingStatus;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.enums.TradingStatus;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.types.Codec;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.types.Flyweight;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.types.Message;
import omi.flyweights.cboe.edgxoptions.multicastdepthofbook.pitch.v2_41_87.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastDepthOfBook protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of a security. A Trading Status message will be sent whenever a security's trading status changes. A Trading Status message will be sent for all securities as they transition through various trading states. The Trading Status field will be used to represent the status of the RTH and Curb sessions. RTH and Curb times vary by product and trading day. The GTH Trading Status field will be used to represent the status of series that trade during the GTH session.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradingStatusMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trading Status Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 16;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 12;

    /**
     * Where {@link #gthTradingStatus()} starts, from the message's start.
     */
    public static final int GTH_TRADING_STATUS_OFFSET = 14;

    private final TextView symbolView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradingStatusMessage() {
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
     * Nanosecond offset from last unit timestamp.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntLE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long symbolRaw() {
        return Codec.getUnsigned6BE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * H = Halted, L = Curb Trading (C1 Only), Q = Quote-Only, R = Opening Rotation, T = RTH Trading.
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * H = Halted, L = Curb Trading (C1 Only), Q = Quote-Only, R = Opening Rotation, T = RTH Trading.
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * C1 Only. H = Halted, Q = Quote-Only, R = Opening Rotation, T = Trading.
     *
     * @return the value, or null when the protocol declares none for {@link #gthTradingStatusRaw()}
     */
    public GthTradingStatus gthTradingStatus() {
        return GthTradingStatus.get(gthTradingStatusRaw());
    }

    /**
     * C1 Only. H = Halted, Q = Quote-Only, R = Opening Rotation, T = Trading.
     *
     * @return the value as it was sent
     */
    public char gthTradingStatusRaw() {
        return (char) (buffer.getByte(offset + GTH_TRADING_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        builder.append(", symbol=").append(symbol());
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        GthTradingStatus gthTradingStatus = gthTradingStatus();
        if (gthTradingStatus == null) {
            builder.append(", gthTradingStatus=").append(gthTradingStatusRaw());
        }
        else {
            builder.append(", gthTradingStatus=").append(gthTradingStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
