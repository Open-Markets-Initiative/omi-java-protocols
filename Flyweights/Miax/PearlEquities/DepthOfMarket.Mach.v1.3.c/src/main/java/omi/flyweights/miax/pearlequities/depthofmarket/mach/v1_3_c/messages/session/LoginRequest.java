package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.messages.session;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.groups.RequestedMatchingEngineEntry;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.groups.RequestedMatchingEngineList;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Codec;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Message;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.TextView;

/**
 * Represents the LoginRequest message from the DepthOfMarket protocol.
 *
 * <p>
 * The ESesM client must send a Login request packet immediately upon establishing a new TCP/IP socket connection to the server
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Request";

    /**
     * The least length of the message in bytes, with no Requested Matching Engine entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 27;

    /**
     * Where {@link #esesmVersion()} starts, from the message's start.
     */
    public static final int ESESM_VERSION_OFFSET = 0;

    /**
     * Where {@link #username()} starts, from the message's start.
     */
    public static final int USERNAME_OFFSET = 5;

    /**
     * Where {@link #computerId()} starts, from the message's start.
     */
    public static final int COMPUTER_ID_OFFSET = 10;

    /**
     * Where {@link #applicationProtocol()} starts, from the message's start.
     */
    public static final int APPLICATION_PROTOCOL_OFFSET = 18;

    /**
     * Where {@link #numberOfMatchingEngines()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MATCHING_ENGINES_OFFSET = 26;

    /**
     * Where {@link #requestedMatchingEngine()} starts, from the message's start.
     */
    public static final int REQUESTED_MATCHING_ENGINE_OFFSET = 27;

    private final TextView esesmVersionView = new TextView(5, (byte) ' ', false, true);

    private final TextView usernameView = new TextView(5, (byte) ' ', false, true);

    private final TextView computerIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView applicationProtocolView = new TextView(8, (byte) ' ', false, true);

    private final RequestedMatchingEngineList requestedMatchingEngineList = new RequestedMatchingEngineList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Requested Matching Engine entries as {@link #numberOfMatchingEngines()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = REQUESTED_MATCHING_ENGINE_OFFSET + (long) numberOfMatchingEngines() * RequestedMatchingEngineEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Protocol version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView esesmVersion() {
        return esesmVersionView.wrap(buffer, offset + ESESM_VERSION_OFFSET);
    }

    /**
     * Protocol version
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long esesmVersionRaw() {
        return Codec.getUnsigned5BE(buffer, offset + ESESM_VERSION_OFFSET);
    }

    /**
     * issued by MIAX during initial setup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView username() {
        return usernameView.wrap(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * issued by MIAX during initial setup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long usernameRaw() {
        return Codec.getUnsigned5BE(buffer, offset + USERNAME_OFFSET);
    }

    /**
     * ID issued by MIAX during initial setup
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView computerId() {
        return computerIdView.wrap(buffer, offset + COMPUTER_ID_OFFSET);
    }

    /**
     * ID issued by MIAX during initial setup
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long computerIdRaw() {
        return Codec.getLongBE(buffer, offset + COMPUTER_ID_OFFSET);
    }

    /**
     * Miax Application Protocol
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationProtocol() {
        return applicationProtocolView.wrap(buffer, offset + APPLICATION_PROTOCOL_OFFSET);
    }

    /**
     * Miax Application Protocol
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long applicationProtocolRaw() {
        return Codec.getLongBE(buffer, offset + APPLICATION_PROTOCOL_OFFSET);
    }

    /**
     * Count of all Matching Engines for the exchange
     *
     * @return the value
     */
    public short numberOfMatchingEngines() {
        return (short) (buffer.getByte(offset + NUMBER_OF_MATCHING_ENGINES_OFFSET) & 0xFF);
    }

    /**
     * The trading session and sequence number the client asks of one matching engine, repeated once for each the login request counts
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMatchingEngines()} counts
     */
    public RequestedMatchingEngineList requestedMatchingEngine() {
        return requestedMatchingEngineList.wrap(buffer, offset + REQUESTED_MATCHING_ENGINE_OFFSET, (int) numberOfMatchingEngines());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("esesmVersion=").append(esesmVersion());
        builder.append(", username=").append(username());
        builder.append(", computerId=").append(computerId());
        builder.append(", applicationProtocol=").append(applicationProtocol());
        builder.append(", numberOfMatchingEngines=").append(numberOfMatchingEngines());
        builder.append(", requestedMatchingEngine=[");
        RequestedMatchingEngineList entries = requestedMatchingEngine();
        for (int index = 0; index < entries.count(); index++) {
            if (index > 0) {
                builder.append(", ");
            }
            entries.get(index).dump(builder);
        }
        builder.append(']');
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
