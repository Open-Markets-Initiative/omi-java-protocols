package omi.siac.cqs.output.cta.v2_12_c.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Stream;
import omi.siac.cqs.output.cta.v2_12_c.fields.BoloIndicatorField;
import omi.siac.cqs.output.cta.v2_12_c.fields.ClearPriorOddLotQuotesField;
import omi.siac.cqs.output.cta.v2_12_c.fields.CountOfOddLotBidAppendagesField;
import omi.siac.cqs.output.cta.v2_12_c.fields.CountOfOddLotOfferAppendagesField;
import omi.siac.cqs.output.cta.v2_12_c.fields.MessageIdField;
import omi.siac.cqs.output.cta.v2_12_c.fields.NationalBboIndicatorField;
import omi.siac.cqs.output.cta.v2_12_c.fields.ParticipantIdField;
import omi.siac.cqs.output.cta.v2_12_c.fields.ParticipantReferenceNumberField;
import omi.siac.cqs.output.cta.v2_12_c.fields.PrimaryListingMarketParticipantIdField;
import omi.siac.cqs.output.cta.v2_12_c.fields.RoundLotBidPriceShortField;
import omi.siac.cqs.output.cta.v2_12_c.fields.RoundLotBidSizeShortField;
import omi.siac.cqs.output.cta.v2_12_c.fields.RoundLotOfferPriceShortField;
import omi.siac.cqs.output.cta.v2_12_c.fields.RoundLotOfferSizeShortField;
import omi.siac.cqs.output.cta.v2_12_c.fields.SecuritySymbolField2;
import omi.siac.cqs.output.cta.v2_12_c.fields.TransactionIdField;
import omi.siac.cqs.output.cta.v2_12_c.groups.OddLotBidExtendedQuoteAppendageEntry;
import omi.siac.cqs.output.cta.v2_12_c.groups.OddLotBidExtendedQuoteAppendageList;
import omi.siac.cqs.output.cta.v2_12_c.groups.OddLotOfferExtendedQuoteAppendageEntry;
import omi.siac.cqs.output.cta.v2_12_c.groups.OddLotOfferExtendedQuoteAppendageList;
import omi.siac.cqs.output.cta.v2_12_c.structs.BestOddLotBidAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.BestOddLotOfferAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestBidAndOfferLongAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestBidAndOfferShortAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestBidLongAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestBidShortAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestOfferLongAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.NationalBestOfferShortAppendage;
import omi.siac.cqs.output.cta.v2_12_c.structs.Timestamp;
import omi.siac.cqs.output.cta.v2_12_c.types.Field;
import omi.siac.cqs.output.cta.v2_12_c.types.Message;
import omi.siac.cqs.output.cta.v2_12_c.types.PrintOptions;

/**
 * Represents the RoundLotShortQuoteMessage message from the Output protocol.
 *
 * <p>Reports round lot quotes for a symbol if the quote meets all the criteria and message format requirements, otherwise Round Lot Long Quote message is used; odd lot bids and offers for one or more Participants can be included via the optional odd lot quote appendages</p>
 */
public final class RoundLotShortQuoteMessage implements Message {

    /**
     * The character identifying this message on the wire.
     */
    public static final char MESSAGE_TYPE = 'P';

    /**
     * This message's width on the wire with every counted repeating group empty.
     */
    public static final int MINIMUM_BYTE_LENGTH = 41;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Round Lot Short Quote Message";

    /**
     * Identifies the Participant or Processor that generated the message
     */
    private final ParticipantIdField participantId = new ParticipantIdField();

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     */
    private final MessageIdField messageId = new MessageIdField();

    /**
     * The Transaction ID will be populated by CQS and is Reserved for Internal Use only
     */
    private final TransactionIdField transactionId = new TransactionIdField();

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     */
    private final ParticipantReferenceNumberField participantReferenceNumber = new ParticipantReferenceNumberField();

    /**
     * Contains the security symbol. Left justified, space-filled
     */
    private final SecuritySymbolField2 securitySymbol = new SecuritySymbolField2();

    /**
     * Round Lot Bid Price, Short: implied 2 decimal places. Represents the highest protected bid price for a Participant at a particular time for a security
     */
    private final RoundLotBidPriceShortField roundLotBidPriceShort = new RoundLotBidPriceShortField();

    /**
     * Round Lot Bid Size, Short. Number of shares rounded down to the nearest multiple of the symbol's Round Lot Size
     */
    private final RoundLotBidSizeShortField roundLotBidSizeShort = new RoundLotBidSizeShortField();

    /**
     * Round Lot Offer Price, Short: implied 2 decimal places. Represents the lowest protected offer price for a Participant at a particular time for a security
     */
    private final RoundLotOfferPriceShortField roundLotOfferPriceShort = new RoundLotOfferPriceShortField();

    /**
     * Round Lot Offer Size, Short. Number of shares rounded down to the nearest multiple of the symbol's Round Lot Size
     */
    private final RoundLotOfferSizeShortField roundLotOfferSizeShort = new RoundLotOfferSizeShortField();

    /**
     * Identifies the Primary Listing Market for a security
     */
    private final PrimaryListingMarketParticipantIdField primaryListingMarketParticipantId = new PrimaryListingMarketParticipantIdField();

    /**
     * Indicates the effect the new quote has on the National BBO
     */
    private final NationalBboIndicatorField nationalBboIndicator = new NationalBboIndicatorField();

