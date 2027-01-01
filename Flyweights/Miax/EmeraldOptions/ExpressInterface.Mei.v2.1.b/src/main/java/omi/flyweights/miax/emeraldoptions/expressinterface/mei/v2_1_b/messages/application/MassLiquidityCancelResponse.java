package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.ComplexMassLiquidityCancelStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.SimpleMassLiquidityCancelStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.TextView;

/**
 * Represents the MassLiquidityCancelResponse message from the ExpressInterface protocol.
 *
 * <p>
 * This message format will be used to inform the firm about the status of their previous Mass Liquidity Cancel Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MassLiquidityCancelResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Mass Liquidity Cancel Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 10;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #simpleMassLiquidityCancelStatus()} starts, from the message's start.
     */
    public static final int SIMPLE_MASS_LIQUIDITY_CANCEL_STATUS_OFFSET = 8;

    /**
     * Where {@link #complexMassLiquidityCancelStatus()} starts, from the message's start.
     */
    public static final int COMPLEX_MASS_LIQUIDITY_CANCEL_STATUS_OFFSET = 9;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MassLiquidityCancelResponse() {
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
     * Emerald assigned ID of the Market Maker
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView mpid() {
        return mpidView.wrap(buffer, offset + MPID_OFFSET);
    }

    /**
     * Emerald assigned ID of the Market Maker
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
     * Simple Mass Liquidity Cancel Status
     *
     * @return the value, or null when the protocol declares none for {@link #simpleMassLiquidityCancelStatusRaw()}
     */
    public SimpleMassLiquidityCancelStatus simpleMassLiquidityCancelStatus() {
        return SimpleMassLiquidityCancelStatus.get(simpleMassLiquidityCancelStatusRaw());
    }

    /**
     * Simple Mass Liquidity Cancel Status
     *
     * @return the value as it was sent
     */
    public char simpleMassLiquidityCancelStatusRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_MASS_LIQUIDITY_CANCEL_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Complex Mass Liquidity Cancel Status
     *
     * @return the value, or null when the protocol declares none for {@link #complexMassLiquidityCancelStatusRaw()}
     */
    public ComplexMassLiquidityCancelStatus complexMassLiquidityCancelStatus() {
        return ComplexMassLiquidityCancelStatus.get(complexMassLiquidityCancelStatusRaw());
    }

    /**
     * Complex Mass Liquidity Cancel Status
     *
     * @return the value as it was sent
     */
    public char complexMassLiquidityCancelStatusRaw() {
        return (char) (buffer.getByte(offset + COMPLEX_MASS_LIQUIDITY_CANCEL_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        SimpleMassLiquidityCancelStatus simpleMassLiquidityCancelStatus = simpleMassLiquidityCancelStatus();
        if (simpleMassLiquidityCancelStatus == null) {
            builder.append(", simpleMassLiquidityCancelStatus=").append(simpleMassLiquidityCancelStatusRaw());
        }
        else {
            builder.append(", simpleMassLiquidityCancelStatus=").append(simpleMassLiquidityCancelStatus.name());
        }
        ComplexMassLiquidityCancelStatus complexMassLiquidityCancelStatus = complexMassLiquidityCancelStatus();
        if (complexMassLiquidityCancelStatus == null) {
            builder.append(", complexMassLiquidityCancelStatus=").append(complexMassLiquidityCancelStatusRaw());
        }
        else {
            builder.append(", complexMassLiquidityCancelStatus=").append(complexMassLiquidityCancelStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
