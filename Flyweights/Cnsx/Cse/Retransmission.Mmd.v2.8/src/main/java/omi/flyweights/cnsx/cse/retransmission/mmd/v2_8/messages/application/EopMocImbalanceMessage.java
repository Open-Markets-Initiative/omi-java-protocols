package omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.messages.application;

import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.MocAndLocOnlyImbalanceSide;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.enums.SystemEvent;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Codec;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Flyweight;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.Message;
import omi.flyweights.cnsx.cse.retransmission.mmd.v2_8.types.TextView;

/**
 * Represents the EopMocImbalanceMessage message from the Retransmission protocol.
 *
 * <p>
 * The market-on-close imbalance during an Extended Offset Period, which affects only symbols in a Closing Delayed state. Transmitted once, after the MOC closing price calculation is complete.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class EopMocImbalanceMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Eop Moc Imbalance Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 38;

    /**
     * Where {@link #timeOffset()} starts, from the message's start.
     */
    public static final int TIME_OFFSET_OFFSET = 0;

    /**
     * Where {@link #systemEvent()} starts, from the message's start.
     */
    public static final int SYSTEM_EVENT_OFFSET = 4;

    /**
     * Where {@link #symbol()} starts, from the message's start.
     */
    public static final int SYMBOL_OFFSET = 5;

    /**
     * Where {@link #mocImbalanceReferencePrice()} starts, from the message's start.
     */
    public static final int MOC_IMBALANCE_REFERENCE_PRICE_OFFSET = 17;

    /**
     * The decimal places of {@link #mocImbalanceReferencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int MOC_IMBALANCE_REFERENCE_PRICE_DECIMALS = 4;

    /**
     * Where {@link #mocAndLocOnlyImbalanceSide()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_IMBALANCE_SIDE_OFFSET = 21;

    /**
     * Where {@link #mocAndLocOnlyImbalanceVolume()} starts, from the message's start.
     */
    public static final int MOC_AND_LOC_ONLY_IMBALANCE_VOLUME_OFFSET = 22;

    /**
     * Where {@link #exchangeTimestamp()} starts, from the message's start.
     */
    public static final int EXCHANGE_TIMESTAMP_OFFSET = 30;

    private final TextView symbolView = new TextView(12, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public EopMocImbalanceMessage() {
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
     * Nanoseconds since last Timestamp-Seconds message.
     *
     * @return the value
     */
    public long timeOffset() {
        return Codec.getIntBE(buffer, offset + TIME_OFFSET_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * The state of the symbol "E" Closing Delayed.
     *
     * @return the value, or null when the protocol declares none for {@link #systemEventRaw()}
     */
    public SystemEvent systemEvent() {
        return SystemEvent.get(systemEventRaw());
    }

    /**
     * The state of the symbol "E" Closing Delayed.
     *
     * @return the value as it was sent
     */
    public char systemEventRaw() {
        return (char) (buffer.getByte(offset + SYSTEM_EVENT_OFFSET) & 0xFF);
    }

    /**
     * Symbol.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView symbol() {
        return symbolView.wrap(buffer, offset + SYMBOL_OFFSET);
    }

    /**
     * The MOC Reference Price (MRP).
     *
     * @return the raw integer, the value times ten to the power of MOC_IMBALANCE_REFERENCE_PRICE_DECIMALS
     */
    public long mocImbalanceReferencePrice() {
        return Codec.getIntBE(buffer, offset + MOC_IMBALANCE_REFERENCE_PRICE_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the value, or null when the protocol declares none for {@link #mocAndLocOnlyImbalanceSideRaw()}
     */
    public MocAndLocOnlyImbalanceSide mocAndLocOnlyImbalanceSide() {
        return MocAndLocOnlyImbalanceSide.get(mocAndLocOnlyImbalanceSideRaw());
    }

    /**
     * Marker to indicate which side has a Volume Imbalance for Market-on-Close (MOC).
     *
     * @return the value as it was sent
     */
    public char mocAndLocOnlyImbalanceSideRaw() {
        return (char) (buffer.getByte(offset + MOC_AND_LOC_ONLY_IMBALANCE_SIDE_OFFSET) & 0xFF);
    }

    /**
     * Identifies the volume of shares of the Imbalance side of MOC.
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long mocAndLocOnlyImbalanceVolume() {
        return Codec.getLongBE(buffer, offset + MOC_AND_LOC_ONLY_IMBALANCE_VOLUME_OFFSET);
    }

    /**
     * Official exchange time. Milliseconds since EPOCH (Jan 1, 0:0:0, 1970).
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long exchangeTimestamp() {
        return Codec.getLongBE(buffer, offset + EXCHANGE_TIMESTAMP_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("timeOffset=").append(timeOffset());
        SystemEvent systemEvent = systemEvent();
        if (systemEvent == null) {
            builder.append(", systemEvent=").append(systemEventRaw());
        }
        else {
            builder.append(", systemEvent=").append(systemEvent.name());
        }
        builder.append(", symbol=").append(symbol());
        builder.append(", mocImbalanceReferencePrice=").append(mocImbalanceReferencePrice());
        MocAndLocOnlyImbalanceSide mocAndLocOnlyImbalanceSide = mocAndLocOnlyImbalanceSide();
        if (mocAndLocOnlyImbalanceSide == null) {
            builder.append(", mocAndLocOnlyImbalanceSide=").append(mocAndLocOnlyImbalanceSideRaw());
        }
        else {
            builder.append(", mocAndLocOnlyImbalanceSide=").append(mocAndLocOnlyImbalanceSide.name());
        }
        builder.append(", mocAndLocOnlyImbalanceVolume=").append(Long.toUnsignedString(mocAndLocOnlyImbalanceVolume()));
        builder.append(", exchangeTimestamp=").append(Long.toUnsignedString(exchangeTimestamp()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