    /**
     * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
     */
    private final BoloIndicatorField boloIndicator = new BoloIndicatorField();

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
     */
    private final ClearPriorOddLotQuotesField clearPriorOddLotQuotes = new ClearPriorOddLotQuotesField();

    /**
     * Identifies the number of odd lot bid appendages on a quote message (0 - 255)
     */
    private final CountOfOddLotBidAppendagesField countOfOddLotBidAppendages = new CountOfOddLotBidAppendagesField();

    /**
     * Identifies the number of odd lot offer appendages on a quote message (0 - 255)
     */
    private final CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages = new CountOfOddLotOfferAppendagesField();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side
     */
    private final OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage = new OddLotBidExtendedQuoteAppendageList();

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side
     */
    private final OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage = new OddLotOfferExtendedQuoteAppendageList();

    /**
     * Timestamp 1
     */
    private final Timestamp timestampField = new Timestamp();

    /**
     * National Best Bid Long Appendage
     */
    private final NationalBestBidLongAppendage nationalBestBidLongAppendage = new NationalBestBidLongAppendage();

    /**
     * National Best Offer Long Appendage
     */
    private final NationalBestOfferLongAppendage nationalBestOfferLongAppendage = new NationalBestOfferLongAppendage();

    /**
     * National Best Bid And Offer Long Appendage
     */
    private final NationalBestBidAndOfferLongAppendage nationalBestBidAndOfferLongAppendage = new NationalBestBidAndOfferLongAppendage();

    /**
     * National Best Bid Short Appendage
     */
    private final NationalBestBidShortAppendage nationalBestBidShortAppendage = new NationalBestBidShortAppendage();

    /**
     * National Best Offer Short Appendage
     */
    private final NationalBestOfferShortAppendage nationalBestOfferShortAppendage = new NationalBestOfferShortAppendage();

    /**
     * National Best Bid And Offer Short Appendage
     */
    private final NationalBestBidAndOfferShortAppendage nationalBestBidAndOfferShortAppendage = new NationalBestBidAndOfferShortAppendage();

    /**
     * Best Odd Lot Bid Appendage
     */
    private final BestOddLotBidAppendage bestOddLotBidAppendage = new BestOddLotBidAppendage();

    /**
     * Best Odd Lot Offer Appendage
     */
    private final BestOddLotOfferAppendage bestOddLotOfferAppendage = new BestOddLotOfferAppendage();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = Stream.of(List.<Field>of(participantId), timestampField.fields(), List.<Field>of(messageId), List.<Field>of(transactionId), List.<Field>of(participantReferenceNumber), List.<Field>of(securitySymbol), List.<Field>of(roundLotBidPriceShort), List.<Field>of(roundLotBidSizeShort), List.<Field>of(roundLotOfferPriceShort), List.<Field>of(roundLotOfferSizeShort), List.<Field>of(primaryListingMarketParticipantId), List.<Field>of(nationalBboIndicator), List.<Field>of(boloIndicator), List.<Field>of(clearPriorOddLotQuotes), List.<Field>of(countOfOddLotBidAppendages), List.<Field>of(countOfOddLotOfferAppendages)).flatMap(List::stream).toList();

    private byte[] buffer;

    private boolean decoded;

    /**
     * Identifies the Participant or Processor that generated the message
     *
     * @return the ParticipantId field
     */
    public ParticipantIdField participantId() {
        return participantId;
    }

    /**
     * The Message ID identifies the individual message within the block beginning with number one
     *
     * @return the MessageId field
     */
    public MessageIdField messageId() {
        return messageId;
    }

    /**
     * The Transaction ID will be populated by CQS and is Reserved for Internal Use only
     *
     * @return the TransactionId field
     */
    public TransactionIdField transactionId() {
        return transactionId;
    }

    /**
     * Participant Reference Number is a pass-thru of the inbound Participant Reference number assigned to a transaction
     *
     * @return the ParticipantReferenceNumber field
     */
    public ParticipantReferenceNumberField participantReferenceNumber() {
        return participantReferenceNumber;
    }

    /**
     * Contains the security symbol. Left justified, space-filled
     *
     * @return the SecuritySymbol field
     */
    public SecuritySymbolField2 securitySymbol() {
        return securitySymbol;
    }

    /**
     * Round Lot Bid Price, Short: implied 2 decimal places. Represents the highest protected bid price for a Participant at a particular time for a security
     *
     * @return the RoundLotBidPriceShort field
     */
    public RoundLotBidPriceShortField roundLotBidPriceShort() {
        return roundLotBidPriceShort;
    }

    /**
     * Round Lot Bid Size, Short. Number of shares rounded down to the nearest multiple of the symbol's Round Lot Size
     *
     * @return the RoundLotBidSizeShort field
     */
    public RoundLotBidSizeShortField roundLotBidSizeShort() {
        return roundLotBidSizeShort;
    }

    /**
     * Round Lot Offer Price, Short: implied 2 decimal places. Represents the lowest protected offer price for a Participant at a particular time for a security
     *
     * @return the RoundLotOfferPriceShort field
     */
    public RoundLotOfferPriceShortField roundLotOfferPriceShort() {
        return roundLotOfferPriceShort;
    }

