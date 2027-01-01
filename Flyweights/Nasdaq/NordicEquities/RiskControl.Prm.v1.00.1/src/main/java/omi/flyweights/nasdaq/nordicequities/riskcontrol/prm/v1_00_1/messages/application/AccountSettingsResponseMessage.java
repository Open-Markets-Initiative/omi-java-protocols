package omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.messages.application;

import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.BlockAndCancel;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.InAuctionFatFingerProtection;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.InAuctionMarketOrderPrevention;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.InAuctionMarketOrderProtection;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.enums.TriggerRestrictSymbolOnRepeatedOrderGeneration;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Codec;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Flyweight;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.Message;
import omi.flyweights.nasdaq.nordicequities.riskcontrol.prm.v1_00_1.types.TextView;

/**
 * Represents the AccountSettingsResponseMessage message from the RiskControl protocol.
 *
 * <p>
 * Indicates that the settings for a given PRM Account have been updated
 * </p>
 *
 * <p>A flyweight: wrapping it points it at the message's bytes, and each getter reads its field from there. It is
 * valid only while those bytes are unchanged.</p>
 */
public final class AccountSettingsResponseMessage extends Flyweight implements Message {

    /**
     * The message's name in the specification.
     */
    public static final String NAME = "Account Settings Response Message";

    /**
     * The fixed length of the message in bytes.
     */
    public static final int BYTE_LENGTH = 19;

    /**
     * Where {@link #userRefNum()} starts, from the message's start.
     */
    public static final int USER_REF_NUM_OFFSET = 0;

    /**
     * Where {@link #prmAccount()} starts, from the message's start.
     */
    public static final int PRM_ACCOUNT_OFFSET = 4;

    /**
     * Where {@link #repeatedOrderGeneration()} starts, from the message's start.
     */
    public static final int REPEATED_ORDER_GENERATION_OFFSET = 10;

    /**
     * Where {@link #triggerRestrictSymbolOnRepeatedOrderGeneration()} starts, from the message's start.
     */
    public static final int TRIGGER_RESTRICT_SYMBOL_ON_REPEATED_ORDER_GENERATION_OFFSET = 14;

    /**
     * Where {@link #inAuctionMarketOrderPrevention()} starts, from the message's start.
     */
    public static final int IN_AUCTION_MARKET_ORDER_PREVENTION_OFFSET = 15;

    /**
     * Where {@link #inAuctionFatFingerProtection()} starts, from the message's start.
     */
    public static final int IN_AUCTION_FAT_FINGER_PROTECTION_OFFSET = 16;

    /**
     * Where {@link #inAuctionMarketOrderProtection()} starts, from the message's start.
     */
    public static final int IN_AUCTION_MARKET_ORDER_PROTECTION_OFFSET = 17;

    /**
     * Where {@link #blockAndCancel()} starts, from the message's start.
     */
    public static final int BLOCK_AND_CANCEL_OFFSET = 18;

    private final TextView prmAccountView = new TextView(6, (byte) ' ', false, true);

