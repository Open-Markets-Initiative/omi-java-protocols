package omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.messages.application;

import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.enums.MarketCode;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.enums.OperationalHaltAction;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.types.Codec;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.types.Flyweight;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.types.Message;
import omi.flyweights.nasdaq.psxequities.totalview.glimpse.v5_0_2022.types.TextView;

/**
 * Represents the OperationalHaltMessage message from the TotalView protocol.
 *
 * <p>
 * The Exchange uses this message to indicate the current Operational Status of a security to the trading community. An Operational Halt means that there has been an interruption of service on the identified security impacting only the designated Market Center. PSX GLIMPSE will distribute the Operational Halt message on a last seen basis.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OperationalHaltMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Operational Halt Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #stockLocate()} starts, from the message's start.
     */
    public static final int STOCK_LOCATE_OFFSET = 0;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 2;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 4;

    /**
     * Where {@link #stock()} starts, from the message's start.
     */
    public static final int STOCK_OFFSET = 10;

    /**
     * Where {@link #marketCode()} starts, from the message's start.
     */
    public static final int MARKET_CODE_OFFSET = 18;

    /**
     * Where {@link #operationalHaltAction()} starts, from the message's start.
     */
    public static final int OPERATIONAL_HALT_ACTION_OFFSET = 19;

    private final TextView stockView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OperationalHaltMessage() {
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
     * Always 0
     *
     * @return the value
     */
    public int stockLocate() {
        return Codec.getShortBE(buffer, offset + STOCK_LOCATE_OFFSET) & 0xFFFF;
    }

    /**
     * Nasdaq PSX internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Nanoseconds since midnight.
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Stock symbol, right padded with spaces
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView stock() {
        return stockView.wrap(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Stock symbol, right padded with spaces
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long stockRaw() {
        return Codec.getLongBE(buffer, offset + STOCK_OFFSET);
    }

    /**
     * Market center identifier
     *
     * @return the value, or null when the protocol declares none for {@link #marketCodeRaw()}
     */
    public MarketCode marketCode() {
        return MarketCode.get(marketCodeRaw());
    }

    /**
     * Market center identifier
     *
     * @return the value as it was sent
     */
    public char marketCodeRaw() {
        return (char) (buffer.getByte(offset + MARKET_CODE_OFFSET) & 0xFF);
    }

    /**
     * Operational halt action
     *
     * @return the value, or null when the protocol declares none for {@link #operationalHaltActionRaw()}
     */
    public OperationalHaltAction operationalHaltAction() {
        return OperationalHaltAction.get(operationalHaltActionRaw());
    }

    /**
     * Operational halt action
     *
     * @return the value as it was sent
     */
    public char operationalHaltActionRaw() {
        return (char) (buffer.getByte(offset + OPERATIONAL_HALT_ACTION_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("stockLocate=").append(stockLocate());
        builder.append(", trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", stock=").append(stock());
        MarketCode marketCode = marketCode();
        if (marketCode == null) {
            builder.append(", marketCode=").append(marketCodeRaw());
        }
        else {
            builder.append(", marketCode=").append(marketCode.name());
        }
        OperationalHaltAction operationalHaltAction = operationalHaltAction();
        if (operationalHaltAction == null) {
            builder.append(", operationalHaltAction=").append(operationalHaltActionRaw());
        }
        else {
            builder.append(", operationalHaltAction=").append(operationalHaltAction.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
