package omi.flyweights.eurex.t7.eti.fbe.v15_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.EnableCustomCommodityStrip;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.MultilegModel;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.enums.ProductComplex;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.InstrmtLegGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.groups.InstrmtLegGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.Message;
import omi.flyweights.eurex.t7.eti.fbe.v15_0.types.TextView;

/**
 * Represents the AddComplexInstrumentRequest message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AddComplexInstrumentRequest extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Add Complex Instrument Request";

    /**
     * The least length of the message in bytes, with no Instrmt Leg Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 298;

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
     * Where {@link #relatedPx()} starts, from the message's start.
     */
    public static final int RELATED_PX_OFFSET = 18;

    /**
     * The decimal places of {@link #relatedPx()}: its raw integer is the value times ten to this power.
     */
    public static final int RELATED_PX_DECIMALS = 8;

    /**
     * Where {@link #marketSegmentId()} starts, from the message's start.
     */
    public static final int MARKET_SEGMENT_ID_OFFSET = 26;

    /**
     * Where {@link #securitySubType()} starts, from the message's start.
     */
    public static final int SECURITY_SUB_TYPE_OFFSET = 30;

    /**
     * Where {@link #quantityScalingFactor()} starts, from the message's start.
     */
    public static final int QUANTITY_SCALING_FACTOR_OFFSET = 34;

    /**
     * Where {@link #productComplex()} starts, from the message's start.
     */
    public static final int PRODUCT_COMPLEX_OFFSET = 36;

    /**
     * Where {@link #noLegOnbooks()} starts, from the message's start.
     */
    public static final int NO_LEG_ONBOOKS_OFFSET = 37;

    /**
     * Where {@link #multilegModel()} starts, from the message's start.
     */
    public static final int MULTILEG_MODEL_OFFSET = 38;

    /**
     * Where {@link #enableCustomCommodityStrip()} starts, from the message's start.
     */
    public static final int ENABLE_CUSTOM_COMMODITY_STRIP_OFFSET = 39;

    /**
     * Where {@link #complianceText()} starts, from the message's start.
     */
    public static final int COMPLIANCE_TEXT_OFFSET = 40;

    /**
     * Where {@link #displayNameAlias()} starts, from the message's start.
     */
    public static final int DISPLAY_NAME_ALIAS_OFFSET = 60;

    /**
     * Where {@link #periodAlias()} starts, from the message's start.
     */
    public static final int PERIOD_ALIAS_OFFSET = 250;

    /**
     * Where {@link #instrmtLegGrpComp()} starts, from the message's start.
     */
    public static final int INSTRMT_LEG_GRP_COMP_OFFSET = 298;

    private final TextView networkMsgIdView = new TextView(8, (byte) ' ', false, true);

    private final TextView complianceTextView = new TextView(20, (byte) ' ', false, true);

    private final TextView displayNameAliasView = new TextView(190, (byte) ' ', false, true);

    private final TextView periodAliasView = new TextView(45, (byte) ' ', false, true);

    private final InstrmtLegGrpCompList instrmtLegGrpCompList = new InstrmtLegGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AddComplexInstrumentRequest() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Instrmt Leg Grp Comp entries as {@link #noLegOnbooks()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = INSTRMT_LEG_GRP_COMP_OFFSET + (long) noLegOnbooks() * InstrmtLegGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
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
     * Related Px
     *
     * @return the raw integer, the value times ten to the power of RELATED_PX_DECIMALS
     */
    public long relatedPx() {
        return Codec.getLongLE(buffer, offset + RELATED_PX_OFFSET);
    }

    /**
     * Market Segment Id
     *
     * @return the value
     */
    public int marketSegmentId() {
        return Codec.getIntLE(buffer, offset + MARKET_SEGMENT_ID_OFFSET);
    }

    /**
     * Security Sub Type
     *
     * @return the value
     */
    public int securitySubType() {
        return Codec.getIntLE(buffer, offset + SECURITY_SUB_TYPE_OFFSET);
    }

    /**
     * Quantity Scaling Factor
     *
     * @return the value
     */
    public int quantityScalingFactor() {
        return Codec.getShortLE(buffer, offset + QUANTITY_SCALING_FACTOR_OFFSET) & 0xFFFF;
    }

    /**
     * Product Complex
     *
     * @return the value, or null when the protocol declares none for {@link #productComplexRaw()}
     */
    public ProductComplex productComplex() {
        return ProductComplex.get(productComplexRaw());
    }

    /**
     * Product Complex
     *
     * @return the value as it was sent
     */
    public short productComplexRaw() {
        return (short) (buffer.getByte(offset + PRODUCT_COMPLEX_OFFSET) & 0xFF);
    }

    /**
     * No Leg Onbooks
     *
     * @return the value
     */
    public short noLegOnbooks() {
        return (short) (buffer.getByte(offset + NO_LEG_ONBOOKS_OFFSET) & 0xFF);
    }

    /**
     * Multileg Model
     *
     * @return the value, or null when the protocol declares none for {@link #multilegModelRaw()}
     */
    public MultilegModel multilegModel() {
        return MultilegModel.get(multilegModelRaw());
    }

    /**
     * Multileg Model
     *
     * @return the value as it was sent
     */
    public short multilegModelRaw() {
        return (short) (buffer.getByte(offset + MULTILEG_MODEL_OFFSET) & 0xFF);
    }

    /**
     * Enable Custom Commodity Strip
     *
     * @return the value, or null when the protocol declares none for {@link #enableCustomCommodityStripRaw()}
     */
    public EnableCustomCommodityStrip enableCustomCommodityStrip() {
        return EnableCustomCommodityStrip.get(enableCustomCommodityStripRaw());
    }

    /**
     * Enable Custom Commodity Strip
     *
     * @return the value as it was sent
     */
    public short enableCustomCommodityStripRaw() {
        return (short) (buffer.getByte(offset + ENABLE_CUSTOM_COMMODITY_STRIP_OFFSET) & 0xFF);
    }

    /**
     * Compliance Text
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView complianceText() {
        return complianceTextView.wrap(buffer, offset + COMPLIANCE_TEXT_OFFSET);
    }

    /**
     * Display Name Alias
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView displayNameAlias() {
        return displayNameAliasView.wrap(buffer, offset + DISPLAY_NAME_ALIAS_OFFSET);
    }

    /**
     * Period Alias
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView periodAlias() {
        return periodAliasView.wrap(buffer, offset + PERIOD_ALIAS_OFFSET);
    }

    /**
     * Instrmt Leg Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noLegOnbooks()} counts
     */
    public InstrmtLegGrpCompList instrmtLegGrpComp() {
        return instrmtLegGrpCompList.wrap(buffer, offset + INSTRMT_LEG_GRP_COMP_OFFSET, (int) noLegOnbooks());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("networkMsgId=").append(networkMsgId());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", senderSubId=").append(senderSubId());
        builder.append(", relatedPx=").append(relatedPx());
        builder.append(", marketSegmentId=").append(marketSegmentId());
        builder.append(", securitySubType=").append(securitySubType());
        builder.append(", quantityScalingFactor=").append(quantityScalingFactor());
        ProductComplex productComplex = productComplex();
        if (productComplex == null) {
            builder.append(", productComplex=").append(productComplexRaw());
        }
        else {
            builder.append(", productComplex=").append(productComplex.name());
        }
        builder.append(", noLegOnbooks=").append(noLegOnbooks());
        MultilegModel multilegModel = multilegModel();
        if (multilegModel == null) {
            builder.append(", multilegModel=").append(multilegModelRaw());
        }
        else {
            builder.append(", multilegModel=").append(multilegModel.name());
        }
        EnableCustomCommodityStrip enableCustomCommodityStrip = enableCustomCommodityStrip();
        if (enableCustomCommodityStrip == null) {
            builder.append(", enableCustomCommodityStrip=").append(enableCustomCommodityStripRaw());
        }
        else {
            builder.append(", enableCustomCommodityStrip=").append(enableCustomCommodityStrip.name());
        }
        builder.append(", complianceText=").append(complianceText());
        builder.append(", displayNameAlias=").append(displayNameAlias());
        builder.append(", periodAlias=").append(periodAlias());
        builder.append(", instrmtLegGrpComp=[");
        InstrmtLegGrpCompList entries = instrmtLegGrpComp();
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