    /**
     * Round Lot Offer Size, Short. Number of shares rounded down to the nearest multiple of the symbol's Round Lot Size
     *
     * @return the RoundLotOfferSizeShort field
     */
    public RoundLotOfferSizeShortField roundLotOfferSizeShort() {
        return roundLotOfferSizeShort;
    }

    /**
     * Identifies the Primary Listing Market for a security
     *
     * @return the PrimaryListingMarketParticipantId field
     */
    public PrimaryListingMarketParticipantIdField primaryListingMarketParticipantId() {
        return primaryListingMarketParticipantId;
    }

    /**
     * Indicates the effect the new quote has on the National BBO
     *
     * @return the NationalBboIndicator field
     */
    public NationalBboIndicatorField nationalBboIndicator() {
        return nationalBboIndicator;
    }

    /**
     * Indicates the effect the new quote has on the Best Odd Lot (OL) Bid and/or Best Odd Lot (OL) Offer, and whether BOLO appendages follow
     *
     * @return the BoloIndicator field
     */
    public BoloIndicatorField boloIndicator() {
        return boloIndicator;
    }

    /**
     * Identifies whether to clear all previously reported odd lot bids and/or offers for the Participant identified by the Participant ID field on the message header
     *
     * @return the ClearPriorOddLotQuotes field
     */
    public ClearPriorOddLotQuotesField clearPriorOddLotQuotes() {
        return clearPriorOddLotQuotes;
    }

    /**
     * Identifies the number of odd lot bid appendages on a quote message (0 - 255)
     *
     * @return the CountOfOddLotBidAppendages field
     */
    public CountOfOddLotBidAppendagesField countOfOddLotBidAppendages() {
        return countOfOddLotBidAppendages;
    }

