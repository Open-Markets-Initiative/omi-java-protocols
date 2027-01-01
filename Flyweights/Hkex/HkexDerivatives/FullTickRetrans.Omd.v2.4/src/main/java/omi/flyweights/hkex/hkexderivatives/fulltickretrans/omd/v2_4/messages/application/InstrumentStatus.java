package omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.messages.application;

import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.InstrumentStatusCode;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.enums.SuspensionIndicator;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Codec;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Flyweight;
import omi.flyweights.hkex.hkexderivatives.fulltickretrans.omd.v2_4.types.Message;

/**
 * Represents the InstrumentStatus message from the FullTickRetrans protocol.
 *
 * <p>
 * Generated whenever there is a change to suspension indicator or instrument status.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentStatus extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Status";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 8;

    /**
     * Where {@link #orderbookId()} starts, from the message's start.
     */
    public static final int ORDERBOOK_ID_OFFSET = 0;

    /**
     * Where {@link #suspensionIndicator()} starts, from the message's start.
     */
    public static final int SUSPENSION_INDICATOR_OFFSET = 4;

    /**
     * Where {@link #instrumentStatusCode()} starts, from the message's start.
     */
    public static final int INSTRUMENT_STATUS_CODE_OFFSET = 5;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentStatus() {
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
     * Uniquely identifies an instrument available for trading
     *
     * @return the value
     */
    public long orderbookId() {
        return Codec.getIntLE(buffer, offset + ORDERBOOK_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Indicates if the instrument is suspended or not
     *
     * @return the value, or null when the protocol declares none for {@link #suspensionIndicatorRaw()}
     */
    public SuspensionIndicator suspensionIndicator() {
        return SuspensionIndicator.get(suspensionIndicatorRaw());
    }

    /**
     * Indicates if the instrument is suspended or not
     *
     * @return the value as it was sent
     */
    public short suspensionIndicatorRaw() {
        return (short) (buffer.getByte(offset + SUSPENSION_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * The actual status of the instrument at start of the day
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentStatusCodeRaw()}
     */
    public InstrumentStatusCode instrumentStatusCode() {
        return InstrumentStatusCode.get(instrumentStatusCodeRaw());
    }

    /**
     * The actual status of the instrument at start of the day
     *
     * @return the value as it was sent
     */
    public short instrumentStatusCodeRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_STATUS_CODE_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("orderbookId=").append(orderbookId());
        SuspensionIndicator suspensionIndicator = suspensionIndicator();
        if (suspensionIndicator == null) {
            builder.append(", suspensionIndicator=").append(suspensionIndicatorRaw());
        }
        else {
            builder.append(", suspensionIndicator=").append(suspensionIndicator.name());
        }
        InstrumentStatusCode instrumentStatusCode = instrumentStatusCode();
        if (instrumentStatusCode == null) {
            builder.append(", instrumentStatusCode=").append(instrumentStatusCodeRaw());
        }
        else {
            builder.append(", instrumentStatusCode=").append(instrumentStatusCode.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
