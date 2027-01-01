package omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.messages.application;

import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums.GthTradingStatus;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.enums.TradingStatus;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Codec;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Flyweight;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.Message;
import omi.flyweights.cboe.c1options.complexoptionsfutures.pitch.v1_0_0.types.TextView;

/**
 * Represents the TradingStatusMessage message from the ComplexOptionsFutures protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of a complex instrument. A Trading Status message will be sent whenever a complex instrument trading status changes. A Trading Status message will be sent for all complex instruments as they transition through various trading states. Starting at 7:30 a.m. ET, Cboe will send a Trading Status of Q once orders can be accepted for queuing in preparation for the RTH open. At or after 9:30 a.m. ET, Cboe will send a Trading Status of T as series are open for trading. Cboe will send a Trading Status of L as SPX or VIX series transition from RTH trading to Curb trading. A Trading Status message will also be sent: for a Regulatory Halt Q=Quotingperiod in any series where the underlying has experienced a Regulatory Halt as well as the T=Trading resumption for the same series. for instruments that are in a Q=Quoting period for auctions. The Trading Status field will be used to represent the status of the RTH (9:30 a.m. ET - 4:15 p.m. ET) and Curb sessions. The GTH Trading Status field will be used to represent the status of series that trade during the GTH session. The GTH session runs from 8:15 p.m. to 9:25 a.m. ET for SPX and VIX series.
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
     * Where {@link #complexSymbolId()} starts, from the message's start.
     */
    public static final int COMPLEX_SYMBOL_ID_OFFSET = 4;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 12;

    /**
     * Where {@link #gthTradingStatus()} starts, from the message's start.
     */
    public static final int GTH_TRADING_STATUS_OFFSET = 14;

    private final TextView complexSymbolIdView = new TextView(6, (byte) ' ', false, true);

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
     * Complex Symbol right padded with spaces.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complexSymbolId() {
        return complexSymbolIdView.wrap(buffer, offset + COMPLEX_SYMBOL_ID_OFFSET);
    }

    /**
     * Complex Symbol right padded with spaces.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long complexSymbolIdRaw() {
        return Codec.getUnsigned6BE(buffer, offset + COMPLEX_SYMBOL_ID_OFFSET);
    }

    /**
     * H=Halted L=Curb Trading Q=Quote-Only T=RTH Trading
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * H=Halted L=Curb Trading Q=Quote-Only T=RTH Trading
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * H=Halted Q=Quote-Only T=Trading
     *
     * @return the value, or null when the protocol declares none for {@link #gthTradingStatusRaw()}
     */
    public GthTradingStatus gthTradingStatus() {
        return GthTradingStatus.get(gthTradingStatusRaw());
    }

    /**
     * H=Halted Q=Quote-Only T=Trading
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
        builder.append(", complexSymbolId=").append(complexSymbolId());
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