    /**
     * Identifies the number of odd lot offer appendages on a quote message (0 - 255)
     *
     * @return the CountOfOddLotOfferAppendages field
     */
    public CountOfOddLotOfferAppendagesField countOfOddLotOfferAppendages() {
        return countOfOddLotOfferAppendages;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the bid side
     *
     * <p>Encode writes this list's size to the CountOfOddLotBidAppendages field.</p>
     *
     * @return the OddLotBidExtendedQuoteAppendage entries
     */
    public OddLotBidExtendedQuoteAppendageList oddLotBidExtendedQuoteAppendage() {
        return oddLotBidExtendedQuoteAppendage;
    }

    /**
     * Repeating Odd Lot Extended Quote Appendage for the offer side
     *
     * <p>Encode writes this list's size to the CountOfOddLotOfferAppendages field.</p>
     *
     * @return the OddLotOfferExtendedQuoteAppendage entries
     */
    public OddLotOfferExtendedQuoteAppendageList oddLotOfferExtendedQuoteAppendage() {
        return oddLotOfferExtendedQuoteAppendage;
    }

    /**
     * Timestamp 1
     *
     * @return the Timestamp record
     */
    public Timestamp timestampField() {
        return timestampField;
    }

    /**
     * National Best Bid Long Appendage
     *
     * @return the NationalBestBidLongAppendage record
     */
    public NationalBestBidLongAppendage nationalBestBidLongAppendage() {
        return nationalBestBidLongAppendage;
    }

    /**
     * National Best Offer Long Appendage
     *
     * @return the NationalBestOfferLongAppendage record
     */
    public NationalBestOfferLongAppendage nationalBestOfferLongAppendage() {
        return nationalBestOfferLongAppendage;
    }

    /**
     * National Best Bid And Offer Long Appendage
     *
     * @return the NationalBestBidAndOfferLongAppendage record
     */
    public NationalBestBidAndOfferLongAppendage nationalBestBidAndOfferLongAppendage() {
        return nationalBestBidAndOfferLongAppendage;
    }

    /**
     * National Best Bid Short Appendage
     *
     * @return the NationalBestBidShortAppendage record
     */
    public NationalBestBidShortAppendage nationalBestBidShortAppendage() {
        return nationalBestBidShortAppendage;
    }

    /**
     * National Best Offer Short Appendage
     *
     * @return the NationalBestOfferShortAppendage record
     */
    public NationalBestOfferShortAppendage nationalBestOfferShortAppendage() {
        return nationalBestOfferShortAppendage;
    }

    /**
     * National Best Bid And Offer Short Appendage
     *
     * @return the NationalBestBidAndOfferShortAppendage record
     */
    public NationalBestBidAndOfferShortAppendage nationalBestBidAndOfferShortAppendage() {
        return nationalBestBidAndOfferShortAppendage;
    }

    /**
     * Best Odd Lot Bid Appendage
     *
     * @return the BestOddLotBidAppendage record
     */
    public BestOddLotBidAppendage bestOddLotBidAppendage() {
        return bestOddLotBidAppendage;
    }

    /**
     * Best Odd Lot Offer Appendage
     *
     * @return the BestOddLotOfferAppendage record
     */
    public BestOddLotOfferAppendage bestOddLotOfferAppendage() {
        return bestOddLotOfferAppendage;
    }

    /**
     * Returns whether the fields before the NationalBestBidLongAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestBidLongAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestBidLongAppendage is on the wire
     */
    public boolean nationalBestBidLongAppendagePresent() {
        return (nationalBboIndicator.rawValue() == 'Q') || (nationalBboIndicator.rawValue() == 'S') || (nationalBboIndicator.rawValue() == 'W');
    }

    /**
     * Returns whether the fields before the NationalBestOfferLongAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestOfferLongAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestOfferLongAppendage is on the wire
     */
    public boolean nationalBestOfferLongAppendagePresent() {
        return (nationalBboIndicator.rawValue() == 'D') || (nationalBboIndicator.rawValue() == 'I') || (nationalBboIndicator.rawValue() == 'N');
    }

    /**
     * Returns whether the fields before the NationalBestBidAndOfferLongAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestBidAndOfferLongAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestBidAndOfferLongAppendage is on the wire
     */
    public boolean nationalBestBidAndOfferLongAppendagePresent() {
        return nationalBboIndicator.rawValue() == 'U';
    }

    /**
     * Returns whether the fields before the NationalBestBidShortAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestBidShortAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestBidShortAppendage is on the wire
     */
    public boolean nationalBestBidShortAppendagePresent() {
        return (nationalBboIndicator.rawValue() == 'P') || (nationalBboIndicator.rawValue() == 'R') || (nationalBboIndicator.rawValue() == 'V');
    }

    /**
     * Returns whether the fields before the NationalBestOfferShortAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestOfferShortAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestOfferShortAppendage is on the wire
     */
    public boolean nationalBestOfferShortAppendagePresent() {
        return (nationalBboIndicator.rawValue() == 'C') || (nationalBboIndicator.rawValue() == 'H') || (nationalBboIndicator.rawValue() == 'M');
    }

    /**
     * Returns whether the fields before the NationalBestBidAndOfferShortAppendage put it on the wire.
     *
     * <p>Decode reads the NationalBestBidAndOfferShortAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the NationalBestBidAndOfferShortAppendage is on the wire
     */
    public boolean nationalBestBidAndOfferShortAppendagePresent() {
        return nationalBboIndicator.rawValue() == 'T';
    }

    /**
     * Returns whether the fields before the BestOddLotBidAppendage put it on the wire.
     *
     * <p>Decode reads the BestOddLotBidAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the BestOddLotBidAppendage is on the wire
     */
    public boolean bestOddLotBidAppendagePresent() {
        return (boloIndicator.rawValue() == 'M') || (boloIndicator.rawValue() == 'N') || (boloIndicator.rawValue() == 'O') || (boloIndicator.rawValue() == 'P');
    }

    /**
     * Returns whether the fields before the BestOddLotOfferAppendage put it on the wire.
     *
     * <p>Decode reads the BestOddLotOfferAppendage where this holds, and encode writes it where this holds, refusing a field holding a value this leaves off the wire, or none this puts on it.</p>
     *
     * @return true when the BestOddLotOfferAppendage is on the wire
     */
    public boolean bestOddLotOfferAppendagePresent() {
        return (boloIndicator.rawValue() == 'C') || (boloIndicator.rawValue() == 'G') || (boloIndicator.rawValue() == 'K') || (boloIndicator.rawValue() == 'O');
    }

    @Override
    public Optional<Character> type() {
        return Optional.of(MESSAGE_TYPE);
    }

    @Override
    public int byteLength() {
        return MINIMUM_BYTE_LENGTH + (nationalBestBidLongAppendagePresent() ? nationalBestBidLongAppendage.byteLength() : 0) + (nationalBestOfferLongAppendagePresent() ? nationalBestOfferLongAppendage.byteLength() : 0) + (nationalBestBidAndOfferLongAppendagePresent() ? nationalBestBidAndOfferLongAppendage.byteLength() : 0) + (nationalBestBidShortAppendagePresent() ? nationalBestBidShortAppendage.byteLength() : 0) + (nationalBestOfferShortAppendagePresent() ? nationalBestOfferShortAppendage.byteLength() : 0) + (nationalBestBidAndOfferShortAppendagePresent() ? nationalBestBidAndOfferShortAppendage.byteLength() : 0) + oddLotBidExtendedQuoteAppendage.byteLength() + oddLotOfferExtendedQuoteAppendage.byteLength() + (bestOddLotBidAppendagePresent() ? bestOddLotBidAppendage.byteLength() : 0) + (bestOddLotOfferAppendagePresent() ? bestOddLotOfferAppendage.byteLength() : 0);
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message, for the entries it holds now.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public int[] padding() {
        return new int[0];
    }

    @Override
    public Optional<Instant> timestamp() {
        return Optional.empty();
    }

    @Override
    public boolean parseFrom(byte[] data, int offset) {
        return parseFrom(data, offset, data.length);
    }

    @Override
    public boolean parseFrom(byte[] data, int offset, int end) {
        clear();
        this.decoded = read(data, offset, end);

        int stop = Math.max(0, Math.min(data.length, offset + byteLength()));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < MINIMUM_BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!participantId.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantIdField.BYTE_LENGTH;
        if (!timestampField.parseFrom(data, cursor, end - 32)) {
            return false;
        }
        cursor += timestampField.byteLength();
        if (!messageId.parse(data, cursor)) {
            return false;
        }
        cursor += MessageIdField.BYTE_LENGTH;
        if (!transactionId.parse(data, cursor)) {
            return false;
        }
        cursor += TransactionIdField.BYTE_LENGTH;
        if (!participantReferenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += ParticipantReferenceNumberField.BYTE_LENGTH;
        if (!securitySymbol.parse(data, cursor)) {
            return false;
        }
        cursor += SecuritySymbolField2.BYTE_LENGTH;
        if (!roundLotBidPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidPriceShortField.BYTE_LENGTH;
        if (!roundLotBidSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotBidSizeShortField.BYTE_LENGTH;
        if (!roundLotOfferPriceShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferPriceShortField.BYTE_LENGTH;
        if (!roundLotOfferSizeShort.parse(data, cursor)) {
            return false;
        }
        cursor += RoundLotOfferSizeShortField.BYTE_LENGTH;
        if (!primaryListingMarketParticipantId.parse(data, cursor)) {
            return false;
        }
        cursor += PrimaryListingMarketParticipantIdField.BYTE_LENGTH;
        if (!nationalBboIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += NationalBboIndicatorField.BYTE_LENGTH;
        if (!boloIndicator.parse(data, cursor)) {
            return false;
        }
        cursor += BoloIndicatorField.BYTE_LENGTH;
        if (!clearPriorOddLotQuotes.parse(data, cursor)) {
            return false;
        }
        cursor += ClearPriorOddLotQuotesField.BYTE_LENGTH;
        if (!countOfOddLotBidAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotBidAppendagesField.BYTE_LENGTH;
        if (!countOfOddLotOfferAppendages.parse(data, cursor)) {
            return false;
        }
        cursor += CountOfOddLotOfferAppendagesField.BYTE_LENGTH;
        if (nationalBestBidLongAppendagePresent()) {
            if (!nationalBestBidLongAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestBidLongAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBestOfferLongAppendagePresent()) {
            if (!nationalBestOfferLongAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestOfferLongAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBestBidAndOfferLongAppendagePresent()) {
            if (!nationalBestBidAndOfferLongAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestBidAndOfferLongAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBestBidShortAppendagePresent()) {
            if (!nationalBestBidShortAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestBidShortAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBestOfferShortAppendagePresent()) {
            if (!nationalBestOfferShortAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestOfferShortAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (nationalBestBidAndOfferShortAppendagePresent()) {
            if (!nationalBestBidAndOfferShortAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += nationalBestBidAndOfferShortAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotBidExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotBidAppendages.value())) {
            return false;
        }
        cursor += oddLotBidExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.parse(data, cursor, end, countOfOddLotOfferAppendages.value())) {
            return false;
        }
        cursor += oddLotOfferExtendedQuoteAppendage.byteLength();
        if (end - cursor < 0) {
            return false;
        }
        if (bestOddLotBidAppendagePresent()) {
            if (!bestOddLotBidAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += bestOddLotBidAppendage.byteLength();
        }
        if (end - cursor < 0) {
            return false;
        }
        if (bestOddLotOfferAppendagePresent()) {
            if (!bestOddLotOfferAppendage.parseFrom(data, cursor, end)) {
                return false;
            }
            cursor += bestOddLotOfferAppendage.byteLength();
        }

        return cursor <= end;
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, byteLength(), data.length);
        if (oddLotBidExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotBidExtendedQuoteAppendage holds " + oddLotBidExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        if (oddLotOfferExtendedQuoteAppendage.size() > 255) {
            throw new IllegalStateException("oddLotOfferExtendedQuoteAppendage holds " + oddLotOfferExtendedQuoteAppendage.size() + " entries, more than its count field can state");
        }
        countOfOddLotBidAppendages.value((short) oddLotBidExtendedQuoteAppendage.size());
        countOfOddLotOfferAppendages.value((short) oddLotOfferExtendedQuoteAppendage.size());
        int cursor = offset;
        cursor = participantId.encode(data, cursor);
        cursor = timestampField.encode(data, cursor);
        cursor = messageId.encode(data, cursor);
        cursor = transactionId.encode(data, cursor);
        cursor = participantReferenceNumber.encode(data, cursor);
        cursor = securitySymbol.encode(data, cursor);
        cursor = roundLotBidPriceShort.encode(data, cursor);
        cursor = roundLotBidSizeShort.encode(data, cursor);
        cursor = roundLotOfferPriceShort.encode(data, cursor);
        cursor = roundLotOfferSizeShort.encode(data, cursor);
        cursor = primaryListingMarketParticipantId.encode(data, cursor);
        cursor = nationalBboIndicator.encode(data, cursor);
        cursor = boloIndicator.encode(data, cursor);
        cursor = clearPriorOddLotQuotes.encode(data, cursor);
        cursor = countOfOddLotBidAppendages.encode(data, cursor);
        cursor = countOfOddLotOfferAppendages.encode(data, cursor);
        if (nationalBestBidLongAppendagePresent()) {
            cursor = nationalBestBidLongAppendage.encode(data, cursor);
        }
        if (nationalBestOfferLongAppendagePresent()) {
            cursor = nationalBestOfferLongAppendage.encode(data, cursor);
        }
        if (nationalBestBidAndOfferLongAppendagePresent()) {
            cursor = nationalBestBidAndOfferLongAppendage.encode(data, cursor);
        }
        if (nationalBestBidShortAppendagePresent()) {
            cursor = nationalBestBidShortAppendage.encode(data, cursor);
        }
        if (nationalBestOfferShortAppendagePresent()) {
            cursor = nationalBestOfferShortAppendage.encode(data, cursor);
        }
        if (nationalBestBidAndOfferShortAppendagePresent()) {
            cursor = nationalBestBidAndOfferShortAppendage.encode(data, cursor);
        }
        cursor = oddLotBidExtendedQuoteAppendage.encode(data, cursor);
        cursor = oddLotOfferExtendedQuoteAppendage.encode(data, cursor);
        if (bestOddLotBidAppendagePresent()) {
            cursor = bestOddLotBidAppendage.encode(data, cursor);
        }
        if (bestOddLotOfferAppendagePresent()) {
            cursor = bestOddLotOfferAppendage.encode(data, cursor);
        }
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[byteLength()];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        timestampField.clear();
        nationalBestBidLongAppendage.clear();
        nationalBestOfferLongAppendage.clear();
        nationalBestBidAndOfferLongAppendage.clear();
        nationalBestBidShortAppendage.clear();
        nationalBestOfferShortAppendage.clear();
        nationalBestBidAndOfferShortAppendage.clear();
        oddLotBidExtendedQuoteAppendage.clear();
        oddLotOfferExtendedQuoteAppendage.clear();
        bestOddLotBidAppendage.clear();
        bestOddLotOfferAppendage.clear();
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isRecognized()) {
                return false;
            }
        }
        if (nationalBestBidLongAppendagePresent() && !nationalBestBidLongAppendage.isRecognized()) {
            return false;
        }
        if (nationalBestOfferLongAppendagePresent() && !nationalBestOfferLongAppendage.isRecognized()) {
            return false;
        }
        if (nationalBestBidAndOfferLongAppendagePresent() && !nationalBestBidAndOfferLongAppendage.isRecognized()) {
            return false;
        }
        if (nationalBestBidShortAppendagePresent() && !nationalBestBidShortAppendage.isRecognized()) {
            return false;
        }
        if (nationalBestOfferShortAppendagePresent() && !nationalBestOfferShortAppendage.isRecognized()) {
            return false;
        }
        if (nationalBestBidAndOfferShortAppendagePresent() && !nationalBestBidAndOfferShortAppendage.isRecognized()) {
            return false;
        }
        if (!oddLotBidExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isRecognized()) {
            return false;
        }
        if (bestOddLotBidAppendagePresent() && !bestOddLotBidAppendage.isRecognized()) {
            return false;
        }
        return !bestOddLotOfferAppendagePresent() || bestOddLotOfferAppendage.isRecognized();
    }

    @Override
    public boolean isValid() {
        if (buffer != null && !decoded) {
            return false;
        }
        for (Field field : fields) {
            if (field != countOfOddLotBidAppendages && field != countOfOddLotOfferAppendages && !field.isValid()) {
                return false;
            }
        }
        if (nationalBestBidLongAppendagePresent() && !nationalBestBidLongAppendage.isValid()) {
            return false;
        }
        if (nationalBestOfferLongAppendagePresent() && !nationalBestOfferLongAppendage.isValid()) {
            return false;
        }
        if (nationalBestBidAndOfferLongAppendagePresent() && !nationalBestBidAndOfferLongAppendage.isValid()) {
            return false;
        }
        if (nationalBestBidShortAppendagePresent() && !nationalBestBidShortAppendage.isValid()) {
            return false;
        }
        if (nationalBestOfferShortAppendagePresent() && !nationalBestOfferShortAppendage.isValid()) {
            return false;
        }
        if (nationalBestBidAndOfferShortAppendagePresent() && !nationalBestBidAndOfferShortAppendage.isValid()) {
            return false;
        }
        if (!oddLotBidExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (!oddLotOfferExtendedQuoteAppendage.isValid()) {
            return false;
        }
        if (bestOddLotBidAppendagePresent() && !bestOddLotBidAppendage.isValid()) {
            return false;
        }
        if (bestOddLotOfferAppendagePresent() && !bestOddLotOfferAppendage.isValid()) {
            return false;
        }
        return isRecognized();
    }

    /**
     * Returns a copy of the bytes this message was decoded from.
     *
     * <p>A failed decode leaves behind the partial range that was available, which is what a diagnostic needs to see.</p>
     *
     * @return the message bytes, or empty when no decode has been attempted
     */
    @Override
    public Optional<byte[]> raw() {
        if (buffer == null) {
            return Optional.empty();
        }
        return Optional.of(buffer.clone());
    }

    @Override
    public Optional<Field> failedAt() {
        if (buffer == null || decoded) {
            return Optional.empty();
        }
        if (!participantId.isDecoded()) {
            return Optional.of(participantId);
        }
        if (!timestampField.isDecoded()) {
            return timestampField.failedAt();
        }
        if (!messageId.isDecoded()) {
            return Optional.of(messageId);
        }
        if (!transactionId.isDecoded()) {
            return Optional.of(transactionId);
        }
        if (!participantReferenceNumber.isDecoded()) {
            return Optional.of(participantReferenceNumber);
        }
        if (!securitySymbol.isDecoded()) {
            return Optional.of(securitySymbol);
        }
        if (!roundLotBidPriceShort.isDecoded()) {
            return Optional.of(roundLotBidPriceShort);
        }
        if (!roundLotBidSizeShort.isDecoded()) {
            return Optional.of(roundLotBidSizeShort);
        }
        if (!roundLotOfferPriceShort.isDecoded()) {
            return Optional.of(roundLotOfferPriceShort);
        }
        if (!roundLotOfferSizeShort.isDecoded()) {
            return Optional.of(roundLotOfferSizeShort);
        }
        if (!primaryListingMarketParticipantId.isDecoded()) {
            return Optional.of(primaryListingMarketParticipantId);
        }
        if (!nationalBboIndicator.isDecoded()) {
            return Optional.of(nationalBboIndicator);
        }
        if (!boloIndicator.isDecoded()) {
            return Optional.of(boloIndicator);
        }
        if (!clearPriorOddLotQuotes.isDecoded()) {
            return Optional.of(clearPriorOddLotQuotes);
        }
        if (!countOfOddLotBidAppendages.isDecoded()) {
            return Optional.of(countOfOddLotBidAppendages);
        }
        if (!countOfOddLotOfferAppendages.isDecoded()) {
            return Optional.of(countOfOddLotOfferAppendages);
        }
        if (!nationalBestBidLongAppendage.isDecoded()) {
            return nationalBestBidLongAppendage.failedAt();
        }
        if (!nationalBestOfferLongAppendage.isDecoded()) {
            return nationalBestOfferLongAppendage.failedAt();
        }
        if (!nationalBestBidAndOfferLongAppendage.isDecoded()) {
            return nationalBestBidAndOfferLongAppendage.failedAt();
        }
        if (!nationalBestBidShortAppendage.isDecoded()) {
            return nationalBestBidShortAppendage.failedAt();
        }
        if (!nationalBestOfferShortAppendage.isDecoded()) {
            return nationalBestOfferShortAppendage.failedAt();
        }
        if (!nationalBestBidAndOfferShortAppendage.isDecoded()) {
            return nationalBestBidAndOfferShortAppendage.failedAt();
        }
        if (!oddLotBidExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotBidExtendedQuoteAppendage.failedEntry().flatMap(OddLotBidExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotBidAppendages));
        }
        if (!oddLotOfferExtendedQuoteAppendage.isDecoded()) {
            return Optional.of(oddLotOfferExtendedQuoteAppendage.failedEntry().flatMap(OddLotOfferExtendedQuoteAppendageEntry::failedAt).orElse(countOfOddLotOfferAppendages));
        }
        if (!bestOddLotBidAppendage.isDecoded()) {
            return bestOddLotBidAppendage.failedAt();
        }
        if (!bestOddLotOfferAppendage.isDecoded()) {
            return bestOddLotOfferAppendage.failedAt();
        }
        return Optional.empty();
    }

    @Override
    public List<Field> fields() {
        return fields;
    }

    @Override
    public Optional<Field> field(String name) {
        return switch (name) {
            case "ParticipantId" -> Optional.of(participantId);
            case "MessageId" -> Optional.of(messageId);
            case "TransactionId" -> Optional.of(transactionId);
            case "ParticipantReferenceNumber" -> Optional.of(participantReferenceNumber);
            case "SecuritySymbol" -> Optional.of(securitySymbol);
            case "RoundLotBidPriceShort" -> Optional.of(roundLotBidPriceShort);
            case "RoundLotBidSizeShort" -> Optional.of(roundLotBidSizeShort);
            case "RoundLotOfferPriceShort" -> Optional.of(roundLotOfferPriceShort);
            case "RoundLotOfferSizeShort" -> Optional.of(roundLotOfferSizeShort);
            case "PrimaryListingMarketParticipantId" -> Optional.of(primaryListingMarketParticipantId);
            case "NationalBboIndicator" -> Optional.of(nationalBboIndicator);
            case "BoloIndicator" -> Optional.of(boloIndicator);
            case "ClearPriorOddLotQuotes" -> Optional.of(clearPriorOddLotQuotes);
            case "CountOfOddLotBidAppendages" -> Optional.of(countOfOddLotBidAppendages);
            case "CountOfOddLotOfferAppendages" -> Optional.of(countOfOddLotOfferAppendages);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof RoundLotShortQuoteMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
        changed.addAll(nationalBestBidLongAppendage.diffFields(message.nationalBestBidLongAppendage));
        changed.addAll(nationalBestOfferLongAppendage.diffFields(message.nationalBestOfferLongAppendage));
        changed.addAll(nationalBestBidAndOfferLongAppendage.diffFields(message.nationalBestBidAndOfferLongAppendage));
        changed.addAll(nationalBestBidShortAppendage.diffFields(message.nationalBestBidShortAppendage));
        changed.addAll(nationalBestOfferShortAppendage.diffFields(message.nationalBestOfferShortAppendage));
        changed.addAll(nationalBestBidAndOfferShortAppendage.diffFields(message.nationalBestBidAndOfferShortAppendage));
        changed.addAll(oddLotBidExtendedQuoteAppendage.diffFields(message.oddLotBidExtendedQuoteAppendage));
        changed.addAll(oddLotOfferExtendedQuoteAppendage.diffFields(message.oddLotOfferExtendedQuoteAppendage));
        changed.addAll(bestOddLotBidAppendage.diffFields(message.bestOddLotBidAppendage));
        changed.addAll(bestOddLotOfferAppendage.diffFields(message.bestOddLotOfferAppendage));
        return changed;
    }

    @Override
    public String toFormattedString(PrintOptions options) {
        StringBuilder builder = new StringBuilder();
        toFormattedString(builder, options);
        return builder.toString();
    }

    /**
     * Appends this message's formatted representation.
     *
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line. Repeating groups follow the fields.</p>
     *
     * @param builder the destination
     * @param options the display options
     */
    @Override
    public void toFormattedString(StringBuilder builder, PrintOptions options) {
        if (options.identifier()) {
            builder.append(NAME);
            return;
        }

        if (options.compact()) {
            builder.append(NAME).append(" { ");
            for (int index = 0; index < fields.size(); index++) {
                if (index > 0) {
                    builder.append(", ");
                }
                fields.get(index).toFormattedString(builder, options);
            }
            if (nationalBestBidLongAppendagePresent()) {
                builder.append(", ");
                nationalBestBidLongAppendage.toFormattedString(builder, options);
            }
            if (nationalBestOfferLongAppendagePresent()) {
                builder.append(", ");
                nationalBestOfferLongAppendage.toFormattedString(builder, options);
            }
            if (nationalBestBidAndOfferLongAppendagePresent()) {
                builder.append(", ");
                nationalBestBidAndOfferLongAppendage.toFormattedString(builder, options);
            }
            if (nationalBestBidShortAppendagePresent()) {
                builder.append(", ");
                nationalBestBidShortAppendage.toFormattedString(builder, options);
            }
            if (nationalBestOfferShortAppendagePresent()) {
                builder.append(", ");
                nationalBestOfferShortAppendage.toFormattedString(builder, options);
            }
            if (nationalBestBidAndOfferShortAppendagePresent()) {
                builder.append(", ");
                nationalBestBidAndOfferShortAppendage.toFormattedString(builder, options);
            }
            builder.append(", ");
            oddLotBidExtendedQuoteAppendage.toFormattedString(builder, options);
            builder.append(", ");
            oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, options);
            if (bestOddLotBidAppendagePresent()) {
                builder.append(", ");
                bestOddLotBidAppendage.toFormattedString(builder, options);
            }
            if (bestOddLotOfferAppendagePresent()) {
                builder.append(", ");
                bestOddLotOfferAppendage.toFormattedString(builder, options);
            }
            builder.append(" }");
            return;
        }

        builder.append(options.prefix()).append(NAME).append(System.lineSeparator());
        PrintOptions nested = options.nested();
        for (Field field : fields) {
            builder.append(nested.prefix());
            field.toFormattedString(builder, nested);
            builder.append(System.lineSeparator());
        }
        if (nationalBestBidLongAppendagePresent()) {
            nationalBestBidLongAppendage.toFormattedString(builder, nested);
        }
        if (nationalBestOfferLongAppendagePresent()) {
            nationalBestOfferLongAppendage.toFormattedString(builder, nested);
        }
        if (nationalBestBidAndOfferLongAppendagePresent()) {
            nationalBestBidAndOfferLongAppendage.toFormattedString(builder, nested);
        }
        if (nationalBestBidShortAppendagePresent()) {
            nationalBestBidShortAppendage.toFormattedString(builder, nested);
        }
        if (nationalBestOfferShortAppendagePresent()) {
            nationalBestOfferShortAppendage.toFormattedString(builder, nested);
        }
        if (nationalBestBidAndOfferShortAppendagePresent()) {
            nationalBestBidAndOfferShortAppendage.toFormattedString(builder, nested);
        }
        oddLotBidExtendedQuoteAppendage.toFormattedString(builder, nested);
        oddLotOfferExtendedQuoteAppendage.toFormattedString(builder, nested);
        if (bestOddLotBidAppendagePresent()) {
            bestOddLotBidAppendage.toFormattedString(builder, nested);
        }
        if (bestOddLotOfferAppendagePresent()) {
            bestOddLotOfferAppendage.toFormattedString(builder, nested);
        }
    }

    @Override
    public String toString() {
        return toFormattedString(PrintOptions.DEFAULT);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoundLotShortQuoteMessage message)) {
            return false;
        }
        return fields.equals(message.fields) && nationalBestBidLongAppendage.equals(message.nationalBestBidLongAppendage) && nationalBestOfferLongAppendage.equals(message.nationalBestOfferLongAppendage) && nationalBestBidAndOfferLongAppendage.equals(message.nationalBestBidAndOfferLongAppendage) && nationalBestBidShortAppendage.equals(message.nationalBestBidShortAppendage) && nationalBestOfferShortAppendage.equals(message.nationalBestOfferShortAppendage) && nationalBestBidAndOfferShortAppendage.equals(message.nationalBestBidAndOfferShortAppendage) && oddLotBidExtendedQuoteAppendage.equals(message.oddLotBidExtendedQuoteAppendage) && oddLotOfferExtendedQuoteAppendage.equals(message.oddLotOfferExtendedQuoteAppendage) && bestOddLotBidAppendage.equals(message.bestOddLotBidAppendage) && bestOddLotOfferAppendage.equals(message.bestOddLotOfferAppendage);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fields, nationalBestBidLongAppendage, nationalBestOfferLongAppendage, nationalBestBidAndOfferLongAppendage, nationalBestBidShortAppendage, nationalBestOfferShortAppendage, nationalBestBidAndOfferShortAppendage, oddLotBidExtendedQuoteAppendage, oddLotOfferExtendedQuoteAppendage, bestOddLotBidAppendage, bestOddLotOfferAppendage);
    }
}
