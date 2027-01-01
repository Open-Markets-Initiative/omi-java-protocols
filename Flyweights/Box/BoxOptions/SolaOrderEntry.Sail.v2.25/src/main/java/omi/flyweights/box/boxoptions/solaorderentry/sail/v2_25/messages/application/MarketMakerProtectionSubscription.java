package omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.messages.application;

import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.enums.ProtectionTypeAdvancedNormal;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Codec;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Flyweight;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.Message;
import omi.flyweights.box.boxoptions.solaorderentry.sail.v2_25.types.TextView;

/**
 * Represents the MarketMakerProtectionSubscription message from the SolaOrderEntry protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class MarketMakerProtectionSubscription extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Market Maker Protection Subscription";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 3;

    /**
     * Where {@link #group()} starts, from the message's start.
     */
    public static final int GROUP_OFFSET = 0;

    /**
     * Where {@link #protectionTypeAdvancedNormal()} starts, from the message's start.
     */
    public static final int PROTECTION_TYPE_ADVANCED_NORMAL_OFFSET = 2;

    private final TextView groupView = new TextView(2, (byte) '0', true, false);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public MarketMakerProtectionSubscription() {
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
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView group() {
        return groupView.wrap(buffer, offset + GROUP_OFFSET);
    }

    /**
     * Group Identification within the system. A Group is composed of instruments and is usually associated with a specific underlying.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long groupRaw() {
        return (Codec.getShortBE(buffer, offset + GROUP_OFFSET) & 0xFFFFL);
    }

    /**
     * Type of protection requested by the Market Maker A: Advanced Protection C: Functionally equivalent to N N: Standard Protection Note: If no Market Maker Protection Subscription message is sent, BOX will assume the Participant requested standard protection (N). BOX will reset the selected protection to standard every morning before the pre-opening phase. A new Market Maker Protection Subscription message will be required to activate advanced protection.
     *
     * @return the value, or null when the protocol declares none for {@link #protectionTypeAdvancedNormalRaw()}
     */
    public ProtectionTypeAdvancedNormal protectionTypeAdvancedNormal() {
        return ProtectionTypeAdvancedNormal.get(protectionTypeAdvancedNormalRaw());
    }

    /**
     * Type of protection requested by the Market Maker A: Advanced Protection C: Functionally equivalent to N N: Standard Protection Note: If no Market Maker Protection Subscription message is sent, BOX will assume the Participant requested standard protection (N). BOX will reset the selected protection to standard every morning before the pre-opening phase. A new Market Maker Protection Subscription message will be required to activate advanced protection.
     *
     * @return the value as it was sent
     */
    public char protectionTypeAdvancedNormalRaw() {
        return (char) (buffer.getByte(offset + PROTECTION_TYPE_ADVANCED_NORMAL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("group=").append(group());
        ProtectionTypeAdvancedNormal protectionTypeAdvancedNormal = protectionTypeAdvancedNormal();
        if (protectionTypeAdvancedNormal == null) {
            builder.append(", protectionTypeAdvancedNormal=").append(protectionTypeAdvancedNormalRaw());
        }
        else {
            builder.append(", protectionTypeAdvancedNormal=").append(protectionTypeAdvancedNormal.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
