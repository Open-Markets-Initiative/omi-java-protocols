package omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.messages.application;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.ADesignatedNumberForAnIssueField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BpsCalculationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.BpsField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DividendYieldField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DpsCalculationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.DpsField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EndKeywordField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EpsCalculationField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.EpsField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexClassificationLevel1Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexClassificationLevel2Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IndexClassificationLevel3Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.IsinCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KoreaValueUpIndexField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kosdaq150Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KosdaqField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kospi100Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kospi200HighDividendYieldIndexField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kospi200SectorCode1Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kospi200SectorCode2Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Kospi50Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KospiField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Krx100Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.Krx300Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KrxBbigIndexField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KrxBioTop10IndexField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.KrxSecondaryBatteryTop10IndexField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.LossCategoryField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MarketCapitalizationTypeCodeField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.MessageSequenceNumberField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PbrField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.PerField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.fields.SecurityGroupIdField;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Field;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.Message;
import omi.koscom.mdcsrealtime.equityderivatives.exture.v2_018.types.PrintOptions;

/**
 * Represents the SecuritiesEquityIndexIndicatorMessage message from the EquityDerivatives protocol.
 *
 * <p>Equity Index Indicator. Real-time index value indicators for equity-derivatives underlying.</p>
 */
public final class SecuritiesEquityIndexIndicatorMessage implements Message {

    /**
     * This message's fixed width on the wire.
     */
    public static final int BYTE_LENGTH = 180;

    /**
     * This message's declared name.
     */
    public static final String NAME = "Securities Equity Index Indicator Message";

    /**
     * This message's declared padding runs, as {@code offset, length} pairs relative to the start of the message.
     *
     * <p>Only runs the specification declares as padding appear here. A gap between fields that is not listed is a layout defect, not padding.</p>
     */
    private static final int[] PADDING = { 138, 1, 171, 8 };

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     */
    private final MessageSequenceNumberField messageSequenceNumber = new MessageSequenceNumberField();

    /**
     * ISIN Code.
     */
    private final IsinCodeField isinCode = new IsinCodeField();

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     */
    private final ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue = new ADesignatedNumberForAnIssueField();

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     */
    private final SecurityGroupIdField securityGroupId = new SecurityGroupIdField();

    /**
     * Y/N to EPS Calculation.
     */
    private final EpsCalculationField epsCalculation = new EpsCalculationField();

    /**
     * EPS.
     */
    private final EpsField eps = new EpsField();

    /**
     * Y/N to Loss(whether a value of EPS is positive or negative).
     */
    private final LossCategoryField lossCategory = new LossCategoryField();

    /**
     * PER.
     */
    private final PerField per = new PerField();

    /**
     * BPS Calculation.
     */
    private final BpsCalculationField bpsCalculation = new BpsCalculationField();

    /**
     * Book-value Per Share.
     */
    private final BpsField bps = new BpsField();

    /**
     * Price-to-book Ratio.
     */
    private final PbrField pbr = new PbrField();

    /**
     * Y/N to DPS Calculation.
     */
    private final DpsCalculationField dpsCalculation = new DpsCalculationField();

    /**
     * Dividend per Share.
     */
    private final DpsField dps = new DpsField();

    /**
     * The dividend yield is a ratio that how much dividends an investor would receive relative to the amounts of investment.
     */
    private final DividendYieldField dividendYield = new DividendYieldField();

    /**
     * Market Capitalization Type Code KOSPI(0: N/A, 1: Large, 2: Medium, 3: Small) KOSDAQ(0: N/A, 1: Large, 2: Medium, 3: Small).
     */
    private final MarketCapitalizationTypeCodeField marketCapitalizationTypeCode = new MarketCapitalizationTypeCodeField();

    /**
     * Index Classification_Level 1(Six digits).
     */
    private final IndexClassificationLevel1Field indexClassificationLevel1 = new IndexClassificationLevel1Field();

    /**
     * Index Classification_Level 2(Six digits).
     */
    private final IndexClassificationLevel2Field indexClassificationLevel2 = new IndexClassificationLevel2Field();

    /**
     * Index Classification_Level 3(Six digits).
     */
    private final IndexClassificationLevel3Field indexClassificationLevel3 = new IndexClassificationLevel3Field();

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     */
    private final Kospi200SectorCode1Field kospi200SectorCode1 = new Kospi200SectorCode1Field();

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     */
    private final Kospi200SectorCode2Field kospi200SectorCode2 = new Kospi200SectorCode2Field();

