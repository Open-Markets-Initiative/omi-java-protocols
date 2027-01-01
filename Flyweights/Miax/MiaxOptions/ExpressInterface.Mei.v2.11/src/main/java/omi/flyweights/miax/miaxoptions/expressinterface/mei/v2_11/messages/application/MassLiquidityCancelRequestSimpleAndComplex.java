package omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.messages.application;

import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.enums.ComplexMassCancel;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.enums.SimpleMassCancel;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.Codec;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.Flyweight;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.Message;
import omi.flyweights.miax.miaxoptions.expressinterface.mei.v2_11.types.TextView;

/**
 * Represents the MassLiquidityCancelRequestSimpleAndComplex message from the ExpressInterface protocol.
 *
 * <p>
 * Firms can use this message format to request the cancelation of all simple quotes and simple/complex eQuotes for an MPID, or all simple quotes and simple/complex eQuotes for an MPID for all series and/or strategies for an underlying
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassLiquidityCancelRequestSimpleAndComplex extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Liquidity Cancel Request Simple And Complex";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 37;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #clientSendTime()} starts, from the message's start.
     */
    public static final int CLIENT_SEND_TIME_OFFSET = 8;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 16;

    /**
     * Where {@link #simpleMassCancel()} starts, from the message's start.
     */
    public static final int SIMPLE_MASS_CANCEL_OFFSET = 27;

    /**
     * Where {@link #complexMassCancel()} starts, from the message's start.
     */
    public static final int COMPLEX_MASS_CANCEL_OFFSET = 28;

    /**
     * Where {@link #slapCodes()} starts, from the message's start.
     */
    public static final int SLAP_CODES_OFFSET = 29;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassLiquidityCancelRequestSimpleAndComplex() {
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
     * Unique message ID assigned by the firm
     *
     * @return the value
     */
    public long clientMessageId() {
        return Codec.getIntLE(buffer, offset + CLIENT_MESSAGE_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * MIAX assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * MIAX assigned ID of the Market Maker
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long mpidRaw() {
        return (Codec.getIntBE(buffer, offset + MPID_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * Firm’s send time for the Quotes. Nanoseconds since Epoch.
     *
     * @return nanoseconds since the Unix epoch
     */
    public long clientSendTime() {
        return Codec.getLongLE(buffer, offset + CLIENT_SEND_TIME_OFFSET);
    }

    /**
     * Stock Symbol for the option.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlyingSymbol() {
        return underlyingSymbolView.wrap(buffer, offset + UNDERLYING_SYMBOL_OFFSET);
    }

    /**
     * Request to Mass Cancel all Simple liquidities.
     *
     * @return the value, or null when the protocol declares none for {@link #simpleMassCancelRaw()}
     */
    public SimpleMassCancel simpleMassCancel() {
        return SimpleMassCancel.get(simpleMassCancelRaw());
    }

    /**
     * Request to Mass Cancel all Simple liquidities.
     *
     * @return the value as it was sent
     */
    public char simpleMassCancelRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_MASS_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * Request to mass cancel all complex liquidities.
     *
     * @return the value, or null when the protocol declares none for {@link #complexMassCancelRaw()}
     */
    public ComplexMassCancel complexMassCancel() {
        return ComplexMassCancel.get(complexMassCancelRaw());
    }

    /**
     * Request to mass cancel all complex liquidities.
     *
     * @return the value as it was sent
     */
    public char complexMassCancelRaw() {
        return (char) (buffer.getByte(offset + COMPLEX_MASS_CANCEL_OFFSET) & 0xFF);
    }

    /**
     * SLAP codes. Bit 0 is the least significant bit.
     *
     * @return the whole container; prefer the named bit accessors
     */
    public byte slapCodes() {
        return buffer.getByte(offset + SLAP_CODES_OFFSET);
    }

    /**
     * Bit 0: SLAP Code 1
     *
     * @return bit 0 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode1() {
        return (slapCodes() & 1L) != 0L;
    }

    /**
     * Bit 1: SLAP Code 2
     *
     * @return bit 1 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode2() {
        return ((slapCodes() >>> 1) & 1L) != 0L;
    }

    /**
     * Bit 2: SLAP Code 3
     *
     * @return bit 2 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode3() {
        return ((slapCodes() >>> 2) & 1L) != 0L;
    }

    /**
     * Bit 3: SLAP Code 4
     *
     * @return bit 3 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode4() {
        return ((slapCodes() >>> 3) & 1L) != 0L;
    }

    /**
     * Bit 4: SLAP Code 5
     *
     * @return bit 4 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode5() {
        return ((slapCodes() >>> 4) & 1L) != 0L;
    }

    /**
     * Bit 5: SLAP Code 6
     *
     * @return bit 5 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode6() {
        return ((slapCodes() >>> 5) & 1L) != 0L;
    }

    /**
     * Bit 6: SLAP Code 7
     *
     * @return bit 6 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode7() {
        return ((slapCodes() >>> 6) & 1L) != 0L;
    }

    /**
     * Bit 7: SLAP Code 8
     *
     * @return bit 7 of {@link #slapCodes()}
     */
    public boolean slapCodesSlapCode8() {
        return ((slapCodes() >>> 7) & 1L) != 0L;
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", clientSendTime=").append(clientSendTime());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        SimpleMassCancel simpleMassCancel = simpleMassCancel();
        if (simpleMassCancel == null) {
            builder.append(", simpleMassCancel=").append(simpleMassCancelRaw());
        }
        else {
            builder.append(", simpleMassCancel=").append(simpleMassCancel.name());
        }
        ComplexMassCancel complexMassCancel = complexMassCancel();
        if (complexMassCancel == null) {
            builder.append(", complexMassCancel=").append(complexMassCancelRaw());
        }
        else {
            builder.append(", complexMassCancel=").append(complexMassCancel.name());
        }
        builder.append(", slapCodes=").append(slapCodes());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