    /**
     * Creates a flyweight wrapping nothing; a decoder wraps it.
     */
    public AccountSettingsResponseMessage() {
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
     * A unique sequential number starting from 1 at start of day
     *
     * @return the value
     */
    public long userRefNum() {
        return Codec.getIntBE(buffer, offset + USER_REF_NUM_OFFSET) & 0xFFFFFFFFL;
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The view is repointed at every read and is valid as long as this flyweight.</p>
     *
     * @return the text, its padding left out
     */
    public TextView prmAccount() {
        return prmAccountView.wrap(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * PRM Account in which the settings apply
     *
     * <p>The text's bytes as they were sent, its padding included, the first the most significant: one number per text,
     * read at once, for a table keyed by it.</p>
     *
     * @return the bytes
     */
    public long prmAccountRaw() {
        return Codec.getUnsigned6BE(buffer, offset + PRM_ACCOUNT_OFFSET);
    }

    /**
     * Maximum allowed number of consecutive identical orders, previous value kept if -1
     *
     * @return the value
     */
    public int repeatedOrderGeneration() {
        return Codec.getIntBE(buffer, offset + REPEATED_ORDER_GENERATION_OFFSET);
    }

    /**
     * Restrict symbol when order repetition limit is breached, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #triggerRestrictSymbolOnRepeatedOrderGenerationRaw()}
     */
    public TriggerRestrictSymbolOnRepeatedOrderGeneration triggerRestrictSymbolOnRepeatedOrderGeneration() {
        return TriggerRestrictSymbolOnRepeatedOrderGeneration.get(triggerRestrictSymbolOnRepeatedOrderGenerationRaw());
    }

    /**
     * Restrict symbol when order repetition limit is breached, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char triggerRestrictSymbolOnRepeatedOrderGenerationRaw() {
        return (char) (buffer.getByte(offset + TRIGGER_RESTRICT_SYMBOL_ON_REPEATED_ORDER_GENERATION_OFFSET) & 0xFF);
    }

    /**
     * Enable market order prevention, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #inAuctionMarketOrderPreventionRaw()}
     */
    public InAuctionMarketOrderPrevention inAuctionMarketOrderPrevention() {
        return InAuctionMarketOrderPrevention.get(inAuctionMarketOrderPreventionRaw());
    }

    /**
     * Enable market order prevention, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char inAuctionMarketOrderPreventionRaw() {
        return (char) (buffer.getByte(offset + IN_AUCTION_MARKET_ORDER_PREVENTION_OFFSET) & 0xFF);
    }

    /**
     * Enable fat finger protection, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #inAuctionFatFingerProtectionRaw()}
     */
    public InAuctionFatFingerProtection inAuctionFatFingerProtection() {
        return InAuctionFatFingerProtection.get(inAuctionFatFingerProtectionRaw());
    }

    /**
     * Enable fat finger protection, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char inAuctionFatFingerProtectionRaw() {
        return (char) (buffer.getByte(offset + IN_AUCTION_FAT_FINGER_PROTECTION_OFFSET) & 0xFF);
    }

    /**
     * Enable market order protection, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #inAuctionMarketOrderProtectionRaw()}
     */
    public InAuctionMarketOrderProtection inAuctionMarketOrderProtection() {
        return InAuctionMarketOrderProtection.get(inAuctionMarketOrderProtectionRaw());
    }

    /**
     * Enable market order protection, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char inAuctionMarketOrderProtectionRaw() {
        return (char) (buffer.getByte(offset + IN_AUCTION_MARKET_ORDER_PROTECTION_OFFSET) & 0xFF);
    }

    /**
     * Block, unblock or cancel open orders of this PRM Account, previous value kept if ?
     *
     * @return the value, or null when the protocol declares none for {@link #blockAndCancelRaw()}
     */
    public BlockAndCancel blockAndCancel() {
        return BlockAndCancel.get(blockAndCancelRaw());
    }

    /**
     * Block, unblock or cancel open orders of this PRM Account, previous value kept if ?
     *
     * @return the value as it was sent
     */
    public char blockAndCancelRaw() {
        return (char) (buffer.getByte(offset + BLOCK_AND_CANCEL_OFFSET) & 0xFF);
    }

    @Override
    public StringBuilder dump(StringBuilder builder) {
        builder.append(NAME).append('{');
        builder.append("userRefNum=").append(userRefNum());
        builder.append(", prmAccount=").append(prmAccount());
        builder.append(", repeatedOrderGeneration=").append(repeatedOrderGeneration());
        TriggerRestrictSymbolOnRepeatedOrderGeneration triggerRestrictSymbolOnRepeatedOrderGeneration = triggerRestrictSymbolOnRepeatedOrderGeneration();
        if (triggerRestrictSymbolOnRepeatedOrderGeneration == null) {
            builder.append(", triggerRestrictSymbolOnRepeatedOrderGeneration=").append(triggerRestrictSymbolOnRepeatedOrderGenerationRaw());
        }
        else {
            builder.append(", triggerRestrictSymbolOnRepeatedOrderGeneration=").append(triggerRestrictSymbolOnRepeatedOrderGeneration.name());
        }
        InAuctionMarketOrderPrevention inAuctionMarketOrderPrevention = inAuctionMarketOrderPrevention();
        if (inAuctionMarketOrderPrevention == null) {
            builder.append(", inAuctionMarketOrderPrevention=").append(inAuctionMarketOrderPreventionRaw());
        }
        else {
            builder.append(", inAuctionMarketOrderPrevention=").append(inAuctionMarketOrderPrevention.name());
        }
        InAuctionFatFingerProtection inAuctionFatFingerProtection = inAuctionFatFingerProtection();
        if (inAuctionFatFingerProtection == null) {
            builder.append(", inAuctionFatFingerProtection=").append(inAuctionFatFingerProtectionRaw());
        }
        else {
            builder.append(", inAuctionFatFingerProtection=").append(inAuctionFatFingerProtection.name());
        }
        InAuctionMarketOrderProtection inAuctionMarketOrderProtection = inAuctionMarketOrderProtection();
        if (inAuctionMarketOrderProtection == null) {
            builder.append(", inAuctionMarketOrderProtection=").append(inAuctionMarketOrderProtectionRaw());
        }
        else {
            builder.append(", inAuctionMarketOrderProtection=").append(inAuctionMarketOrderProtection.name());
        }
        BlockAndCancel blockAndCancel = blockAndCancel();
        if (blockAndCancel == null) {
            builder.append(", blockAndCancel=").append(blockAndCancelRaw());
        }
        else {
            builder.append(", blockAndCancel=").append(blockAndCancel.name());
        }
        return builder.append('}');
    }

    @Override
    public String toString() {
        return dump(new StringBuilder()).toString();
    }
}
