package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums.ComplexLiquidityProtectionResetStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.enums.SimpleLiquidityProtectionResetStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_2_d.types.TextView;

/**
 * Represents the LiquidityProtectionResetResponse message from the ExpressInterface protocol.
 *
 * <p>
 * Response to the Liquidity Protection Reset Request
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LiquidityProtectionResetResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Liquidity Protection Reset Response";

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
     * Where {@link #simpleLiquidityProtectionResetStatus()} starts, from the message's start.
     */
    public static final int SIMPLE_LIQUIDITY_PROTECTION_RESET_STATUS_OFFSET = 8;

    /**
     * Where {@link #complexLiquidityProtectionResetStatus()} starts, from the message's start.
     */
    public static final int COMPLEX_LIQUIDITY_PROTECTION_RESET_STATUS_OFFSET = 9;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LiquidityProtectionResetResponse() {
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
     * Simple Liquidity Protection Reset Status
     *
     * @return the value, or null when the protocol declares none for {@link #simpleLiquidityProtectionResetStatusRaw()}
     */
    public SimpleLiquidityProtectionResetStatus simpleLiquidityProtectionResetStatus() {
        return SimpleLiquidityProtectionResetStatus.get(simpleLiquidityProtectionResetStatusRaw());
    }

    /**
     * Simple Liquidity Protection Reset Status
     *
     * @return the value as it was sent
     */
    public char simpleLiquidityProtectionResetStatusRaw() {
        return (char) (buffer.getByte(offset + SIMPLE_LIQUIDITY_PROTECTION_RESET_STATUS_OFFSET) & 0xFF);
    }

    /**
     * Complex Liquidity Protection Reset Status
     *
     * @return the value, or null when the protocol declares none for {@link #complexLiquidityProtectionResetStatusRaw()}
     */
    public ComplexLiquidityProtectionResetStatus complexLiquidityProtectionResetStatus() {
        return ComplexLiquidityProtectionResetStatus.get(complexLiquidityProtectionResetStatusRaw());
    }

    /**
     * Complex Liquidity Protection Reset Status
     *
     * @return the value as it was sent
     */
    public char complexLiquidityProtectionResetStatusRaw() {
        return (char) (buffer.getByte(offset + COMPLEX_LIQUIDITY_PROTECTION_RESET_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        SimpleLiquidityProtectionResetStatus simpleLiquidityProtectionResetStatus = simpleLiquidityProtectionResetStatus();
        if (simpleLiquidityProtectionResetStatus == null) {
            builder.append(", simpleLiquidityProtectionResetStatus=").append(simpleLiquidityProtectionResetStatusRaw());
        }
        else {
            builder.append(", simpleLiquidityProtectionResetStatus=").append(simpleLiquidityProtectionResetStatus.name());
        }
        ComplexLiquidityProtectionResetStatus complexLiquidityProtectionResetStatus = complexLiquidityProtectionResetStatus();
        if (complexLiquidityProtectionResetStatus == null) {
            builder.append(", complexLiquidityProtectionResetStatus=").append(complexLiquidityProtectionResetStatusRaw());
        }
        else {
            builder.append(", complexLiquidityProtectionResetStatus=").append(complexLiquidityProtectionResetStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
