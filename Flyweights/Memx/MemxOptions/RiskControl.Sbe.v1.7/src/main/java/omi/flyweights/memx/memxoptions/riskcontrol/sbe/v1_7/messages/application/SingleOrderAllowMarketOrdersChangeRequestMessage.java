package omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.messages.application;

import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.enums.AllowMarketOrders;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Codec;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Flyweight;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.Message;
import omi.flyweights.memx.memxoptions.riskcontrol.sbe.v1_7.types.TextView;

/**
 * Represents the SingleOrderAllowMarketOrdersChangeRequestMessage message from the RiskControl protocol.
 *
 * <p>
 * SingleOrderAllowMarketOrdersChangeRequestMessage
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class SingleOrderAllowMarketOrdersChangeRequestMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Single Order Allow Market Orders Change Request Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 33;

    /**
     * Where {@link #clordid()} starts, from the message's start.
     */
    public static final int CLORDID_OFFSET = 0;

    /**
     * Where {@link #underlierOptional()} starts, from the message's start.
     */
    public static final int UNDERLIER_OPTIONAL_OFFSET = 20;

    /**
     * Where {@link #efidOptional()} starts, from the message's start.
     */
    public static final int EFID_OPTIONAL_OFFSET = 26;

    /**
     * Where {@link #riskGroupId()} starts, from the message's start.
     */
    public static final int RISK_GROUP_ID_OFFSET = 30;

    /**
     * Where {@link #allowMarketOrders()} starts, from the message's start.
     */
    public static final int ALLOW_MARKET_ORDERS_OFFSET = 32;

    private final TextView clordidView = new TextView(20, (byte) '\u0000', false, true);

    private final TextView underlierOptionalView = new TextView(6, (byte) '\u0000', false, true);

    private final TextView efidOptionalView = new TextView(4, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public SingleOrderAllowMarketOrdersChangeRequestMessage() {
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
     * ClOrdID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clordid() {
        return clordidView.wrap(buffer, offset + CLORDID_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView underlierOptional() {
        return underlierOptionalView.wrap(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * Underlier
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long underlierOptionalRaw() {
        return Codec.getUnsigned6BE(buffer, offset + UNDERLIER_OPTIONAL_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView efidOptional() {
        return efidOptionalView.wrap(buffer, offset + EFID_OPTIONAL_OFFSET);
    }

    /**
     * EFID
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long efidOptionalRaw() {
        return (Codec.getIntBE(buffer, offset + EFID_OPTIONAL_OFFSET) & 0xFFFFFFFFL);
    }

    /**
     * RiskGroupID
     *
     * @return the value
     */
    public int riskGroupId() {
        return Codec.getShortBE(buffer, offset + RISK_GROUP_ID_OFFSET) & 0xFFFF;
    }

    /**
     * AllowMarketOrders
     *
     * @return the value, or null when the protocol declares none for {@link #allowMarketOrdersRaw()}
     */
    public AllowMarketOrders allowMarketOrders() {
        return AllowMarketOrders.get(allowMarketOrdersRaw());
    }

    /**
     * AllowMarketOrders
     *
     * @return the value as it was sent
     */
    public short allowMarketOrdersRaw() {
        return (short) (buffer.getByte(offset + ALLOW_MARKET_ORDERS_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("clordid=").append(clordid());
        builder.append(", underlierOptional=").append(underlierOptional());
        builder.append(", efidOptional=").append(efidOptional());
        builder.append(", riskGroupId=").append(riskGroupId());
        AllowMarketOrders allowMarketOrders = allowMarketOrders();
        if (allowMarketOrders == null) {
            builder.append(", allowMarketOrders=").append(allowMarketOrdersRaw());
        }
        else {
            builder.append(", allowMarketOrders=").append(allowMarketOrders.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
