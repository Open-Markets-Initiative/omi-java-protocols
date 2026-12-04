package omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.messages.application;

import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.enums.InstrumentType;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Codec;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Flyweight;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.Message;
import omi.flyweights.currenex.currenexforex.orderservice.cbp.v26.types.TextView;

/**
 * Represents the InstrumentInfo message from the OrderService protocol.
 *
 * <p>
 * Definition of a currency or metal instrument
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentInfo extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument Info";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 35;

    /**
     * Where {@link #sessionId()} starts, from the message's start.
     */
    public static final int SESSION_ID_OFFSET = 0;

    /**
     * Where {@link #instrumentIndex()} starts, from the message's start.
     */
    public static final int INSTRUMENT_INDEX_OFFSET = 4;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 6;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 7;

    /**
     * Where {@link #settlementDate()} starts, from the message's start.
     */
    public static final int SETTLEMENT_DATE_OFFSET = 27;

    private final TextView instrumentIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentInfo() {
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
     * Unique session ID assigned by server
     *
     * @return the value
     */
    public int sessionId() {
        return Codec.getIntBE(buffer, offset + SESSION_ID_OFFSET);
    }

    /**
     * Numeric instrument identifier
     *
     * @return the value
     */
    public short instrumentIndex() {
        return Codec.getShortBE(buffer, offset + INSTRUMENT_INDEX_OFFSET);
    }

    /**
     * Instrument Type
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Instrument Type
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument code string
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView instrumentId() {
        return instrumentIdView.wrap(buffer, offset + INSTRUMENT_ID_OFFSET);
    }

    /**
     * Epoch ms settlement date
     *
     * @return the value
     */
    public long settlementDate() {
        return Codec.getLongBE(buffer, offset + SETTLEMENT_DATE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("sessionId=").append(sessionId());
        builder.append(", instrumentIndex=").append(instrumentIndex());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", settlementDate=").append(settlementDate());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
