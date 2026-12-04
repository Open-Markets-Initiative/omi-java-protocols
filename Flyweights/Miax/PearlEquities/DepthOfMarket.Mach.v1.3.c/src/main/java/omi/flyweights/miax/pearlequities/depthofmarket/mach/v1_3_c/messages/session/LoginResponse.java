package omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.messages.session;

import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.groups.LoginMatchingEngineEntry;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.groups.LoginMatchingEngineList;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Flyweight;
import omi.flyweights.miax.pearlequities.depthofmarket.mach.v1_3_c.types.Message;

/**
 * Represents the LoginResponse message from the DepthOfMarket protocol.
 *
 * <p>
 * The ESesM server sends a Login response packet in response to a Login request packet from the client
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LoginResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Login Response";

    /**
     * The least length of the message in bytes, with no Login Matching Engine entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 1;

    /**
     * Where {@link #numberOfMatchingEngines()} starts, from the message's start.
     */
    public static final int NUMBER_OF_MATCHING_ENGINES_OFFSET = 0;

    /**
     * Where {@link #loginMatchingEngine()} starts, from the message's start.
     */
    public static final int LOGIN_MATCHING_ENGINE_OFFSET = 1;

    private final LoginMatchingEngineList loginMatchingEngineList = new LoginMatchingEngineList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LoginResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Login Matching Engine entries as {@link #numberOfMatchingEngines()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = LOGIN_MATCHING_ENGINE_OFFSET + (long) numberOfMatchingEngines() * LoginMatchingEngineEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * The login status, trading session and highest sequence number of one matching engine, repeated once for each the login response counts
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #numberOfMatchingEngines()} counts
     */
    public LoginMatchingEngineList loginMatchingEngine() {
        return loginMatchingEngineList.wrap(buffer, offset + LOGIN_MATCHING_ENGINE_OFFSET, (int) numberOfMatchingEngines());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("numberOfMatchingEngines=").append(numberOfMatchingEngines());
        builder.append(", loginMatchingEngine=[");
        LoginMatchingEngineList entries = loginMatchingEngine();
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