    /**
     * Y/N (whether an issue is a constituent of KOSPI).
     */
    private final KospiField kospi = new KospiField();

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ).
     */
    private final KosdaqField kosdaq = new KosdaqField();

    /**
     * Y/N (whether an issue is a constituent of KOSPI 100).
     */
    private final Kospi100Field kospi100 = new Kospi100Field();

    /**
     * Y/N (whether an issue is a constituent of KOSPI 50).
     */
    private final Kospi50Field kospi50 = new Kospi50Field();

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ 150).
     */
    private final Kosdaq150Field kosdaq150 = new Kosdaq150Field();

    /**
     * Y/N (whether an issue is a constituent of KRX100).
     */
    private final Krx100Field krx100 = new Krx100Field();

    /**
     * Y/N (whether an issue is a constituent of KRX 300).
     */
    private final Krx300Field krx300 = new Krx300Field();

    /**
     * Y/N (whether an issue is a constituent of KOSPI200 High Dividend Yield Index).
     */
    private final Kospi200HighDividendYieldIndexField kospi200HighDividendYieldIndex = new Kospi200HighDividendYieldIndexField();

    /**
     * Y/N (whether an issue is a constituent of KRX BBIG Index).
     */
    private final KrxBbigIndexField krxBbigIndex = new KrxBbigIndexField();

    /**
     * Y/N (whether an issue is a constituent of KRX Secondary Battery TOP 10 Index).
     */
    private final KrxSecondaryBatteryTop10IndexField krxSecondaryBatteryTop10Index = new KrxSecondaryBatteryTop10IndexField();

    /**
     * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
     */
    private final KrxBioTop10IndexField krxBioTop10Index = new KrxBioTop10IndexField();

    /**
     * Y/N (whether an issue is a constituent of Korea Value-up Index).
     */
    private final KoreaValueUpIndexField koreaValueUpIndex = new KoreaValueUpIndexField();

    /**
     * End of text sentinel (0xFF).
     */
    private final EndKeywordField endKeyword = new EndKeywordField();

    /**
     * This message's fields, in wire order.
     */
    private final List<Field> fields = List.of(messageSequenceNumber, isinCode, aDesignatedNumberForAnIssue, securityGroupId, epsCalculation, eps, lossCategory, per, bpsCalculation, bps, pbr, dpsCalculation, dps, dividendYield, marketCapitalizationTypeCode, indexClassificationLevel1, indexClassificationLevel2, indexClassificationLevel3, kospi200SectorCode1, kospi200SectorCode2, kospi, kosdaq, kospi100, kospi50, kosdaq150, krx100, krx300, kospi200HighDividendYieldIndex, krxBbigIndex, krxSecondaryBatteryTop10Index, krxBioTop10Index, koreaValueUpIndex, endKeyword);

    private byte[] buffer;

    private boolean decoded;

    /**
     * A message sequence number given by Market data team - Market data: seq number is given by instruments and boards (※ only for high-bandwidth service) - Batch Data: seq number is given by Information Ca.
     *
     * @return the MessageSequenceNumber field
     */
    public MessageSequenceNumberField messageSequenceNumber() {
        return messageSequenceNumber;
    }

    /**
     * ISIN Code.
     *
     * @return the IsinCode field
     */
    public IsinCodeField isinCode() {
        return isinCode;
    }

    /**
     * A designated number for each issue on a daily basis - Market(Information Product) : KOSPI(Securities A, Securities C), KOSDAQ(Securities B), KONEX(Securities B), Derivatives(DRV A), Spot Gold(Commodit.
     *
     * @return the ADesignatedNumberForAnIssue field
     */
    public ADesignatedNumberForAnIssueField aDesignatedNumberForAnIssue() {
        return aDesignatedNumberForAnIssue;
    }

    /**
     * Security Group ID (Equities, Investment firms, ETF, ELW, Futures, Options etc.).
     *
     * @return the SecurityGroupId field
     */
    public SecurityGroupIdField securityGroupId() {
        return securityGroupId;
    }

    /**
     * Y/N to EPS Calculation.
     *
     * @return the EpsCalculation field
     */
    public EpsCalculationField epsCalculation() {
        return epsCalculation;
    }

    /**
     * EPS.
     *
     * @return the Eps field
     */
    public EpsField eps() {
        return eps;
    }

    /**
     * Y/N to Loss(whether a value of EPS is positive or negative).
     *
     * @return the LossCategory field
     */
    public LossCategoryField lossCategory() {
        return lossCategory;
    }

    /**
     * PER.
     *
     * @return the Per field
     */
    public PerField per() {
        return per;
    }

    /**
     * BPS Calculation.
     *
     * @return the BpsCalculation field
     */
    public BpsCalculationField bpsCalculation() {
        return bpsCalculation;
    }

    /**
     * Book-value Per Share.
     *
     * @return the Bps field
     */
    public BpsField bps() {
        return bps;
    }

    /**
     * Price-to-book Ratio.
     *
     * @return the Pbr field
     */
    public PbrField pbr() {
        return pbr;
    }

    /**
     * Y/N to DPS Calculation.
     *
     * @return the DpsCalculation field
     */
    public DpsCalculationField dpsCalculation() {
        return dpsCalculation;
    }

    /**
     * Dividend per Share.
     *
     * @return the Dps field
     */
    public DpsField dps() {
        return dps;
    }

    /**
     * The dividend yield is a ratio that how much dividends an investor would receive relative to the amounts of investment.
     *
     * @return the DividendYield field
     */
    public DividendYieldField dividendYield() {
        return dividendYield;
    }

    /**
     * Market Capitalization Type Code KOSPI(0: N/A, 1: Large, 2: Medium, 3: Small) KOSDAQ(0: N/A, 1: Large, 2: Medium, 3: Small).
     *
     * @return the MarketCapitalizationTypeCode field
     */
    public MarketCapitalizationTypeCodeField marketCapitalizationTypeCode() {
        return marketCapitalizationTypeCode;
    }

    /**
     * Index Classification_Level 1(Six digits).
     *
     * @return the IndexClassificationLevel1 field
     */
    public IndexClassificationLevel1Field indexClassificationLevel1() {
        return indexClassificationLevel1;
    }

    /**
     * Index Classification_Level 2(Six digits).
     *
     * @return the IndexClassificationLevel2 field
     */
    public IndexClassificationLevel2Field indexClassificationLevel2() {
        return indexClassificationLevel2;
    }

    /**
     * Index Classification_Level 3(Six digits).
     *
     * @return the IndexClassificationLevel3 field
     */
    public IndexClassificationLevel3Field indexClassificationLevel3() {
        return indexClassificationLevel3;
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the Kospi200SectorCode1 field
     */
    public Kospi200SectorCode1Field kospi200SectorCode1() {
        return kospi200SectorCode1;
    }

    /**
     * KOSPI200 Sector Index Industry Code (ST,MF,RT,SC,IF) 0: N/A 1: Constructions 2: Heavy Industries 3: Steels &amp; Materials 4: Energy &amp; Chemicals 5: IT 6: Finances 7: Consumer Staples 8: Consumer Discretio.
     *
     * @return the Kospi200SectorCode2 field
     */
    public Kospi200SectorCode2Field kospi200SectorCode2() {
        return kospi200SectorCode2;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI).
     *
     * @return the Kospi field
     */
    public KospiField kospi() {
        return kospi;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ).
     *
     * @return the Kosdaq field
     */
    public KosdaqField kosdaq() {
        return kosdaq;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 100).
     *
     * @return the Kospi100 field
     */
    public Kospi100Field kospi100() {
        return kospi100;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI 50).
     *
     * @return the Kospi50 field
     */
    public Kospi50Field kospi50() {
        return kospi50;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSDAQ 150).
     *
     * @return the Kosdaq150 field
     */
    public Kosdaq150Field kosdaq150() {
        return kosdaq150;
    }

    /**
     * Y/N (whether an issue is a constituent of KRX100).
     *
     * @return the Krx100 field
     */
    public Krx100Field krx100() {
        return krx100;
    }

    /**
     * Y/N (whether an issue is a constituent of KRX 300).
     *
     * @return the Krx300 field
     */
    public Krx300Field krx300() {
        return krx300;
    }

    /**
     * Y/N (whether an issue is a constituent of KOSPI200 High Dividend Yield Index).
     *
     * @return the Kospi200HighDividendYieldIndex field
     */
    public Kospi200HighDividendYieldIndexField kospi200HighDividendYieldIndex() {
        return kospi200HighDividendYieldIndex;
    }

    /**
     * Y/N (whether an issue is a constituent of KRX BBIG Index).
     *
     * @return the KrxBbigIndex field
     */
    public KrxBbigIndexField krxBbigIndex() {
        return krxBbigIndex;
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Secondary Battery TOP 10 Index).
     *
     * @return the KrxSecondaryBatteryTop10Index field
     */
    public KrxSecondaryBatteryTop10IndexField krxSecondaryBatteryTop10Index() {
        return krxSecondaryBatteryTop10Index;
    }

    /**
     * Y/N (whether an issue is a constituent of KRX Bio TOP 10 Index).
     *
     * @return the KrxBioTop10Index field
     */
    public KrxBioTop10IndexField krxBioTop10Index() {
        return krxBioTop10Index;
    }

    /**
     * Y/N (whether an issue is a constituent of Korea Value-up Index).
     *
     * @return the KoreaValueUpIndex field
     */
    public KoreaValueUpIndexField koreaValueUpIndex() {
        return koreaValueUpIndex;
    }

    /**
     * End of text sentinel (0xFF).
     *
     * @return the EndKeyword field
     */
    public EndKeywordField endKeyword() {
        return endKeyword;
    }

    @Override
    public Optional<Character> type() {
        return Optional.empty();
    }

    @Override
    public int byteLength() {
        return BYTE_LENGTH;
    }

    /**
     * Returns this message's declared padding runs, as consecutive offset and length pairs relative to the start of the message.
     *
     * <p>Padding carries no value: decode advances over it, and encode writes back what decode received, or zero for a message assembled from values. Use this to check a received message's padding where the specification constrains it, or to render a byte map of the layout.</p>
     *
     * @return the padding runs, empty when the layout has none
     */
    public static int[] padding() {
        return PADDING.clone();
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

        int stop = Math.max(0, Math.min(data.length, offset + BYTE_LENGTH));
        this.buffer = Arrays.copyOfRange(data, Math.min(Math.max(offset, 0), stop), stop);
        return decoded;
    }

    private boolean read(byte[] data, int offset, int end) {
        if (offset < 0 || end > data.length || end - offset < BYTE_LENGTH) {
            return false;
        }

        int cursor = offset;
        if (!messageSequenceNumber.parse(data, cursor)) {
            return false;
        }
        cursor += MessageSequenceNumberField.BYTE_LENGTH;
        if (!isinCode.parse(data, cursor)) {
            return false;
        }
        cursor += IsinCodeField.BYTE_LENGTH;
        if (!aDesignatedNumberForAnIssue.parse(data, cursor)) {
            return false;
        }
        cursor += ADesignatedNumberForAnIssueField.BYTE_LENGTH;
        if (!securityGroupId.parse(data, cursor)) {
            return false;
        }
        cursor += SecurityGroupIdField.BYTE_LENGTH;
        if (!epsCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += EpsCalculationField.BYTE_LENGTH;
        if (!eps.parse(data, cursor)) {
            return false;
        }
        cursor += EpsField.BYTE_LENGTH;
        if (!lossCategory.parse(data, cursor)) {
            return false;
        }
        cursor += LossCategoryField.BYTE_LENGTH;
        if (!per.parse(data, cursor)) {
            return false;
        }
        cursor += PerField.BYTE_LENGTH;
        if (!bpsCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += BpsCalculationField.BYTE_LENGTH;
        if (!bps.parse(data, cursor)) {
            return false;
        }
        cursor += BpsField.BYTE_LENGTH;
        if (!pbr.parse(data, cursor)) {
            return false;
        }
        cursor += PbrField.BYTE_LENGTH;
        if (!dpsCalculation.parse(data, cursor)) {
            return false;
        }
        cursor += DpsCalculationField.BYTE_LENGTH;
        if (!dps.parse(data, cursor)) {
            return false;
        }
        cursor += DpsField.BYTE_LENGTH;
        if (!dividendYield.parse(data, cursor)) {
            return false;
        }
        cursor += DividendYieldField.BYTE_LENGTH;
        if (!marketCapitalizationTypeCode.parse(data, cursor)) {
            return false;
        }
        cursor += MarketCapitalizationTypeCodeField.BYTE_LENGTH;
        cursor += 1; // padding
        if (!indexClassificationLevel1.parse(data, cursor)) {
            return false;
        }
        cursor += IndexClassificationLevel1Field.BYTE_LENGTH;
        if (!indexClassificationLevel2.parse(data, cursor)) {
            return false;
        }
        cursor += IndexClassificationLevel2Field.BYTE_LENGTH;
        if (!indexClassificationLevel3.parse(data, cursor)) {
            return false;
        }
        cursor += IndexClassificationLevel3Field.BYTE_LENGTH;
        if (!kospi200SectorCode1.parse(data, cursor)) {
            return false;
        }
        cursor += Kospi200SectorCode1Field.BYTE_LENGTH;
        if (!kospi200SectorCode2.parse(data, cursor)) {
            return false;
        }
        cursor += Kospi200SectorCode2Field.BYTE_LENGTH;
        if (!kospi.parse(data, cursor)) {
            return false;
        }
        cursor += KospiField.BYTE_LENGTH;
        if (!kosdaq.parse(data, cursor)) {
            return false;
        }
        cursor += KosdaqField.BYTE_LENGTH;
        if (!kospi100.parse(data, cursor)) {
            return false;
        }
        cursor += Kospi100Field.BYTE_LENGTH;
        if (!kospi50.parse(data, cursor)) {
            return false;
        }
        cursor += Kospi50Field.BYTE_LENGTH;
        if (!kosdaq150.parse(data, cursor)) {
            return false;
        }
        cursor += Kosdaq150Field.BYTE_LENGTH;
        if (!krx100.parse(data, cursor)) {
            return false;
        }
        cursor += Krx100Field.BYTE_LENGTH;
        if (!krx300.parse(data, cursor)) {
            return false;
        }
        cursor += Krx300Field.BYTE_LENGTH;
        if (!kospi200HighDividendYieldIndex.parse(data, cursor)) {
            return false;
        }
        cursor += Kospi200HighDividendYieldIndexField.BYTE_LENGTH;
        if (!krxBbigIndex.parse(data, cursor)) {
            return false;
        }
        cursor += KrxBbigIndexField.BYTE_LENGTH;
        if (!krxSecondaryBatteryTop10Index.parse(data, cursor)) {
            return false;
        }
        cursor += KrxSecondaryBatteryTop10IndexField.BYTE_LENGTH;
        if (!krxBioTop10Index.parse(data, cursor)) {
            return false;
        }
        cursor += KrxBioTop10IndexField.BYTE_LENGTH;
        if (!koreaValueUpIndex.parse(data, cursor)) {
            return false;
        }
        cursor += KoreaValueUpIndexField.BYTE_LENGTH;
        cursor += 8; // padding
        return endKeyword.parse(data, cursor);
    }

    @Override
    public int encode(byte[] data, int offset) {
        Objects.checkFromIndexSize(offset, BYTE_LENGTH, data.length);
        int cursor = offset;
        cursor = messageSequenceNumber.encode(data, cursor);
        cursor = isinCode.encode(data, cursor);
        cursor = aDesignatedNumberForAnIssue.encode(data, cursor);
        cursor = securityGroupId.encode(data, cursor);
        cursor = epsCalculation.encode(data, cursor);
        cursor = eps.encode(data, cursor);
        cursor = lossCategory.encode(data, cursor);
        cursor = per.encode(data, cursor);
        cursor = bpsCalculation.encode(data, cursor);
        cursor = bps.encode(data, cursor);
        cursor = pbr.encode(data, cursor);
        cursor = dpsCalculation.encode(data, cursor);
        cursor = dps.encode(data, cursor);
        cursor = dividendYield.encode(data, cursor);
        cursor = marketCapitalizationTypeCode.encode(data, cursor);
        if (buffer != null && buffer.length >= 139) {
            System.arraycopy(buffer, 138, data, cursor, 1); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 1, (byte) 0); // padding
        }
        cursor += 1;
        cursor = indexClassificationLevel1.encode(data, cursor);
        cursor = indexClassificationLevel2.encode(data, cursor);
        cursor = indexClassificationLevel3.encode(data, cursor);
        cursor = kospi200SectorCode1.encode(data, cursor);
        cursor = kospi200SectorCode2.encode(data, cursor);
        cursor = kospi.encode(data, cursor);
        cursor = kosdaq.encode(data, cursor);
        cursor = kospi100.encode(data, cursor);
        cursor = kospi50.encode(data, cursor);
        cursor = kosdaq150.encode(data, cursor);
        cursor = krx100.encode(data, cursor);
        cursor = krx300.encode(data, cursor);
        cursor = kospi200HighDividendYieldIndex.encode(data, cursor);
        cursor = krxBbigIndex.encode(data, cursor);
        cursor = krxSecondaryBatteryTop10Index.encode(data, cursor);
        cursor = krxBioTop10Index.encode(data, cursor);
        cursor = koreaValueUpIndex.encode(data, cursor);
        if (buffer != null && buffer.length >= 179) {
            System.arraycopy(buffer, 171, data, cursor, 8); // padding
        } else {
            Arrays.fill(data, cursor, cursor + 8, (byte) 0); // padding
        }
        cursor += 8;
        cursor = endKeyword.encode(data, cursor);
        return cursor;
    }

    @Override
    public byte[] toBytes() {
        byte[] data = new byte[BYTE_LENGTH];
        encode(data, 0);
        return data;
    }

    @Override
    public void clear() {
        for (Field field : fields) {
            field.reset();
        }
        this.buffer = null;
        this.decoded = false;
    }

    @Override
    public boolean isDecoded() {
        return decoded;
    }

    @Override
    public boolean isRecognized() {
        for (Field field : fields) {
            if (!field.isRecognized()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean isValid() {
        for (Field field : fields) {
            if (!field.isValid()) {
                return false;
            }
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
        for (Field field : fields) {
            if (!field.isDecoded()) {
                return Optional.of(field);
            }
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
            case "MessageSequenceNumber" -> Optional.of(messageSequenceNumber);
            case "IsinCode" -> Optional.of(isinCode);
            case "ADesignatedNumberForAnIssue" -> Optional.of(aDesignatedNumberForAnIssue);
            case "SecurityGroupId" -> Optional.of(securityGroupId);
            case "EpsCalculation" -> Optional.of(epsCalculation);
            case "Eps" -> Optional.of(eps);
            case "LossCategory" -> Optional.of(lossCategory);
            case "Per" -> Optional.of(per);
            case "BpsCalculation" -> Optional.of(bpsCalculation);
            case "Bps" -> Optional.of(bps);
            case "Pbr" -> Optional.of(pbr);
            case "DpsCalculation" -> Optional.of(dpsCalculation);
            case "Dps" -> Optional.of(dps);
            case "DividendYield" -> Optional.of(dividendYield);
            case "MarketCapitalizationTypeCode" -> Optional.of(marketCapitalizationTypeCode);
            case "IndexClassificationLevel1" -> Optional.of(indexClassificationLevel1);
            case "IndexClassificationLevel2" -> Optional.of(indexClassificationLevel2);
            case "IndexClassificationLevel3" -> Optional.of(indexClassificationLevel3);
            case "Kospi200SectorCode1" -> Optional.of(kospi200SectorCode1);
            case "Kospi200SectorCode2" -> Optional.of(kospi200SectorCode2);
            case "Kospi" -> Optional.of(kospi);
            case "Kosdaq" -> Optional.of(kosdaq);
            case "Kospi100" -> Optional.of(kospi100);
            case "Kospi50" -> Optional.of(kospi50);
            case "Kosdaq150" -> Optional.of(kosdaq150);
            case "Krx100" -> Optional.of(krx100);
            case "Krx300" -> Optional.of(krx300);
            case "Kospi200HighDividendYieldIndex" -> Optional.of(kospi200HighDividendYieldIndex);
            case "KrxBbigIndex" -> Optional.of(krxBbigIndex);
            case "KrxSecondaryBatteryTop10Index" -> Optional.of(krxSecondaryBatteryTop10Index);
            case "KrxBioTop10Index" -> Optional.of(krxBioTop10Index);
            case "KoreaValueUpIndex" -> Optional.of(koreaValueUpIndex);
            case "EndKeyword" -> Optional.of(endKeyword);
            default -> Optional.empty();
        };
    }

    @Override
    public List<Field> diffFields(Message other) {
        if (!(other instanceof SecuritiesEquityIndexIndicatorMessage message)) {
            return List.of();
        }
        List<Field> changed = new ArrayList<>();
        for (int index = 0; index < fields.size(); index++) {
            if (!fields.get(index).equals(message.fields.get(index))) {
                changed.add(fields.get(index));
            }
        }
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
     * <p>The identifier form renders the message name alone, which is what a debugger label or a log line tracking message flow needs. The compact form adds every field on the same line, and the default form indents one field per line.</p>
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
        if (!(other instanceof SecuritiesEquityIndexIndicatorMessage message)) {
            return false;
        }
        return fields.equals(message.fields);
    }

    @Override
    public int hashCode() {
        return fields.hashCode();
    }
}
