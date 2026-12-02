package omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.messages.application;

import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.enums.CrossType;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.enums.SourceVenue;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Codec;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Flyweight;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.Message;
import omi.flyweights.lseg.turquoise.recovery.gtp.v26_3.types.TextView;

/**
 * Represents the TradeCrossMessage message from the Recovery protocol.
 *
 * <p>
 * Sent to indicate a cross trade execution
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class TradeCrossMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Trade Cross Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 80;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 0;

    /**
     * Where {@link #transactionTime()} starts, from the message's start.
     */
    public static final int TRANSACTION_TIME_OFFSET = 8;

    /**
     * Where {@link #sourceVenue()} starts, from the message's start.
     */
    public static final int SOURCE_VENUE_OFFSET = 16;

    /**
     * Where {@link #executedSize()} starts, from the message's start.
     */
    public static final int EXECUTED_SIZE_OFFSET = 18;

    /**
     * The decimal places of {@link #executedSize()}: its raw integer is the value times ten to this power.
     */
    public static final int EXECUTED_SIZE_DECIMALS = 8;

    /**
     * Where {@link #instrument()} starts, from the message's start.
     */
    public static final int INSTRUMENT_OFFSET = 26;

    /**
     * Where {@link #pricePrice()} starts, from the message's start.
     */
    public static final int PRICE_PRICE_OFFSET = 34;

    /**
     * The decimal places of {@link #pricePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int PRICE_PRICE_DECIMALS = 8;

    /**
     * Where {@link #tradeId()} starts, from the message's start.
     */
    public static final int TRADE_ID_OFFSET = 50;

    /**
     * Where {@link #crossId()} starts, from the message's start.
     */
    public static final int CROSS_ID_OFFSET = 58;

    /**
     * Where {@link #crossType()} starts, from the message's start.
     */
    public static final int CROSS_TYPE_OFFSET = 78;

    /**
     * Where {@link #tradeFlags()} starts, from the message's start.
     */
    public static final int TRADE_FLAGS_OFFSET = 79;

    private final TextView crossIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public TradeCrossMessage() {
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
     * Time the message was generated.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long timestamp() {
        return Codec.getLongLE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Transaction execution timestamp as reported by the upstream system
     *
     * @return nanoseconds since the Unix epoch
     */
    public long transactionTime() {
        return Codec.getLongLE(buffer, offset + TRANSACTION_TIME_OFFSET);
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value, or null when the protocol declares none for {@link #sourceVenueRaw()}
     */
    public SourceVenue sourceVenue() {
        return SourceVenue.get(sourceVenueRaw());
    }

    /**
     * Mandatory field if Request Level = 1. Not considered for other Request Levels.
     *
     * @return the value as it was sent
     */
    public int sourceVenueRaw() {
        return Codec.getShortLE(buffer, offset + SOURCE_VENUE_OFFSET) & 0xFFFF;
    }

    /**
     * Total executed quantity.
     *
     * @return the raw integer, the value times ten to the power of EXECUTED_SIZE_DECIMALS
     */
    public long executedSize() {
        return Codec.getLongLE(buffer, offset + EXECUTED_SIZE_OFFSET);
    }

    /**
     * GTP Instrument identifier if Request Level is 0. Blank if not.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long instrument() {
        return Codec.getLongLE(buffer, offset + INSTRUMENT_OFFSET);
    }

    /**
     * Limit price of the order
     *
     * @return the raw integer, the value times ten to the power of PRICE_PRICE_DECIMALS
     */
    public long pricePrice() {
        return Codec.getSignMagnitudeLE(buffer, offset + PRICE_PRICE_OFFSET, 8);
    }

    /**
     * Unique identifier of the trade.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long tradeId() {
        return Codec.getLongLE(buffer, offset + TRADE_ID_OFFSET);
    }

    /**
     * The unique ID of the BTF Order.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView crossId() {
        return crossIdView.wrap(buffer, offset + CROSS_ID_OFFSET);
    }

    /**
     * The type of the BTF Order:
     *
     * @return the value, or null when the protocol declares none for {@link #crossTypeRaw()}
     */
    public CrossType crossType() {
        return CrossType.get(crossTypeRaw());
    }

    /**
     * The type of the BTF Order:
     *
     * @return the value as it was sent
     */
    public short crossTypeRaw() {
        return (short) (buffer.getByte(offset + CROSS_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Trade Flags
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte tradeFlags() {
        return buffer.getByte(offset + TRADE_FLAGS_OFFSET);
    }

    /**
     * Trade Cancellation
     *
     * @return bit 0 of {@link #tradeFlags()}
     */
    public boolean tradeFlagsTradeCancellation() {
        return (tradeFlags() & 1L) != 0L;
    }

    /**
     * Unused
     *
     * @return bits 1 through 7 of {@link #tradeFlags()}
     */
    public int tradeFlagsUnused() {
        return (int) ((tradeFlags() >>> 1) & 0x7FL);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timestamp=").append(timestamp());
        builder.append(", transactionTime=").append(transactionTime());
        SourceVenue sourceVenue = sourceVenue();
        if (sourceVenue == null) {
            builder.append(", sourceVenue=").append(sourceVenueRaw());
        }
        else {
            builder.append(", sourceVenue=").append(sourceVenue.name());
        }
        builder.append(", executedSize=").append(Long.toUnsignedString(executedSize()));
        builder.append(", instrument=").append(Long.toUnsignedString(instrument()));
        builder.append(", pricePrice=").append(pricePrice());
        builder.append(", tradeId=").append(Long.toUnsignedString(tradeId()));
        builder.append(", crossId=").append(crossId());
        CrossType crossType = crossType();
        if (crossType == null) {
            builder.append(", crossType=").append(crossTypeRaw());
        }
        else {
            builder.append(", crossType=").append(crossType.name());
        }
        builder.append(", tradeFlags=").append(tradeFlags());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
