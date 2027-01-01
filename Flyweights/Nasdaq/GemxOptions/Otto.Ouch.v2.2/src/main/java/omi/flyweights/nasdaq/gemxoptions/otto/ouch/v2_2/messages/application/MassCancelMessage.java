package omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.messages.application;

import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums.InstrumentType;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.enums.Scope;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.types.Codec;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.types.Flyweight;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.types.Message;
import omi.flyweights.nasdaq.gemxoptions.otto.ouch.v2_2.types.TextView;

/**
 * Represents the MassCancelMessage message from the Otto protocol.
 *
 * <p>
 * This message is used to mass-delete multiple open orders based on the specified Scope. - If message contains invalid fields request is rejected.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassCancelMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Cancel Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 41;

    /**
     * Where {@link #firmId()} starts, from the message's start.
     */
    public static final int FIRM_ID_OFFSET = 0;

    /**
     * Where {@link #clRequestId()} starts, from the message's start.
     */
    public static final int CL_REQUEST_ID_OFFSET = 4;

    /**
     * Where {@link #instrumentType()} starts, from the message's start.
     */
    public static final int INSTRUMENT_TYPE_OFFSET = 20;

    /**
     * Where {@link #scope()} starts, from the message's start.
     */
    public static final int SCOPE_OFFSET = 21;

    /**
     * Where {@link #productId()} starts, from the message's start.
     */
    public static final int PRODUCT_ID_OFFSET = 22;

    /**
     * Where {@link #instrumentId()} starts, from the message's start.
     */
    public static final int INSTRUMENT_ID_OFFSET = 24;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 28;

    private final TextView firmIdView = new TextView(4, (byte) ' ', false, true);

    private final TextView clRequestIdView = new TextView(16, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(13, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassCancelMessage() {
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
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView firmId() {
        return firmIdView.wrap(buffer, offset + FIRM_ID_OFFSET);
    }

    /**
     * Firm ID (e.g. ABCD, 123A)
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long firmIdRaw() {
        return (Codec.getIntBE(buffer, offset + FIRM_ID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Client's identifier of the request. It is echoed back with either Mass Cancel Response or Reject
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clRequestId() {
        return clRequestIdView.wrap(buffer, offset + CL_REQUEST_ID_OFFSET);
    }

    /**
     * Scope of the deletion request: FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0.
     *
     * @return the value, or null when the protocol declares none for {@link #instrumentTypeRaw()}
     */
    public InstrumentType instrumentType() {
        return InstrumentType.get(instrumentTypeRaw());
    }

    /**
     * Scope of the deletion request: FirmID/ProductID/InstrumentType (requires ProductID). InstrumentID must be set to 0.
     *
     * @return the value as it was sent
     */
    public char instrumentTypeRaw() {
        return (char) (buffer.getByte(offset + INSTRUMENT_TYPE_OFFSET) & 0xFF);
    }

    /**
     * specified FirmID/InstrumentID (requires InstrumentID). ProductID must be set to 0. FirmID/InstrumentType. ProductId and InstrumentId must be set to zero(0). Product (Underlying) ID, as specified by Option Directory
     *
     * @return the value, or null when the protocol declares none for {@link #scopeRaw()}
     */
    public Scope scope() {
        return Scope.get(scopeRaw());
    }

    /**
     * specified FirmID/InstrumentID (requires InstrumentID). ProductID must be set to 0. FirmID/InstrumentType. ProductId and InstrumentId must be set to zero(0). Product (Underlying) ID, as specified by Option Directory
     *
     * @return the value as it was sent
     */
    public char scopeRaw() {
        return (char) (buffer.getByte(offset + SCOPE_OFFSET) & 0xFF);
    }

    /**
     * notifications. Must be populated if Scope=P and UnderlyingSymbol not populated.
     *
     * @return the value
     */
    public int productId() {
        return Codec.getShortBE(buffer, offset + PRODUCT_ID_OFFSET) & 0xFFFF;
    }

    /**
     * Instrument ID, as specified by Option Directory notifications
     *
     * @return the value
     */
    public long instrumentId() {
        return Codec.getIntBE(buffer, offset + INSTRUMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * option symbol. Must be populated if Scope = P and ProductID not populated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("firmId=").append(firmId());
        builder.append(", clRequestId=").append(clRequestId());
        InstrumentType instrumentType = instrumentType();
        if (instrumentType == null) {
            builder.append(", instrumentType=").append(instrumentTypeRaw());
        }
        else {
            builder.append(", instrumentType=").append(instrumentType.name());
        }
        Scope scope = scope();
        if (scope == null) {
            builder.append(", scope=").append(scopeRaw());
        }
        else {
            builder.append(", scope=").append(scope.name());
        }
        builder.append(", productId=").append(productId());
        builder.append(", instrumentId=").append(instrumentId());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
