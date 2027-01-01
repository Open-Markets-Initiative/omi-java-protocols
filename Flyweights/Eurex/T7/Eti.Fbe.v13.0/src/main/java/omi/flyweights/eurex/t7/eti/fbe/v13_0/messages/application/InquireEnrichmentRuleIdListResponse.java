package omi.flyweights.eurex.t7.eti.fbe.v13_0.messages.application;

import omi.flyweights.eurex.t7.eti.fbe.v13_0.groups.EnrichmentRulesGrpCompEntry;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.groups.EnrichmentRulesGrpCompList;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Codec;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Flyweight;
import omi.flyweights.eurex.t7.eti.fbe.v13_0.types.Message;
import org.agrona.DirectBuffer;
import org.agrona.concurrent.UnsafeBuffer;

/**
 * Represents the InquireEnrichmentRuleIdListResponse message from the Eti protocol.
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class InquireEnrichmentRuleIdListResponse extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Inquire Enrichment Rule Id List Response";

    /**
     * The least length of the message in bytes, with no Enrichment Rules Grp Comp entries.
     */
    public static final int MINIMUM_BYTE_LENGTH = 50;

    /**
     * Where {@link #requestTime()} starts, from the message's start.
     */
    public static final int REQUEST_TIME_OFFSET = 2;

    /**
     * Where {@link #sendingTime()} starts, from the message's start.
     */
    public static final int SENDING_TIME_OFFSET = 10;

    /**
     * Where {@link #msgSeqNum()} starts, from the message's start.
     */
    public static final int MSG_SEQ_NUM_OFFSET = 18;

    /**
     * Where {@link #lastEntityProcessed()} starts, from the message's start.
     */
    public static final int LAST_ENTITY_PROCESSED_OFFSET = 26;

    /**
     * Where {@link #noEnrichmentRules()} starts, from the message's start.
     */
    public static final int NO_ENRICHMENT_RULES_OFFSET = 42;

    /**
     * Where {@link #enrichmentRulesGrpComp()} starts, from the message's start.
     */
    public static final int ENRICHMENT_RULES_GRP_COMP_OFFSET = 50;

    private final UnsafeBuffer lastEntityProcessedView = new UnsafeBuffer(new byte[0]);

    private final EnrichmentRulesGrpCompList enrichmentRulesGrpCompList = new EnrichmentRulesGrpCompList();

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public InquireEnrichmentRuleIdListResponse() {
    }

    @Override
    public String name() {
        return NAME;
    }

    /**
     * Gets the message's length: its fixed members and as many Enrichment Rules Grp Comp entries as {@link #noEnrichmentRules()} counts.
     *
     * @return its length in bytes, or {@link Integer#MAX_VALUE} when the count reaches past what an array holds
     */
    @Override
    public int byteLength() {
        long length = ENRICHMENT_RULES_GRP_COMP_OFFSET + (long) noEnrichmentRules() * EnrichmentRulesGrpCompEntry.BYTE_LENGTH;
        return length > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int) length;
    }

    @Override
    protected int minimumByteLength() {
        return MINIMUM_BYTE_LENGTH;
    }

    /**
     * Request Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long requestTime() {
        return Codec.getLongLE(buffer, offset + REQUEST_TIME_OFFSET);
    }

    /**
     * Sending Time
     *
     * @return nanoseconds since the Unix epoch
     */
    public long sendingTime() {
        return Codec.getLongLE(buffer, offset + SENDING_TIME_OFFSET);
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
     * Last Entity Processed
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the bytes
     */
    public DirectBuffer lastEntityProcessed() {
        lastEntityProcessedView.wrap(buffer, offset + LAST_ENTITY_PROCESSED_OFFSET, 16);
        return lastEntityProcessedView;
    }

    /**
     * No Enrichment Rules
     *
     * @return the value
     */
    public int noEnrichmentRules() {
        return Codec.getShortLE(buffer, offset + NO_ENRICHMENT_RULES_OFFSET) & 0xFFFF;
    }

    /**
     * Enrichment Rules Grp Comp
     *
     * <p>The list is rewrapped at every call and is valid as long as this flyweight.</p>
     *
     * @return the entries, as many as {@link #noEnrichmentRules()} counts
     */
    public EnrichmentRulesGrpCompList enrichmentRulesGrpComp() {
        return enrichmentRulesGrpCompList.wrap(buffer, offset + ENRICHMENT_RULES_GRP_COMP_OFFSET, noEnrichmentRules());
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("requestTime=").append(requestTime());
        builder.append(", sendingTime=").append(sendingTime());
        builder.append(", msgSeqNum=").append(msgSeqNum());
        builder.append(", lastEntityProcessed=");
        Codec.appendHex(builder, buffer, offset + LAST_ENTITY_PROCESSED_OFFSET, 16);
        builder.append(", noEnrichmentRules=").append(noEnrichmentRules());
        builder.append(", enrichmentRulesGrpComp=[");
        EnrichmentRulesGrpCompList entries = enrichmentRulesGrpComp();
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
