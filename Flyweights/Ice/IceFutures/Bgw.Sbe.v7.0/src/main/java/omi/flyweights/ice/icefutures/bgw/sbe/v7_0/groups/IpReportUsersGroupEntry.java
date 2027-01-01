package omi.flyweights.ice.icefutures.bgw.sbe.v7_0.groups;

import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.enums.Success;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Codec;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.Flyweight;
import omi.flyweights.ice.icefutures.bgw.sbe.v7_0.types.TextView;
import org.agrona.DirectBuffer;

/**
 * One entry of Ip Report Users Group.
 *
 * <p>
 * noUsers
 * </p>
 *
 * <p>A flyweight its list rewraps for each entry, so one returned is valid until the list returns another, and only
 * while the bytes are unchanged.</p>
 */
public final class IpReportUsersGroupEntry extends Flyweight {

    /**
     * The fixed length of one entry in bytes.
     */
    public static final int BYTE_LENGTH = 88;

    /**
     * Where {@link #userId()} starts, from the entry's start.
     */
    public static final int USER_ID_OFFSET = 0;

    /**
     * Where {@link #success()} starts, from the entry's start.
     */
    public static final int SUCCESS_OFFSET = 20;

    /**
     * Where {@link #ipAddress()} starts, from the entry's start.
     */
    public static final int IP_ADDRESS_OFFSET = 21;

    /**
     * Where {@link #port()} starts, from the entry's start.
     */
    public static final int PORT_OFFSET = 36;

    /**
     * Where {@link #ipSessionToken()} starts, from the entry's start.
     */
    public static final int IP_SESSION_TOKEN_OFFSET = 38;

    private final TextView userIdView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView ipAddressView = new TextView(15, (byte) '\u0000', false, true);

    private final TextView ipSessionTokenView = new TextView(50, (byte) '\u0000', false, true);

    /**
     * Creates an entry wrapping nothing; its list wraps it.
     */
    public IpReportUsersGroupEntry() {
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Points the entry at the bytes its list holds, before the list steps it from entry to entry.
     *
     * @param buffer the bytes holding the entries
     */
    void attach(DirectBuffer buffer) {
        if (this.buffer != buffer) {
            this.buffer = buffer;
        }
    }

    /**
     * Points the entry at the next one its list walks, in the bytes {@link #attach} gave it, without the checks of
     * {@link #wrap(DirectBuffer, int, int)}: the list checked that every entry lies inside the bytes when it was wrapped.
     *
     * @param offset where the entry starts
     */
    void step(int offset) {
        this.offset = offset;
        this.end = offset + BYTE_LENGTH;
    }

    /**
     * userID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView userId() {
        return userIdView.wrap(buffer, offset + USER_ID_OFFSET);
    }

    /**
     * success
     *
     * @return the value, or null when the protocol declares none for {@link #successRaw()}
     */
    public Success success() {
        return Success.get(successRaw());
    }

    /**
     * success
     *
     * @return the value as it was sent
     */
    public short successRaw() {
        return (short) (buffer.getByte(offset + SUCCESS_OFFSET) & 0xFF);
    }

    /**
     * ipAddress
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipAddress() {
        return ipAddressView.wrap(buffer, offset + IP_ADDRESS_OFFSET);
    }

    /**
     * port
     *
     * @return the value
     */
    public short port() {
        return Codec.getShortLE(buffer, offset + PORT_OFFSET);
    }

    /**
     * ipSessionToken
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView ipSessionToken() {
        return ipSessionTokenView.wrap(buffer, offset + IP_SESSION_TOKEN_OFFSET);
    }

    /**
     * Appends the entry's fields, allocating nothing beyond what the builder grows by.
     *
     * @param builder where the fields are appended
     * @return the builder
     */
    public StringBuilder dump(StringBuilder builder) {
        builder.append('{');
        builder.append("userId=").append(userId());
        Success success = success();
        if (success == null) {
            builder.append(", success=").append(successRaw());
        }
        else {
            builder.append(", success=").append(success.name());
        }
        builder.append(", ipAddress=").append(ipAddress());
        builder.append(", port=").append(port());
        builder.append(", ipSessionToken=").append(ipSessionToken());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
