package omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.messages.application;

import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.enums.ArmSettingsUpdateStatus;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Codec;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Flyweight;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.Message;
import omi.flyweights.miax.emeraldoptions.expressinterface.mei.v2_1_b.types.TextView;

/**
 * Represents the Arm2UnderlyingLevelProtectionSettingsUpdateResponse message from the ExpressInterface protocol.
 *
 * <p>
 * Emerald uses this format to respond to the firm with a status of their ARM2 Underlying level protection Settings Update Request.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class Arm2UnderlyingLevelProtectionSettingsUpdateResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Arm 2 Underlying Level Protection Settings Update Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 20;

    /**
     * Where {@link #clientMessageId()} starts, from the message's start.
     */
    public static final int CLIENT_MESSAGE_ID_OFFSET = 0;

    /**
     * Where {@link #mpid()} starts, from the message's start.
     */
    public static final int MPID_OFFSET = 4;

    /**
     * Where {@link #underlyingSymbol()} starts, from the message's start.
     */
    public static final int UNDERLYING_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #armSettingsUpdateStatus()} starts, from the message's start.
     */
    public static final int ARM_SETTINGS_UPDATE_STATUS_OFFSET = 19;

    private final TextView mpidView = new TextView(4, (byte) ' ', false, true);

    private final TextView underlyingSymbolView = new TextView(11, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public Arm2UnderlyingLevelProtectionSettingsUpdateResponse() {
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
     * ARM Settings Update Status
     *
     * @return the value, or null when the protocol declares none for {@link #armSettingsUpdateStatusRaw()}
     */
    public ArmSettingsUpdateStatus armSettingsUpdateStatus() {
        return ArmSettingsUpdateStatus.get(armSettingsUpdateStatusRaw());
    }

    /**
     * ARM Settings Update Status
     *
     * @return the value as it was sent
     */
    public char armSettingsUpdateStatusRaw() {
        return (char) (buffer.getByte(offset + ARM_SETTINGS_UPDATE_STATUS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clientMessageId=").append(clientMessageId());
        builder.append(", mpid=").append(mpid());
        builder.append(", underlyingSymbol=").append(underlyingSymbol());
        ArmSettingsUpdateStatus armSettingsUpdateStatus = armSettingsUpdateStatus();
        if (armSettingsUpdateStatus == null) {
            builder.append(", armSettingsUpdateStatus=").append(armSettingsUpdateStatusRaw());
        }
        else {
            builder.append(", armSettingsUpdateStatus=").append(armSettingsUpdateStatus.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
