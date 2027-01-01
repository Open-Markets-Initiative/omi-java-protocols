package omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.messages.application;

import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums.MarketCenter;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums.RegShoAction;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.enums.TradingStatus;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Codec;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Flyweight;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.Message;
import omi.flyweights.cboe.titaniumconsolidated.multicastoneequities.cboeone.v1_4_19.types.TextView;

/**
 * Represents the TradingStatusMessage message from the MulticastOneEquities protocol.
 *
 * <p>
 * The Trading Status message is used to indicate the current trading status of a security on a Cboe exchange.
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
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 8;

    /**
     * Where {@link #marketCenter()} starts, from the message's start.
     */
    public static final int MARKET_CENTER_OFFSET = 16;

    /**
     * Where {@link #tradingStatus()} starts, from the message's start.
     */
    public static final int TRADING_STATUS_OFFSET = 17;

    /**
     * Where {@link #regShoAction()} starts, from the message's start.
     */
    public static final int REG_SHO_ACTION_OFFSET = 18;

    private final TextView symbolView = new TextView(8, (byte) ' ', false, true);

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
     * Timestamp of when the Market Status changed for the specified Market Center. Encoded as the number of nanoseconds since epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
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
        return Codec.getLongBE(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the value, or null when the protocol declares none for {@link #marketCenterRaw()}
     */
    public MarketCenter marketCenter() {
        return MarketCenter.get(marketCenterRaw());
    }

    /**
     * * = All Cboe Markets for this feed Y=BYX Z=BZX A=EDGA X=EDGX
     *
     * @return the value as it was sent
     */
    public char marketCenterRaw() {
        return (char) (buffer.getByte(offset + MARKET_CENTER_OFFSET) & 0xFF);
    }

    /**
     * A=Accepting Orders for Queuing E=Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27) H=Halted L=Late / Post-Market Trading (Effective 02/01/27) O=Overnight Trading (EDGX only) (Effective 02/01/27) P=Pre-Market Trading(Effective 02/01/27) Q=Quote-Only (Cboe listings) S=Exchange Specific Suspension T=Trading(Effective 02/01/27, Regular Trading Hours)
     *
     * @return the value, or null when the protocol declares none for {@link #tradingStatusRaw()}
     */
    public TradingStatus tradingStatus() {
        return TradingStatus.get(tradingStatusRaw());
    }

    /**
     * A=Accepting Orders for Queuing E=Early Trading (BYX, BZX, and EDGA only) (Effective 02/01/27) H=Halted L=Late / Post-Market Trading (Effective 02/01/27) O=Overnight Trading (EDGX only) (Effective 02/01/27) P=Pre-Market Trading(Effective 02/01/27) Q=Quote-Only (Cboe listings) S=Exchange Specific Suspension T=Trading(Effective 02/01/27, Regular Trading Hours)
     *
     * @return the value as it was sent
     */
    public char tradingStatusRaw() {
        return (char) (buffer.getByte(offset + TRADING_STATUS_OFFSET) & 0xFF);
    }

    /**
     * 0=No price test in effect 1=Reg SHO price test restriction in effect
     *
     * @return the value, or null when the protocol declares none for {@link #regShoActionRaw()}
     */
    public RegShoAction regShoAction() {
        return RegShoAction.get(regShoActionRaw());
    }

    /**
     * 0=No price test in effect 1=Reg SHO price test restriction in effect
     *
     * @return the value as it was sent
     */
    public char regShoActionRaw() {
        return (char) (buffer.getByte(offset + REG_SHO_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", symbol=").append(symbol());
        MarketCenter marketCenter = marketCenter();
        if (marketCenter == null) {
            builder.append(", marketCenter=").append(marketCenterRaw());
        }
        else {
            builder.append(", marketCenter=").append(marketCenter.name());
        }
        TradingStatus tradingStatus = tradingStatus();
        if (tradingStatus == null) {
            builder.append(", tradingStatus=").append(tradingStatusRaw());
        }
        else {
            builder.append(", tradingStatus=").append(tradingStatus.name());
        }
        RegShoAction regShoAction = regShoAction();
        if (regShoAction == null) {
            builder.append(", regShoAction=").append(regShoActionRaw());
        }
        else {
            builder.append(", regShoAction=").append(regShoAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
