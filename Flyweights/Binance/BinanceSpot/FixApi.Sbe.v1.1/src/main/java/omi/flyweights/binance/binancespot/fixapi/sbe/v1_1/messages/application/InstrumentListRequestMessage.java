package omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.messages.application;

import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.enums.InstrumentListRequestType;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.DecodeException;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Flyweight;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.Message;
import omi.flyweights.binance.binancespot.fixapi.sbe.v1_1.types.TextView;

/**
 * Represents the InstrumentListRequestMessage message from the FixApi protocol.
 *
 * <p>
 * InstrumentListRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InstrumentListRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Instrument List Request Message";

    /**
     * The least length of the message in bytes, with no entries in its groups.
     */
    public static final int MINIMUM_BYTE_LENGTH = 3;

    /**
     * Where {@link #instrumentListRequestType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_LIST_REQUEST_TYPE_OFFSET = 0;

    /**
     * Where {@link #instrumentReqIdInstrumentReqIdLength()} starts, from the message's start.
     */
    public static final int INSTRUMENT_REQ_ID_INSTRUMENT_REQ_ID_LENGTH_OFFSET = 1;

    /**
     * Where {@link #instrumentReqIdData()} starts, from the message's start.
     */
    public static final int INSTRUMENT_REQ_ID_DATA_OFFSET = 2;

    private final TextView instrumentReqIdDataView = new TextView(0, (byte) ' ', false, false);

    private final TextView symbolDataView = new TextView(0, (byte) ' ', false, false);

    private int instrumentReqIdDataStart;

    private int instrumentReqIdDataEnd;

    private int symbolDataStart;

    private int symbolDataEnd;

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InstrumentListRequestMessage() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its members always on the wire and the entries of each of its groups, each group found
     * where the one before it ends. Wrapping the message finds them, so its getters read each where it lies.
     *
     * @return its length in bytes; one past the bytes it was given when it does not fit them
     * @throws DecodeException when a group counts its entries below zero or states them narrower than this library reads,
     *     or a field states a width below zero
     */
    @Override
    public int byteLength() {
        long at;
        long count;
        long stride;

        at = INSTRUMENT_REQ_ID_DATA_OFFSET;
        if (end - offset < at) {
            return (int) at;
        }
        count = instrumentReqIdInstrumentReqIdLength();
        if (count < 0) {
            throw new DecodeException("Instrument List Request Message states a Instrument Req Id Data of " + count + " bytes");
        }
        instrumentReqIdDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        instrumentReqIdDataEnd = (int) at;

        at = instrumentReqIdDataEnd + 1;
        if (end - offset < at) {
            return (int) at;
        }
        count = symbolSymbolLength();
        if (count < 0) {
            throw new DecodeException("Instrument List Request Message states a Symbol Data of " + count + " bytes");
        }
        symbolDataStart = (int) at;
        at += count;
        if (at > Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        symbolDataEnd = (int) at;

        return (int) at;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * InstrumentListRequestType
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentListRequestTypeRaw()}
     */
    public InstrumentListRequestType instrumentListRequestType() {
        return InstrumentListRequestType.get(instrumentListRequestTypeRaw());
    }

    /**
     * InstrumentListRequestType
     *
     * @return the value as it was sent
     */
    public short instrumentListRequestTypeRaw() {
        return (short) (buffer.getByte(offset + INSTRUMENT_LIST_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Instrument Req Id Length
     *
     * @return the value
     */
    public short instrumentReqIdInstrumentReqIdLength() {
        return (short) (buffer.getByte(offset + INSTRUMENT_REQ_ID_INSTRUMENT_REQ_ID_LENGTH_OFFSET) & 0xFF);
    }

    /**
     * Instrument Req Id Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView instrumentReqIdData() {
        return instrumentReqIdDataView.wrap(buffer, offset + INSTRUMENT_REQ_ID_DATA_OFFSET, instrumentReqIdDataEnd - instrumentReqIdDataStart);
    }

    /**
     * Symbol Length
     *
     * @return the value
     */
    public short symbolSymbolLength() {
        return (short) (buffer.getByte(offset + offsetOfSymbolSymbolLength()) & 0xFF);
    }

    private int offsetOfSymbolSymbolLength() {
        return instrumentReqIdDataEnd;
    }

    /**
     * Symbol Data
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, as wide as the message states
     */
    public TextView symbolData() {
        return symbolDataView.wrap(buffer, offset + offsetOfSymbolData(), symbolDataEnd - symbolDataStart);
    }

    private int offsetOfSymbolData() {
        return instrumentReqIdDataEnd + 1;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        InstrumentListRequestType instrumentListRequestType = instrumentListRequestType();
        if (instrumentListRequestType == null) {
            builder.append("instrumentListRequestType=").append(instrumentListRequestTypeRaw());
        }
        else {
            builder.append("instrumentListRequestType=").append(instrumentListRequestType.name());
        }
        builder.append(", instrumentReqIdInstrumentReqIdLength=").append(instrumentReqIdInstrumentReqIdLength());
        builder.append(", instrumentReqIdData=").append(instrumentReqIdData());
        builder.append(", symbolSymbolLength=").append(symbolSymbolLength());
        builder.append(", symbolData=").append(symbolData());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
