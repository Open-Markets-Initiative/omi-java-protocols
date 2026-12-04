package omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.messages.application;

import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.MassCancelRejectionReason;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.MassCancelRequestType;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.enums.TargetPartyRole;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Codec;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Flyweight;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.Message;
import omi.flyweights.gpw.wse.orderentry.wats.v1_7_6_20.types.TextView;

/**
 * Represents the OrderMassCancelResponse message from the OrderEntry protocol.
 *
 * <p>
 * Response to message used to cancel multiple existing orders
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class OrderMassCancelResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Order Mass Cancel Response";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 48;

    /**
     * Where {@link #totalAffectedOrders()} starts, from the message's start.
     */
    public static final int TOTAL_AFFECTED_ORDERS_OFFSET = 0;

    /**
     * Where {@link #massCancelRequestType()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REQUEST_TYPE_OFFSET = 8;

    /**
     * Where {@link #massCancelId()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_ID_OFFSET = 9;

    /**
     * Where {@link #targetPartyRole()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ROLE_OFFSET = 17;

    /**
     * Where {@link #targetPartyId()} starts, from the message's start.
     */
    public static final int TARGET_PARTY_ID_OFFSET = 18;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 22;

    /**
     * Where {@link #massCancelRejectionReason()} starts, from the message's start.
     */
    public static final int MASS_CANCEL_REJECTION_REASON_OFFSET = 26;

    /**
     * Where {@link #clientOrderId()} starts, from the message's start.
     */
    public static final int CLIENT_ORDER_ID_OFFSET = 28;

    private final TextView clientOrderIdView = new TextView(20, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public OrderMassCancelResponse() {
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
     * Total number of orders affected by the mass cancel request
     *
     * @return the unsigned value's bits, read through the {@code Long.*Unsigned} methods
     */
    public long totalAffectedOrders() {
        return Codec.getLongLE(buffer, offset + TOTAL_AFFECTED_ORDERS_OFFSET);
    }

    /**
     * Mass cancel request type
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRequestTypeRaw()}
     */
    public MassCancelRequestType massCancelRequestType() {
        return MassCancelRequestType.get(massCancelRequestTypeRaw());
    }

    /**
     * Mass cancel request type
     *
     * @return the value as it was sent
     */
    public short massCancelRequestTypeRaw() {
        return (short) (buffer.getByte(offset + MASS_CANCEL_REQUEST_TYPE_OFFSET) & 0xFF);
    }

    /**
     * Unique for each trading day order identifier based on the sequence number of order message, bulk sequence number, session ID and connection ID
     *
     * @return the whole container; prefer the named bit accessors
     */
    public long massCancelId() {
        return Codec.getLongLE(buffer, offset + MASS_CANCEL_ID_OFFSET);
    }

    /**
     * A sequence number of the OrderAdd message
     *
     * @return bits 0 through 27 of {@link #massCancelId()}
     */
    public int massCancelIdSeqNum() {
        return (int) (massCancelId() & 0xFFFFFFFL);
    }

    /**
     * Zero for single orders, for example Market and Limit, and the value of subsequent orders for messages carrying several orders or quotes, for example MassQuote
     *
     * @return bits 28 through 35 of {@link #massCancelId()}
     */
    public int massCancelIdBulkSeqNum() {
        return (int) ((massCancelId() >>> 28) & 0xFFL);
    }

    /**
     * A session number received during the login process
     *
     * @return bits 36 through 49 of {@link #massCancelId()}
     */
    public int massCancelIdSessionIdOrderId() {
        return (int) ((massCancelId() >>> 36) & 0x3FFFL);
    }

    /**
     * A connection number, a connectivity parameter provided by GPW
     *
     * @return bits 50 through 63 of {@link #massCancelId()}
     */
    public int massCancelIdConnectionIdOrderId() {
        return (int) ((massCancelId() >>> 50) & 0x3FFFL);
    }

    /**
     * Target party role filter selection field
     *
     * @return the value, or null when the protocol declares none for {@link #targetPartyRoleRaw()}
     */
    public TargetPartyRole targetPartyRole() {
        return TargetPartyRole.get(targetPartyRoleRaw());
    }

    /**
     * Target party role filter selection field
     *
     * @return the value as it was sent
     */
    public short targetPartyRoleRaw() {
        return (short) (buffer.getByte(offset + TARGET_PARTY_ROLE_OFFSET) & 0xFF);
    }

    /**
     * Used to identify the party targeted for the action specified in the message. Optional: Required for TargetPartyRole::SenderLocation/ClientID/ExecutingTrader/InvestmentDecisionMaker, otherwise 0
     *
     * @return the value
     */
    public long targetPartyId() {
        return Codec.getIntLE(buffer, offset + TARGET_PARTY_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Identifies the market segment for request type CancelOrdersForMarketSegment. Optional: Required for MassCancelRequestType::CancelOrdersForMarketSegment, otherwise 0
     *
     * @return the value
     */
    public long marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * Reason for rejecting the given mass order cancel request
     *
     * @return the value, or null when the protocol declares none for {@link #massCancelRejectionReasonRaw()}
     */
    public MassCancelRejectionReason massCancelRejectionReason() {
        return MassCancelRejectionReason.get(massCancelRejectionReasonRaw());
    }

    /**
     * Reason for rejecting the given mass order cancel request
     *
     * @return the value as it was sent
     */
    public int massCancelRejectionReasonRaw() {
        return Codec.getShortLE(buffer, offset + MASS_CANCEL_REJECTION_REASON_OFFSET) & 0xFFFF;
    }

    /**
     * Arbitrary user provided value associated with the order. Optional: Never required, if unused filled with 0x0
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView clientOrderId() {
        return clientOrderIdView.wrap(buffer, offset + CLIENT_ORDER_ID_OFFSET);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("totalAffectedOrders=").append(Long.toUnsignedString(totalAffectedOrders()));
        MassCancelRequestType massCancelRequestType = massCancelRequestType();
        if (massCancelRequestType == null) {
            builder.append(", massCancelRequestType=").append(massCancelRequestTypeRaw());
        }
        else {
            builder.append(", massCancelRequestType=").append(massCancelRequestType.name());
        }
        builder.append(", massCancelId=").append(massCancelId());
        TargetPartyRole targetPartyRole = targetPartyRole();
        if (targetPartyRole == null) {
            builder.append(", targetPartyRole=").append(targetPartyRoleRaw());
        }
        else {
            builder.append(", targetPartyRole=").append(targetPartyRole.name());
        }
        builder.append(", targetPartyId=").append(targetPartyId());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        MassCancelRejectionReason massCancelRejectionReason = massCancelRejectionReason();
        if (massCancelRejectionReason == null) {
            builder.append(", massCancelRejectionReason=").append(massCancelRejectionReasonRaw());
        }
        else {
            builder.append(", massCancelRejectionReason=").append(massCancelRejectionReason.name());
        }
        builder.append(", clientOrderId=").append(clientOrderId());
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
