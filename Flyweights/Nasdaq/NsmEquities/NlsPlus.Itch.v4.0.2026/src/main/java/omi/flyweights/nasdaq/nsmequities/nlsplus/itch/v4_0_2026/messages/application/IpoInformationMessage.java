package omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.messages.application;

import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums.ReferenceForNetChange;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.enums.SecurityClass;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Codec;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Flyweight;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.Message;
import omi.flyweights.nasdaq.nsmequities.nlsplus.itch.v4_0_2026.types.TextView;

/**
 * Represents the IpoInformationMessage message from the NlsPlus protocol.
 *
 * <p>
 * Nasdaq will disseminate IPO messages from the UTP feeds for Initial Public Offerings for all Nasdaq-listed securities.
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class IpoInformationMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Ipo Information Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 26;

    /**
     * Where {@link #trackingNumber()} starts, from the message's start.
     */
    public static final int TRACKING_NUMBER_OFFSET = 0;

    /**
     * Where {@link #timestamp()} starts, from the message's start.
     */
    public static final int TIMESTAMP_OFFSET = 2;

    /**
     * Where {@link #issueSymbol()} starts, from the message's start.
     */
    public static final int ISSUE_SYMBOL_OFFSET = 8;

    /**
     * Where {@link #securityClass()} starts, from the message's start.
     */
    public static final int SECURITY_CLASS_OFFSET = 16;

    /**
     * Where {@link #referenceForNetChange()} starts, from the message's start.
     */
    public static final int REFERENCE_FOR_NET_CHANGE_OFFSET = 17;

    /**
     * Where {@link #referencePrice()} starts, from the message's start.
     */
    public static final int REFERENCE_PRICE_OFFSET = 18;

    /**
     * The decimal places of {@link #referencePrice()}: its raw integer is the value times ten to this power.
     */
    public static final int REFERENCE_PRICE_DECIMALS = 4;

    private final TextView issueSymbolView = new TextView(8, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public IpoInformationMessage() {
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
     * Nasdaq internal tracking number
     *
     * @return the value
     */
    public int trackingNumber() {
        return Codec.getShortBE(buffer, offset + TRACKING_NUMBER_OFFSET) & 0xFFFF;
    }

    /**
     * Timestamp
     *
     * @return the value
     */
    public long timestamp() {
        return Codec.getUnsigned6BE(buffer, offset + TIMESTAMP_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView issueSymbol() {
        return issueSymbolView.wrap(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Denotes the Nasdaq-assigned issue symbol of the security for which the trade report is being generated.
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long issueSymbolRaw() {
        return Codec.getLongBE(buffer, offset + ISSUE_SYMBOL_OFFSET);
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #securityClassRaw()}
     */
    public SecurityClass securityClass() {
        return SecurityClass.get(securityClassRaw());
    }

    /**
     * Indicates the primary listing market for the issue.
     *
     * @return the value as it was sent
     */
    public char securityClassRaw() {
        return (char) (buffer.getByte(offset + SECURITY_CLASS_OFFSET) & 0xFF);
    }

    /**
     * Reflects the current trading state for the issue.
     *
     * @return the value, or null when the protocol declares none for {@link #referenceForNetChangeRaw()}
     */
    public ReferenceForNetChange referenceForNetChange() {
        return ReferenceForNetChange.get(referenceForNetChangeRaw());
    }

    /**
     * Reflects the current trading state for the issue.
     *
     * @return the value as it was sent
     */
    public char referenceForNetChangeRaw() {
        return (char) (buffer.getByte(offset + REFERENCE_FOR_NET_CHANGE_OFFSET) & 0xFF);
    }

    /**
     * Reference Price.
     *
     * @return the raw integer, the value times ten to the power of REFERENCE_PRICE_DECIMALS
     */
    public long referencePrice() {
        return Codec.getLongBE(buffer, offset + REFERENCE_PRICE_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("trackingNumber=").append(trackingNumber());
        builder.append(", timestamp=").append(timestamp());
        builder.append(", issueSymbol=").append(issueSymbol());
        SecurityClass securityClass = securityClass();
        if (securityClass == null) {
            builder.append(", securityClass=").append(securityClassRaw());
        }
        else {
            builder.append(", securityClass=").append(securityClass.name());
        }
        ReferenceForNetChange referenceForNetChange = referenceForNetChange();
        if (referenceForNetChange == null) {
            builder.append(", referenceForNetChange=").append(referenceForNetChangeRaw());
        }
        else {
            builder.append(", referenceForNetChange=").append(referenceForNetChange.name());
        }
        builder.append(", referencePrice=").append(Long.toUnsignedString(referencePrice()));
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
