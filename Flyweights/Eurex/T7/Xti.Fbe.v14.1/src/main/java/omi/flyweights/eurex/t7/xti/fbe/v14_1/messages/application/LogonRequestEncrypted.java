package omi.flyweights.eurex.t7.xti.fbe.v14_1.messages.application;

import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ApplUsageOrders;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.ApplUsageQuotes;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.enums.OrderRoutingIndicator;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Codec;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Flyweight;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.Message;
import omi.flyweights.eurex.t7.xti.fbe.v14_1.types.TextView;

/**
 * Represents the LogonRequestEncrypted message from the Xti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class LogonRequestEncrypted extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Logon Request Encrypted";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 930;

    /**
     * Where {@link #networkMsgId()} starts, from the message's start.
     */
    public static final int NETWORK_MSG_ID_OFFSET = 0;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 10;

    /**
     * Where {@link #senderSubId()} starts, from the message's start.
     */
    public static final int SENDER_SUB_ID_OFFSET = 14;

    /**
     * Where {@link #heartBtInt()} starts, from the message's start.
     */
    public static final int HEART_BT_INT_OFFSET = 18;

    /**
     * Where {@link #partyIdSessionId()} starts, from the message's start.
     */
    public static final int PARTY_ID_SESSION_ID_OFFSET = 22;

    /**
     * Where {@link #defaultCstmApplVerId()} starts, from the message's start.
     */
    public static final int DEFAULT_CSTM_APPL_VER_ID_OFFSET = 26;

    /**
     * Where {@link #encryptedPassword()} starts, from the message's start.
     */
    public static final int ENCRYPTED_PASSWORD_OFFSET = 56;

    /**
     * Where {@link #applUsageOrders()} starts, from the message's start.
     */
    public static final int APPL_USAGE_ORDERS_OFFSET = 740;

    /**
     * Where {@link #applUsageQuotes()} starts, from the message's start.
     */
    public static final int APPL_USAGE_QUOTES_OFFSET = 741;

    /**
     * Where {@link #orderRoutingIndicator()} starts, from the message's start.
     */
    public static final int ORDER_ROUTING_INDICATOR_OFFSET = 742;

    /**
     * Where {@link #fixEngineName()} starts, from the message's start.
     */
    public static final int FIX_ENGINE_NAME_OFFSET = 743;

    /**
     * Where {@link #fixEngineVersion()} starts, from the message's start.
     */
    public static final int FIX_ENGINE_VERSION_OFFSET = 773;

    /**
     * Where {@link #fixEngineVendor()} starts, from the message's start.
     */
    public static final int FIX_ENGINE_VENDOR_OFFSET = 803;

    /**
     * Where {@link #applicationSystemName()} starts, from the message's start.
     */
    public static final int APPLICATION_SYSTEM_NAME_OFFSET = 833;

    /**
     * Where {@link #applicationSystemVersion()} starts, from the message's start.
     */
    public static final int APPLICATION_SYSTEM_VERSION_OFFSET = 863;

    /**
     * Where {@link #applicationSystemVendor()} starts, from the message's start.
     */
    public static final int APPLICATION_SYSTEM_VENDOR_OFFSET = 893;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView defaultCstmApplVerIdView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView encryptedPasswordView = new TextView(684, (byte) ' ', false, true);

    private final TextView fixEngineNameView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView fixEngineVersionView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView fixEngineVendorView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView applicationSystemNameView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView applicationSystemVersionView = new TextView(30, (byte) '\u0000', false, true);

    private final TextView applicationSystemVendorView = new TextView(30, (byte) '\u0000', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public LogonRequestEncrypted() {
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
     * Network Msg Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView networkMsgId() {
        return networkMsgIdView.wrap(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Network Msg Id
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long networkMsgIdRaw() {
        return Codec.getLongBE(buffer, offset + NETWORK_MSG_ID_OFFSET);
    }

    /**
     * Msg Seq Num
     *
     * @return the value
     */
    public long msgSeqNum() {
        return Codec.getIntLE(buffer, offset + MSG_SEQ_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Sender Sub Id
     *
     * @return the value
     */
    public long senderSubId() {
        return Codec.getIntLE(buffer, offset + SENDER_SUB_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Heart Bt Int
     *
     * @return the value
     */
    public long heartBtInt() {
        return Codec.getIntLE(buffer, offset + HEART_BT_INT_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Party Id Session Id
     *
     * @return the value
     */
    public long partyIdSessionId() {
        return Codec.getIntLE(buffer, offset + PARTY_ID_SESSION_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Default Cstm Appl Ver Id
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView defaultCstmApplVerId() {
        return defaultCstmApplVerIdView.wrap(buffer, offset + DEFAULT_CSTM_APPL_VER_ID_OFFSET);
    }

    /**
     * Encrypted Password
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView encryptedPassword() {
        return encryptedPasswordView.wrap(buffer, offset + ENCRYPTED_PASSWORD_OFFSET);
    }

    /**
     * Appl Usage Orders
     *
     * @return the value, or null when the protocol declares none for {@link #applUsageOrdersRaw()}
     */
    public ApplUsageOrders applUsageOrders() {
        return ApplUsageOrders.get(applUsageOrdersRaw());
    }

    /**
     * Appl Usage Orders
     *
     * @return the value as it was sent
     */
    public char applUsageOrdersRaw() {
        return (char) (buffer.getByte(offset + APPL_USAGE_ORDERS_OFFSET) & 0xFF);
    }

    /**
     * Appl Usage Quotes
     *
     * @return the value, or null when the protocol declares none for {@link #applUsageQuotesRaw()}
     */
    public ApplUsageQuotes applUsageQuotes() {
        return ApplUsageQuotes.get(applUsageQuotesRaw());
    }

    /**
     * Appl Usage Quotes
     *
     * @return the value as it was sent
     */
    public char applUsageQuotesRaw() {
        return (char) (buffer.getByte(offset + APPL_USAGE_QUOTES_OFFSET) & 0xFF);
    }

    /**
     * Order Routing Indicator
     *
     * @return the value, or null when the protocol declares none for {@link #orderRoutingIndicatorRaw()}
     */
    public OrderRoutingIndicator orderRoutingIndicator() {
        return OrderRoutingIndicator.get(orderRoutingIndicatorRaw());
    }

    /**
     * Order Routing Indicator
     *
     * @return the value as it was sent
     */
    public char orderRoutingIndicatorRaw() {
        return (char) (buffer.getByte(offset + ORDER_ROUTING_INDICATOR_OFFSET) & 0xFF);
    }

    /**
     * Fix Engine Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixEngineName() {
        return fixEngineNameView.wrap(buffer, offset + FIX_ENGINE_NAME_OFFSET);
    }

    /**
     * Fix Engine Version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixEngineVersion() {
        return fixEngineVersionView.wrap(buffer, offset + FIX_ENGINE_VERSION_OFFSET);
    }

    /**
     * Fix Engine Vendor
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView fixEngineVendor() {
        return fixEngineVendorView.wrap(buffer, offset + FIX_ENGINE_VENDOR_OFFSET);
    }

    /**
     * Application System Name
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationSystemName() {
        return applicationSystemNameView.wrap(buffer, offset + APPLICATION_SYSTEM_NAME_OFFSET);
    }

    /**
     * Application System Version
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationSystemVersion() {
        return applicationSystemVersionView.wrap(buffer, offset + APPLICATION_SYSTEM_VERSION_OFFSET);
    }

    /**
     * Application System Vendor
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView applicationSystemVendor() {
        return applicationSystemVendorView.wrap(buffer, offset + APPLICATION_SYSTEM_VENDOR_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", heartBtInt=").append(heartBtInt());
        builder.append(", partyIdSessionId=").append(partyIdSessionId());
        builder.append(", defaultCstmApplVerId=").append(defaultCstmApplVerId());
        builder.append(", encryptedPassword=").append(encryptedPassword());
        ApplUsageOrders applUsageOrders = applUsageOrders();
        if (applUsageOrders == null) {
            builder.append(", applUsageOrders=").append(applUsageOrdersRaw());
        }
        else {
            builder.append(", applUsageOrders=").append(applUsageOrders.name());
        }
        ApplUsageQuotes applUsageQuotes = applUsageQuotes();
        if (applUsageQuotes == null) {
            builder.append(", applUsageQuotes=").append(applUsageQuotesRaw());
        }
        else {
            builder.append(", applUsageQuotes=").append(applUsageQuotes.name());
        }
        OrderRoutingIndicator orderRoutingIndicator = orderRoutingIndicator();
        if (orderRoutingIndicator == null) {
            builder.append(", orderRoutingIndicator=").append(orderRoutingIndicatorRaw());
        }
        else {
            builder.append(", orderRoutingIndicator=").append(orderRoutingIndicator.name());
        }
        builder.append(", fixEngineName=").append(fixEngineName());
        builder.append(", fixEngineVersion=").append(fixEngineVersion());
        builder.append(", fixEngineVendor=").append(fixEngineVendor());
        builder.append(", applicationSystemName=").append(applicationSystemName());
        builder.append(", applicationSystemVersion=").append(applicationSystemVersion());
        builder.append(", applicationSystemVendor=").append(applicationSystemVendor());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
